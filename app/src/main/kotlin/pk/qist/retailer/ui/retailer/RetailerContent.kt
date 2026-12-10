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
import androidx.compose.ui.semantics.heading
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
            is Stack -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { Blocks(block.children, view) }
            is CardGroup -> {
                val state by view.form.state.collectAsStateWithLifecycle()
                val children = block.children.filter { it !is Entry || view.matches(it, state.values) }
                if (children.isNotEmpty()) Panel {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) { Blocks(children, view) }
                } else QistEmptyState(R.drawable.detail_document, "No matches", "Try a different search or filter.")
            }
            is MetricRow -> if (LocalQistLayout.current.stackDetails) Blocks(block.children, view)
                else Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    block.children.forEach { Box(Modifier.weight(1f)) { Blocks(listOf(it), view) } }
                }
            is ActionStrip -> ActionRow(block.children, view)
            is Heading -> Text(view.display(block.text), Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
            is Copy -> Caption(view.display(block.text))
            is PairLine -> Row(Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                Box(Modifier.weight(1f)) { Caption(view.display(block.label)) }
                Text(view.display(block.value), Modifier.weight(1.2f), style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.End)
            }
            is Empty -> QistEmptyState(R.drawable.detail_document, block.title, block.detail) { Blocks(block.actions, view) }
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
            is Toggle -> QistCheckbox(block.label, view.isChecked(block), { view.toggle(block, it) })
            is Action -> ActionButton(block, view)
            is Entry -> {
                val state by view.form.state.collectAsStateWithLifecycle()
                if (view.matches(block, state.values)) DetailRow(block.title, block.detail, "",
                    if (view.selected(block)) R.drawable.detail_check else routeIcon(block.target),
                    onClick = { view.select(block) })
            }
            is CollectionsHero -> Surface(Modifier.fillMaxWidth().clickable { view.act(Action(block.title, Route.Payments)) },
                color = Navy, shape = QistShapes.Card) {
                Column(Modifier.padding(QistSpacing.Screen), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(block.title, color = Color.White)
                        Text(block.count, color = Cyan)
                    }
                    Text(block.amount, color = Color.White, style = MaterialTheme.typography.headlineLarge)
                    val channels = remember(block.breakdown) { block.breakdown.split("   ·   ") }
                    val colors = listOf(Cyan, Blue, PaidGreen)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        channels.forEachIndexed { index, channel ->
                            val amount = digits(channel.substringAfterLast(' ')).toFloatOrNull() ?: 1f
                            Box(Modifier.weight(amount.coerceAtLeast(1f)).height(6.dp)
                                .background(colors[index % colors.size], QistShapes.Input))
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        channels.forEach { channel ->
                            Column {
                                Text(channel.substringBeforeLast(' '), color = Muted, style = MaterialTheme.typography.labelMedium)
                                Text(channel.substringAfterLast(' '), color = Color.White, style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }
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
internal fun ActionRow(items: List<Block>, view: ScreenPresenter) {
    if (items.any { it !is Action }) {
        Blocks(items, view)
        return
    }
    val actions = items.filterIsInstance<Action>()
    val largeType = LocalQistLayout.current.stackDetails
    val columns = when {
        largeType -> 1
        actions.size == 3 && actions.all { it.label.length < 15 } -> 3
        else -> 2
    }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        actions.chunked(columns).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                row.forEach { action -> Box(Modifier.weight(1f)) { ActionButton(action, view) } }
            }
        }
    }
}

private fun routeIcon(route: Route?) = when (route) {
    Route.Customer, Route.CustomerAdd, Route.Account, Route.Team -> R.drawable.tab_profile
    Route.Phone, Route.PhoneAdd, Route.Inventory -> R.drawable.phone_outline
    Route.Payments, Route.Receipt, Route.CollectFind -> R.drawable.tab_payments
    Route.LocksOverdue, Route.LocksApprove, Route.ContractLocked -> R.drawable.detail_lock
    Route.Branches, Route.Settings, Route.ShopProfile -> R.drawable.payment_shop
    else -> R.drawable.detail_document
}

@Composable
private fun IllustrationContent(image: Illustration, view: ScreenPresenter) {
    when (image) {
        Illustration.Brand, Illustration.SampleQr -> Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            val qr = image == Illustration.SampleQr
            Image(painterResource(if (qr) R.drawable.setup_sample else R.drawable.ic_launcher_foreground),
                if (qr) "Sample setup QR code" else "Qist", Modifier.size(if (qr) 196.dp else 88.dp))
        }
        Illustration.Scanner -> Box(Modifier.fillMaxWidth().height(200.dp).background(Navy, QistShapes.Card),
            contentAlignment = Alignment.Center) {
            HorizontalDivider(Modifier.fillMaxWidth(0.7f), color = Cyan, thickness = 2.dp)
        }
        Illustration.Loading -> Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
            QistSkeleton(Modifier.fillMaxWidth(0.65f).height(26.dp))
            QistSkeleton(Modifier.fillMaxWidth().height(138.dp), QistShapes.Card)
            repeat(4) { QistSkeleton(Modifier.fillMaxWidth().height(56.dp), QistShapes.Input) }
        }
        Illustration.Keypad -> listOf("1","2","3","4","5","6","7","8","9","00","0","⌫").chunked(3).forEach { keys ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                keys.forEach { key -> Box(Modifier.weight(1f)) { SecondaryAction(key, { view.tapDigit(key) }) } }
            }
        }
    }
}
