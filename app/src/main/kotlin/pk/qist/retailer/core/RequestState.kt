package pk.qist.retailer.core

import java.io.IOException
import java.net.SocketTimeoutException
import kotlinx.coroutines.CancellationException

/** Safe, display-ready errors. Adapters can supply structured validation errors. */
internal data class QistError(val message: String, val fields: Map<String, String> = emptyMap())
internal class QistRequestException(val error: QistError) : IOException(error.message)
internal fun requestError(error: Exception): QistError = when (error) {
    is CancellationException -> throw error
    is QistRequestException -> error.error
    is SocketTimeoutException -> QistError("The request timed out. Please try again.")
    is IOException -> QistError("Could not connect. Check your connection and try again.")
    else -> QistError("Something went wrong. Please try again.")
}

internal sealed interface MutationState<out T> {
    data object Idle : MutationState<Nothing>
    data object Running : MutationState<Nothing>
    data class Done<T>(val value: T) : MutationState<T>
    data class Failed(val error: QistError) : MutationState<Nothing>
}

internal sealed interface QueryState<out T> {
    data object Idle : QueryState<Nothing>
    data object Disabled : QueryState<Nothing>
    data object Loading : QueryState<Nothing>
    data class Done<T>(val data: T, val refreshing: Boolean = false, val refreshError: QistError? = null) : QueryState<T>
    data class Failed(val error: QistError) : QueryState<Nothing>
}
