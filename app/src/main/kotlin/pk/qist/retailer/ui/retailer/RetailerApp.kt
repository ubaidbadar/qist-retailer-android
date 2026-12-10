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
import androidx.compose.ui.res.painterResource
import kotlinx.coroutines.launch
import pk.qist.retailer.R
import pk.qist.retailer.ui.DesignGallery
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.layout.QistViewport
import pk.qist.retailer.ui.theme.*

private val tabs = listOf(
    QistNavigationItem(Route.Main, "Home", R.drawable.tab_home),
    QistNavigationItem(Route.Customers, "Customers", R.drawable.tab_profile),
    QistNavigationItem(Route.QuickActions, "New", R.drawable.retailer_add),
    QistNavigationItem(Route.LocksOverdue, "Locks", R.drawable.detail_lock),
    QistNavigationItem(Route.More, "More", R.drawable.tab_plan),
)

@Composable
internal fun RetailerApp() {
    var history by rememberSaveable { mutableStateOf(arrayListOf(Route.Main.name)) }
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
                Scaffold(containerColor = Canvas, snackbarHost = { QistSnackbarHost(snackbar) },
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
                        Column(Modifier.fillMaxSize().padding(insets).consumeWindowInsets(insets).imePadding()
                            .padding(horizontal = QistSpacing.Screen)) {
                            val home = page.route in setOf(Route.Main, Route.HomeStaff, Route.HomeNew)
                            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                                if (history.size > 1 && !page.tabs && page.route != Route.SignIn) QistBackButton(back)
                                Column(Modifier.weight(1f)) {
                                    Text(view.display(page.title), style = MaterialTheme.typography.headlineMedium)
                                    if (home) {
                                        val branch = page.tools.filterIsInstance<Action>().firstOrNull { it.target == Route.BranchSwitcher }
                                        if (branch != null) TextButton(onClick = { view.act(branch) }) { Text(view.display(branch.label)) }
                                    }
                                    if (page.subtitle.isNotBlank()) Caption(view.display(page.subtitle))
                                }
                                if (home) {
                                    IconButton(onClick = { open(Route.Search) }) {
                                        Icon(painterResource(R.drawable.retailer_search), "Search")
                                    }
                                    IconButton(onClick = { open(Route.Account) }) {
                                        Icon(painterResource(R.drawable.tab_profile), "My account")
                                    }
                                }
                            }
                            if (!home && page.tools.isNotEmpty()) ActionRow(page.tools, view)
                            Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(vertical = QistSpacing.Item),
                                verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                                Blocks(page.body, view)
                                if (page.route == Route.More) SecondaryAction("Browse screen previews", { index = true })
                            }
                            if (page.footer.isNotEmpty()) Column(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)) { Blocks(page.footer, view) }
                        }
                    }
                }
                if (overlay) key(current.route) {
                    val view = rememberScreenPresenter(current, sample, open, unavailable)
                    if (current.presentation == Presentation.Sheet) QistBottomSheet(back) {
                        Column(Modifier.fillMaxWidth().imePadding().verticalScroll(rememberScrollState()).padding(QistSpacing.Screen),
                            verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                            Text(current.title, style = MaterialTheme.typography.headlineMedium)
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
