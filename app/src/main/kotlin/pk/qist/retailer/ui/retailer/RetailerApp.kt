package pk.qist.retailer.ui.retailer

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import pk.qist.retailer.R
import pk.qist.retailer.ui.DesignGallery
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.layout.QistViewport
import pk.qist.retailer.ui.theme.*

private val tabs = listOf(
    QistNavigationItem(Route.Main, "Home", R.drawable.tab_home),
    QistNavigationItem(Route.Customers, "Customers", R.drawable.retail_customers),
    QistNavigationItem(Route.QuickActions, "New", R.drawable.retailer_add, prominent = true),
    QistNavigationItem(Route.LocksOverdue, "Locks", R.drawable.detail_lock),
    QistNavigationItem(Route.More, "More", R.drawable.retail_grid),
)

private fun initialHistory(route: Route): ArrayList<String> {
    val parent = when (route) {
        Route.QuickActions, Route.BranchSwitcher -> Route.Main
        Route.VoidPayment -> Route.Receipt
        Route.LockConfirm, Route.UnlockConfirm, Route.PauseLock -> Route.LocksOverdue
        Route.RejectLock -> Route.LocksApprove
        Route.ContractMenu -> Route.Contract
        Route.CancelContract -> Route.SaleTerms
        Route.FactoryReset -> Route.ContractPhone
        Route.GuarantorAdd -> Route.Customers
        Route.DeleteCustomer -> Route.Customer
        Route.TransferPhone, Route.DeletePhone -> Route.Inventory
        Route.Logout -> Route.More
        else -> null
    }
    return if (parent == null) arrayListOf(route.name) else arrayListOf(parent.name, route.name)
}

@Composable
internal fun RetailerApp(initialRoute: Route = Route.Main) {
    var history by rememberSaveable { mutableStateOf(initialHistory(initialRoute)) }
    var index by rememberSaveable { mutableStateOf(false) }
    var gallery by rememberSaveable { mutableStateOf(false) }
    val sample = remember { RetailerSample() }
    val current = screens.getValue(Route.valueOf(history.last()))
    val overlay = current.presentation != Presentation.Page
    val page = if (overlay) history.asReversed().map { screens.getValue(Route.valueOf(it)) }
        .firstOrNull { it.presentation == Presentation.Page } ?: screens.getValue(Route.Main) else current
    val back = {
        when {
            gallery -> gallery = false
            index -> index = false
            history.size > 1 -> history = ArrayList(history.dropLast(1))
            else -> Unit
        }
    }
    BackHandler(gallery || index || history.size > 1) { back() }
    val open: (Route) -> Unit = { route ->
        index = false
        if (route != current.route) {
            val path = if (overlay) history.dropLast(1) else history
            val previous = path.indexOf(route.name)
            history = when {
                route == Route.SignIn -> arrayListOf(Route.SignIn.name)
                previous >= 0 -> ArrayList(path.take(previous + 1))
                else -> ArrayList(path + route.name)
            }
        }
    }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val unavailable: (String) -> Unit = { label ->
        scope.launch { snackbar.qistMessage("$label is available as a design preview.") }
    }
    QistViewport(authentication = page.route in Route.SignIn..Route.ChangePassword) {
        when {
            gallery -> DesignGallery()
            index -> ScreenIndex(back, open) { gallery = true }
            else -> {
                Scaffold(containerColor = androidx.compose.ui.graphics.Color(0xffF2F4F9), snackbarHost = { QistSnackbarHost(snackbar) },
                    bottomBar = {
                        if (page.tabs) QistNavigationBar(tabs, when (page.route) {
                            Route.HomeStaff, Route.HomeNew, Route.Loading -> Route.Main
                            Route.EmptyCustomers -> Route.Customers
                            Route.LocksStaff, Route.LocksApprove, Route.LocksHistory, Route.LocksWaiting, Route.NobodyLate -> Route.LocksOverdue
                            else -> page.route
                        }, { target ->
                            val staff = page.route == Route.HomeStaff || page.route == Route.LocksStaff
                            open(when {
                                staff && target == Route.LocksOverdue -> Route.LocksStaff
                                staff && target == Route.Main -> Route.HomeStaff
                                else -> target
                            })
                        })
                    },
                ) { insets ->
                    key(page.route) {
                        val view = rememberScreenPresenter(page, sample, open, unavailable)
                        Column(Modifier.fillMaxSize().padding(insets).consumeWindowInsets(insets).imePadding()) {
                            Blocks(page.tools, view)
                            BoxWithConstraints(Modifier.weight(1f).fillMaxWidth()) {
                                val bodyHeight = maxHeight
                                Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())
                                    .heightIn(min = bodyHeight)) {
                                    page.body.forEach { item ->
                                        if (item is Part && (item.style.main == Align.Center || page.route == Route.Splash))
                                            ReferencePart(item, view, Modifier.fillMaxWidth().heightIn(min = bodyHeight))
                                        else Blocks(listOf(item), view)
                                    }
                                    if (page.route == Route.More) SecondaryAction("Browse screen previews", { index = true })
                                }
                            }
                            Blocks(page.footer, view)
                        }
                    }
                }
                if (overlay) key(current.route) {
                    val view = rememberScreenPresenter(current, sample, open, unavailable)
                    if (current.presentation == Presentation.Sheet) QistBottomSheet(back) {
                        Column(Modifier.fillMaxWidth().imePadding().verticalScroll(rememberScrollState()).padding(QistSpacing.Screen),
                            verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                            Blocks(current.body, view)
                        }
                    } else {
                        val parts = current.body.leaves()
                        val buttons = parts.filterIsInstance<Action>()
                        QistDialog(current.title, parts.filterIsInstance<Copy>().joinToString(" ") { it.text },
                            buttons.last().label, { view.act(buttons.last()) }, back,
                            R.drawable.detail_shield, dismissLabel = buttons.first().label,
                            destructive = current.route != Route.Logout,
                            content = { Blocks(parts.filterIsInstance<Field>(), view) })
                    }
                }
            }
        }
    }
}

@Composable
private fun ScreenIndex(back: () -> Unit, open: (Route) -> Unit, gallery: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(QistSpacing.Screen),
        verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            QistBackButton(back)
            Text("Screen previews", style = MaterialTheme.typography.headlineMedium)
        }
        Caption("Sample retailer data. Payments, sign-in and device actions are simulated.")
        QistTextField("Find a screen", query, { query = it })
        LazyColumn {
            if (query.isBlank()) item { SecondaryAction("Design system", gallery) }
            items(screens.values.filter { it.description.contains(query, true) }, key = { it.route.name }) { page ->
                DetailRow(page.description, "", "", R.drawable.detail_document, onClick = { open(page.route) })
            }
        }
    }
}
