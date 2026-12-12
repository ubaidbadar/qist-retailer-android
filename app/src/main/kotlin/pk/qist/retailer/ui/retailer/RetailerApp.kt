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
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.semantics.Role
import androidx.core.view.WindowCompat
import kotlinx.coroutines.delay
import pk.qist.retailer.ui.layout.RetailerViewport
import androidx.compose.ui.text.rememberTextMeasurer

internal enum class Page {
    Splash, SignIn, Account, Shop, Methods, Forgot, Reset, Home, Customers, Dues, Phones, More, Inbox, Change, Payments
}

private val tabs = mapOf(
    Page.Home to R.drawable.tab_home,
    Page.Customers to R.drawable.retail_customers,
    Page.Dues to R.drawable.tab_plan,
    Page.Phones to R.drawable.phone_outline,
    Page.More to R.drawable.menu,
)

@Composable
private fun Navigation(page: Page, go: (Page) -> Unit) {
    val measurer = rememberTextMeasurer()
    val labelStyle = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
    Column(Modifier.background(Color.White).navigationBarsPadding()) {
        HorizontalDivider(color = Divider)
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val compact = tabs.keys.any { measurer.measure(it.name, labelStyle).size.width > constraints.maxWidth / tabs.size }
            Row(Modifier.fillMaxWidth().selectableGroup()) {
                tabs.forEach { (tab, icon) ->
                    val selected = page == tab
                    val tint = if (selected) Blue else MaterialTheme.colorScheme.onSurfaceVariant
                    Column(Modifier.weight(1f).selectable(selected, role = Role.Tab) { go(tab) }
                        .heightIn(min = 64.dp).padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Icon(painterResource(icon), if (compact) tab.name else null, Modifier.size(22.dp), tint = tint)
                        if (!compact) Text(tab.name, color = tint, style = labelStyle)
                    }
                }
            }
        }
    }
}

@Composable
internal fun RetailerApp() {
    var page by rememberSaveable { mutableStateOf(Page.Splash) }
    var dueFilter by rememberSaveable { mutableIntStateOf(0) }
    var read by rememberSaveable { mutableStateOf(false) }
    var shop by remember { mutableStateOf(ShopDraft()) }
    val book = remember(shop) { CustomerBook() }
    val ledger = remember(book) { Ledger() }
    val billing = remember(book) { Billing() }
    val billingActive = billing.page != null
    val plans = remember(book.rows, ledger) {
        derivedStateOf { book.rows.filter { it.amount > 0 }.map(ledger::plan) }
    }.value
    val displayRows = book.rows.map { row ->
        plans.firstOrNull { it.row.number == row.number }?.let { row.copy(status = it.status) } ?: row
    }
    var sale by remember { mutableStateOf<SaleDraft?>(null) }
    val draft = sale
    fun startSale() { sale = SaleDraft(book.selected) }
    var dialog by remember { mutableStateOf<Pair<String, String>?>(null) }
    fun go(next: Page) {
        if (next == Page.SignIn) {
            shop = ShopDraft()
            read = false
            dueFilter = 0
        }
        page = next
    }
    fun back() {
        if (book.active) return book.back()
        go(when (page) {
            Page.Shop -> Page.Account
            Page.Methods -> Page.Shop
            Page.Account, Page.Forgot -> Page.SignIn
            Page.Reset -> Page.Forgot
            Page.Change, Page.Payments -> Page.More
            else -> Page.Home
        })
    }
    fun preview(title: String) {
        dialog = title to "This action is unavailable in the static preview."
    }
    fun details(row: Record) {
        if (page != Page.Phones) return book.open(row)
        dialog = row.name to "${row.phone}\n${row.model}\nIMEI ${row.imei}"
    }
    BackHandler(book.active || (page != Page.Home && page != Page.SignIn && page != Page.Splash), onBack = ::back)
    val dark = draft?.scanning == true || draft == null && !billingActive && !book.active && (page == Page.Home || page == Page.Splash)
    val showTabs = page in tabs && !billingActive && !book.active && draft == null
    val window = LocalActivity.current?.window
    SideEffect {
        if (window != null) {
            val bars = WindowCompat.getInsetsController(window, window.decorView)
            bars.isAppearanceLightStatusBars = !dark
            bars.isAppearanceLightNavigationBars = page != Page.Splash && draft?.scanning != true
        }
    }
    if (page == Page.Splash) {
        LaunchedEffect(Unit) {
            delay(1400)
            go(Page.SignIn)
        }
        Splash()
        return
    }
    val authentication = draft != null || book.editor != null || when (page) {
        Page.SignIn, Page.Account, Page.Shop, Page.Methods, Page.Forgot, Page.Reset -> true
        else -> false
    }
    RetailerViewport(authentication = authentication) {
        Column(Modifier.fillMaxSize().background(if (dark) Navy else Canvas).statusBarsPadding()) {
            Box(Modifier.weight(1f).background(Canvas).then(if (showTabs) Modifier else Modifier.navigationBarsPadding())) {
                if (billingActive) BillingFlow(billing, ledger, shop.owner.ifBlank { "Ahmed Khan" }, ::preview)
                else if (draft != null) SaleFlow(draft, book, { sale = null }, ::preview)
                else if (book.active) CustomerFlow(book, displayRows, plans, billing::open, ::startSale, ::preview)
                else key(page) {
                    when (page) {
                        Page.SignIn -> SignIn(::go)
                        Page.Account, Page.Shop, Page.Methods -> Setup(page, ::go, ::back, shop)
                        Page.Forgot -> ForgotPassword(::back) { go(Page.Reset) }
                        Page.Reset, Page.Change -> ResetPassword(page == Page.Change, ::back) {
                            go(if (page == Page.Change) Page.More else Page.SignIn)
                        }
                        Page.Home -> Home(plans, ledger.payments(2).collected(), shop, ::go, { dueFilter = it; go(Page.Dues) }, billing::open, ::startSale)
                        Page.Customers, Page.Phones -> Directory(displayRows, page == Page.Phones, { book.search = "" }, ::details) {
                            if (page == Page.Phones) preview("Scan IMEI") else book.editor = Editor.Add
                        }
                        Page.Dues -> Dues(plans, dueFilter, { dueFilter = it }, billing::open)
                        Page.More -> More(shop, ::go, billing::collections, ::preview)
                        Page.Inbox -> Inbox(read, { read = true }, ::back)
                        Page.Payments -> PageColumn {
                            Header("Payment methods", ::back)
                            PaymentOptions(shop)
                        }
                        Page.Splash -> Unit
                    }
                }
            }
            if (showTabs) Navigation(page, ::go)
        }
    }
    dialog?.let { (title, message) ->
        AlertDialog(onDismissRequest = { dialog = null }, title = { Text(title) }, text = { Text(message) },
            containerColor = Color.White, shape = QistShapes.Dialog,
            confirmButton = { TextButton(onClick = { dialog = null }) { Text("Close") } })
    }
}
