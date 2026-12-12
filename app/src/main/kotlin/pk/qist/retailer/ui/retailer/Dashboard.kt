package pk.qist.retailer.ui.retailer

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*
import pk.qist.retailer.ui.theme.Canvas
import pk.qist.retailer.ui.theme.Divider
import androidx.compose.ui.text.style.TextOverflow

@Composable
internal fun Home(plans: List<Plan>, collected: Int, shop: ShopDraft, go: (Page) -> Unit, showDues: (Int) -> Unit,
    open: (Record) -> Unit, startSale: () -> Unit) {
    val attention = plans.filter { it.next?.let { item -> item.due <= item.today } == true }
    Box(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(Modifier.fillMaxWidth().height(152.dp).background(Navy))
        Column(Modifier.padding(QistSpacing.Screen), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth().padding(bottom = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Assalam o Alaikum", color = Muted, style = MaterialTheme.typography.bodyMedium)
                    Text(shop.displayName, color = Color.White, style = MaterialTheme.typography.headlineSmall,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                RoundButton(R.drawable.detail_bell, "Notifications", { go(Page.Inbox) }, DeepSurface)
            }
            Panel() {
                Caption("Collected this month")
                Text(money(collected), style = MaterialTheme.typography.headlineLarge)
                Spacer(Modifier.height(10.dp))
                ProgressBar(collected / 310000f)
                Spacer(Modifier.height(6.dp))
                Caption("of Rs. 310,000 expected")
            }
            AdaptiveGroup(8.dp) { cell ->
                Summary(attention.count { it.next?.status == Status.Today }.toString(), "Due today", cell.clickable { showDues(0) }, DueAmber)
                Summary(attention.count { it.next?.status == Status.Overdue }.toString(), "Overdue", cell.clickable { showDues(1) }, Destructive)
                Summary(plans.count { it.status == Status.Locked }.toString(), "Locked", cell.clickable { go(Page.Phones) })
            }
            AdaptiveGroup(10.dp) { cell ->
                Action("New sale", startSale, cell, icon = R.drawable.retailer_add)
                Action("Collect", { showDues(0) }, cell, true, R.drawable.retail_cash, true)
            }
            Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Needs attention", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    TextButton({ showDues(0) }, contentPadding = PaddingValues(0.dp)) { Text("View all") }
                }
                attention.take(2).forEach { plan ->
                    HorizontalDivider(color = Divider)
                    DueRow(plan, plan.row.model, open)
                }
            }
        }
    }
}

private data class MenuItem(val label: String, val icon: Int)
private val operations = listOf(
    MenuItem("Reports", R.drawable.retail_chart),
    MenuItem("Collections", R.drawable.retail_cash),
    MenuItem("Staff", R.drawable.retail_customers),
    MenuItem("Payment methods", R.drawable.payment_shop),
    MenuItem("Lock rules", R.drawable.detail_lock),
)
private val settings = listOf(
    MenuItem("Change password", R.drawable.key),
    MenuItem("Language", R.drawable.detail_language),
    MenuItem("Help and support", R.drawable.detail_help),
    MenuItem("Log out", R.drawable.detail_logout),
)

@Composable
internal fun More(shop: ShopDraft, go: (Page) -> Unit, collections: () -> Unit, preview: (String) -> Unit) {
    PageColumn {
        Header("More")
        Panel(Modifier.clickable { preview(shop.displayName) }, PaddingValues(horizontal = 16.dp, vertical = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Avatar(shop.displayName.take(1).uppercase(), 52)
                Column(Modifier.weight(1f)) {
                    Text(shop.displayName, style = MaterialTheme.typography.titleLarge, fontSize = 18.sp)
                    Caption(shop.owner.ifBlank { "Ahmed Khan" } + " · Owner")
                }
                Chevron()
            }
        }
        listOf(operations, settings).forEach { group ->
            Group(group) { item ->
                val logout = item.icon == R.drawable.detail_logout
                MenuRow(item.label, item.icon, if (item.icon == R.drawable.detail_language) "English" else null, logout) {
                    when (item.icon) {
                        R.drawable.detail_logout -> go(Page.SignIn)
                        R.drawable.key -> go(Page.Change)
                        R.drawable.payment_shop -> go(Page.Payments)
                        R.drawable.retail_cash -> collections()
                        else -> preview(item.label)
                    }
                }
            }
        }
    }
}

private data class Notice(val title: String, val subtitle: String, val icon: Int, val tint: Color, val fill: Color)
private val inbox = listOf(
    Notice("Installment overdue", "Sara Khan · 10 min ago", R.drawable.notice_overdue, Destructive, DestructiveBackground),
    Notice("Phone locked", "Infinix Hot 50 · 35 min ago", R.drawable.detail_lock, Navy, Divider),
    Notice("5 installments due today", "2 hours ago", R.drawable.detail_clock, DueAmber, DueBackground),
    Notice("Phone setup complete", "Ali Raza · Yesterday", R.drawable.detail_check, PaidGreen, PaidBackground),
    Notice("Phone offline for 3 days", "Bilal Ahmed · Yesterday", R.drawable.state_offline, Navy, Divider),
)

@Composable
internal fun Inbox(read: Boolean, markRead: () -> Unit, back: () -> Unit) {
    PageColumn {
        Header("Notifications", back) {
            TextButton(onClick = markRead, enabled = !read) {
                Text(if (read) "All read" else "Mark all read")
            }
        }
        Group(inbox) { notice ->
            Row(Modifier.fillMaxWidth().heightIn(min = 72.dp), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ScreenBadge(notice.icon, notice.tint, notice.fill, 40, 20)
                Column {
                    Text(notice.title, style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (read) FontWeight.Normal else FontWeight.Bold)
                    Caption(notice.subtitle)
                }
            }
        }
    }
}

@Composable
internal fun MenuRow(label: String, icon: Int, detail: String? = null, destructive: Boolean = false, click: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = click).heightIn(min = 52.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
        Badge(icon, if (destructive) Destructive else Blue, if (destructive) DestructiveBackground else BlueBackground)
        Text(label, Modifier.weight(1f), color = if (destructive) Destructive else Navy, style = MaterialTheme.typography.titleMedium)
        if (detail != null) Caption(detail)
        Chevron()
    }
}
