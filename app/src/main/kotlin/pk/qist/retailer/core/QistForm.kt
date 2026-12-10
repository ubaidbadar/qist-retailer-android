package pk.qist.retailer.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Typed accessors avoid reflection, casts and stringly typed values. Key matches server field errors. */
internal class QistField<M, V>(
    val key: String,
    val read: (M) -> V,
    val write: (M, V) -> M,
)

internal data class FormState<M>(
    val values: M,
    val errors: Map<String, String> = emptyMap(),
    val formError: String? = null,
    val dirty: Boolean = false,
    val touched: Set<String> = emptySet(),
)

internal class QistForm<M, R>(
    initial: M,
    scope: CoroutineScope,
    private val fieldKeys: Set<String>,
    private val validate: (M) -> Map<String, String>,
    mapError: (Exception) -> QistError = ::requestError,
    submit: suspend (M) -> R,
) {
    private var initialValues = initial
    private var serverErrors = emptyMap<String, String>()
    private val mutable = MutableStateFlow(FormState(initial))
    val state = mutable.asStateFlow()
    private val mutation = QistMutation(scope, mapError, submit)
    val submission = mutation.state
    val busy get() = mutation.running

    fun <V> change(field: QistField<M, V>, value: V) {
        if (busy) return
        require(field.key in fieldKeys)
        val old = mutable.value
        val next = field.write(old.values, value)
        val touched = old.touched + field.key
        serverErrors = serverErrors - field.key
        val errors = validate(next).filterKeys { it in touched } + serverErrors
        mutable.value = FormState(next, errors, dirty = next != initialValues, touched = touched)
        mutation.reset()
    }

    fun submit(onSuccess: (R) -> Unit = {}) {
        if (busy) return
        val snapshot = mutable.value
        val errors = validate(snapshot.values)
        if (errors.isNotEmpty()) {
            mutable.value = snapshot.copy(errors = errors.filterKeys { it in fieldKeys },
                formError = errors.filterKeys { it !in fieldKeys }.values.joinToString("\n").ifBlank { null },
                touched = fieldKeys)
            return
        }
        serverErrors = emptyMap()
        mutable.value = snapshot.copy(errors = emptyMap(), formError = null)
        mutation.execute(snapshot.values, onSuccess = onSuccess, onFailure = { error ->
            serverErrors = error.fields.filterKeys { it in fieldKeys }
            val unmatched = error.fields.filterKeys { it !in fieldKeys }.values
            mutable.value = mutable.value.copy(
                errors = serverErrors,
                formError = (listOf(error.message) + unmatched).filter { it.isNotBlank() }.distinct().joinToString("\n").ifBlank { null },
                touched = fieldKeys,
            )
        })
    }

    /** Do not discard or cancel a potentially committed write. */
    fun reset(initial: M = initialValues) {
        if (busy) return
        initialValues = initial
        serverErrors = emptyMap()
        mutable.value = FormState(initial)
        mutation.reset()
    }
}
