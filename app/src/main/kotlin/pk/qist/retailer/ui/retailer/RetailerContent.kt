package pk.qist.retailer.ui.retailer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.layout.LocalQistLayout
import pk.qist.retailer.ui.theme.*

@Composable
internal fun Blocks(items: List<Block>, view: ScreenPresenter) {
    items.forEach { block ->
        when (block) {
            is Part -> ReferencePart(block, view, Modifier.fillMaxWidth())
            is ActionStrip -> block.children.forEach { ActionButton(it, view) }
            is Copy -> Caption(view.display(block.text))
            is Field -> {
                val snapshot by view.form.state.collectAsStateWithLifecycle()
                val value = snapshot.values[block.label].orEmpty()
                if (block.password) {
                    PasswordField(value, label = block.label) { view.change(block, it) }
                } else QistTextField(block.label, value, { view.change(block, it) },
                    placeholder = block.hint, error = snapshot.errors[block.label])
            }
            is Choices -> Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                block.labels.forEachIndexed { index, label ->
                    FilterChip(selected = view.selection(block) == index, onClick = { view.choose(block, index) },
                        label = { Text(label) }, shape = QistShapes.Option)
                }
            }
            is Toggle -> Switch(checked = view.isChecked(block), onCheckedChange = { view.toggle(block, it) },
                modifier = Modifier.semantics { contentDescription = block.label })
            is Action -> ActionButton(block, view)
            is Entry -> DetailRow(block.title, block.detail, "", R.drawable.detail_document, onClick = { view.select(block) })
            is Illustration -> IllustrationContent(block, view)
        }
    }
}

@Composable
private fun ActionButton(action: Action, view: ScreenPresenter) {
    val label = view.display(action.label)
    if (action.primary) Pill(label, { view.act(action) }, enabled = !action.disabled)
    else SecondaryAction(label, { view.act(action) }, enabled = !action.disabled)
}

@Composable
private fun IllustrationContent(image: Illustration, view: ScreenPresenter) {
    when (image) {
        Illustration.Loading -> Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
            QistSkeleton(Modifier.fillMaxWidth(0.65f).height(26.dp))
            QistSkeleton(Modifier.fillMaxWidth().height(138.dp), QistShapes.Card)
            repeat(4) { QistSkeleton(Modifier.fillMaxWidth().height(56.dp), QistShapes.Input) }
        }
        Illustration.Keypad -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "00", "0", "⌫").chunked(3).forEach { keys ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    keys.forEach { key ->
                        Surface(onClick = { view.tapDigit(key) }, modifier = Modifier.weight(1f).heightIn(min = 52.dp),
                            color = Color.White, shape = QistShapes.Input) {
                            Box(contentAlignment = Alignment.Center) { Text(key, style = MaterialTheme.typography.titleLarge) }
                        }
                    }
                }
            }
        }
    }
}
