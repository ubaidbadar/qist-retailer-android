package pk.qist.retailer.core

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/** Main-thread confined. No automatic write retries or silent replacement of a running write. */
internal class QistMutation<I, O>(
    private val scope: CoroutineScope,
    private val mapError: (Exception) -> QistError = ::requestError,
    private val action: suspend (I) -> O,
) {
    private val mutable = MutableStateFlow<MutationState<O>>(MutationState.Idle)
    val state = mutable.asStateFlow()
    val running get() = mutable.value == MutationState.Running

    fun execute(input: I, onSuccess: (O) -> Unit = {}, onFailure: (QistError) -> Unit = {}) {
        if (running || !scope.isActive) return
        mutable.value = MutationState.Running
        scope.launch(start = CoroutineStart.UNDISPATCHED) {
            val result = try {
                ensureActive()
                action(input).also { ensureActive() }
            } catch (cancelled: CancellationException) {
                mutable.value = MutationState.Idle
                throw cancelled
            } catch (failure: Exception) {
                val error = try { mapError(failure) }
                catch (cancelled: CancellationException) { mutable.value = MutationState.Idle; throw cancelled }
                catch (_: Exception) { requestError(failure) }
                mutable.value = MutationState.Failed(error)
                onFailure(error)
                return@launch
            }
            mutable.value = MutationState.Done(result)
            onSuccess(result)
        }
    }

    fun reset() {
        if (!running) mutable.value = MutationState.Idle
    }
}
