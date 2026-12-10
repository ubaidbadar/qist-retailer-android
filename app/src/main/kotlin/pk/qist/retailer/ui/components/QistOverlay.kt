package pk.qist.retailer.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/** Local presentation state; controlled overlays can use QistDialog or QistBottomSheet directly. */
@Composable
internal fun QistOverlay(
    trigger: @Composable (open: () -> Unit) -> Unit,
    content: @Composable (close: () -> Unit) -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    trigger { visible = true }
    if (visible) content { visible = false }
}
