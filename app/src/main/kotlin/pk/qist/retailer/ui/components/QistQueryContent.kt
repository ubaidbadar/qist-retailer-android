package pk.qist.retailer.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pk.qist.retailer.R
import pk.qist.retailer.core.*
import pk.qist.retailer.ui.theme.QistSpacing

/** A repository/state owner supplies a query; the composable never owns the HTTP client. */
@Composable
internal fun <T : Any> QistQueryContent(
    query: QistQuery<T>,
    autoFetch: Boolean = true,
    isEmpty: (T) -> Boolean = { false },
    emptyTitle: String = "Nothing here yet",
    emptyMessage: String = "There is no data to display.",
    loading: @Composable () -> Unit = { QistSkeleton(Modifier.fillMaxWidth().height(64.dp)) },
    idle: @Composable () -> Unit = {},
    content: @Composable (T) -> Unit,
) {
    val state by query.state.collectAsStateWithLifecycle()
    LaunchedEffect(query, autoFetch) { if (autoFetch) query.load() }
    when (val current = state) {
        QueryState.Idle, QueryState.Disabled -> idle()
        QueryState.Loading -> loading()
        is QueryState.Failed -> Panel {
            QistEmptyState(R.drawable.state_error, "Could not load", current.error.message) {
                Spacer(Modifier.height(QistSpacing.Item))
                Pill("Try again", query::retry)
            }
        }
        is QueryState.Done -> Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
            if (current.refreshing) LinearProgressIndicator(Modifier.fillMaxWidth())
            current.refreshError?.let {
                QistMessage(it.message)
                SecondaryAction("Try again", query::retry)
            }
            if (isEmpty(current.data)) Panel {
                QistEmptyState(R.drawable.detail_document, emptyTitle, emptyMessage)
            } else content(current.data)
        }
    }
}

@Composable
internal fun <I, O> QistMutationButton(label: String, mutation: QistMutation<I, O>, input: () -> I,
    onSuccess: (O) -> Unit = {}) {
    val state by mutation.state.collectAsStateWithLifecycle()
    Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
        Pill(label, { mutation.execute(input(), onSuccess = onSuccess) }, busy = state == MutationState.Running)
        (state as? MutationState.Failed)?.let { QistMessage(it.error.message) }
    }
}
