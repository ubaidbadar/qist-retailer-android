package pk.qist.retailer.core

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/** Keys are feature-defined immutable values. One store belongs to one account/tenant lifetime.
 * Consumers of the same key share the same query, cache and in-flight read.
 * Entries are bounded; release obsolete keys or clear the store at the session boundary.
 * All public commands are main-thread confined; repository suspend functions own IO dispatch.
 */
internal class QistQueryStore<K : Any, T : Any>(
    private val scope: CoroutineScope,
    private val freshnessMs: Long = 30_000,
    private val maxEntries: Int = 32,
    private val clock: () -> Long = { android.os.SystemClock.elapsedRealtime() },
    private val mapError: (Exception) -> QistError = ::requestError,
    private val fetch: suspend (K) -> T,
) {
    private val entries = mutableMapOf<K, QistQuery<T>>()
    init { require(maxEntries > 0 && freshnessMs >= 0) }

    fun query(key: K): QistQuery<T> = entries.getOrPut(key) {
        check(entries.size < maxEntries) { "Release unused query keys before adding more." }
        QistQuery(scope, freshnessMs, clock, mapError) { fetch(key) }
    }

    fun update(key: K, data: T) { query(key).update(data) }
    fun invalidate(key: K) { entries[key]?.invalidate() }
    fun release(key: K) { entries.remove(key)?.retire() }
    fun clear() { entries.values.forEach { it.retire() }; entries.clear() }
}

internal class QistQuery<T : Any>(
    private val scope: CoroutineScope,
    private val freshnessMs: Long,
    private val clock: () -> Long,
    private val mapError: (Exception) -> QistError,
    private val fetch: suspend () -> T,
) {
    private val mutable = MutableStateFlow<QueryState<T>>(QueryState.Idle)
    val state = mutable.asStateFlow()
    private var job: Job? = null
    private var version = 0L
    private var saved: T? = null
    private var fetchedAt: Long? = null
    private var enabled = true
    private var retired = false
    private var running = false

    fun setEnabled(value: Boolean) {
        if (retired || value == enabled) return
        enabled = value
        if (!value) {
            stop()
            mutable.value = QueryState.Disabled
        } else {
            mutable.value = saved?.let { QueryState.Done(it) } ?: QueryState.Idle
            load()
        }
    }

    fun load() {
        val time = fetchedAt
        if (saved != null && time != null && clock() - time < freshnessMs) return
        refresh()
    }

    fun refresh() {
        if (!enabled || retired || running || !scope.isActive) return
        val request = ++version
        running = true
        mutable.value = saved?.let { QueryState.Done(it, refreshing = true) } ?: QueryState.Loading
        val next = scope.launch(start = CoroutineStart.UNDISPATCHED) {
            try {
                val data = fetch()
                ensureActive()
                if (version == request) {
                    saved = data
                    fetchedAt = clock()
                    mutable.value = QueryState.Done(data)
                }
            } catch (cancelled: CancellationException) {
                if (version == request) mutable.value = saved?.let { QueryState.Done(it) } ?: QueryState.Idle
                throw cancelled
            } catch (failure: Exception) {
                if (version == request) {
                    val error = try { mapError(failure) } catch (cancelled: CancellationException) { throw cancelled } catch (_: Exception) { requestError(failure) }
                    mutable.value = saved?.let { QueryState.Done(it, refreshError = error) } ?: QueryState.Failed(error)
                }
            } finally {
                if (version == request) {
                    running = false
                    job = null
                    // Also recover from an exception in a custom error mapper.
                    val current = mutable.value
                    if (current == QueryState.Loading || (current is QueryState.Done && current.refreshing)) {
                        mutable.value = saved?.let { QueryState.Done(it) } ?: QueryState.Idle
                    }
                }
            }
        }
        if (version == request && running) job = next
    }

    fun retry() = refresh()

    fun update(data: T) {
        if (retired) return
        stop()
        saved = data
        fetchedAt = clock()
        if (enabled) mutable.value = QueryState.Done(data)
    }

    fun invalidate() {
        if (retired) return
        fetchedAt = null
        if (enabled) { stop(); refresh() }
    }

    fun cancel() {
        stop()
        mutable.value = if (!enabled || retired) QueryState.Disabled else saved?.let { QueryState.Done(it) } ?: QueryState.Idle
    }

    internal fun retire() {
        retired = true
        stop()
        saved = null
        fetchedAt = null
        mutable.value = QueryState.Disabled
    }

    private fun stop() {
        ++version
        job?.cancel()
        job = null
        running = false
    }
}
