package pk.qist.retailer.ui.retailer

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.layout.LocalRetailerLayout
import pk.qist.retailer.ui.theme.*
import pk.qist.retailer.ui.theme.Canvas
import pk.qist.retailer.ui.theme.Divider

@Composable
internal fun CustomerFlow(book: CustomerBook, displayRows: List<Record>, plans: List<Plan>, open: (Record) -> Unit, startSale: () -> Unit, preview: (String) -> Unit) {
    val mode = book.editor
    val row = book.selected
    when {
        mode != null -> CustomerEditor(book, mode)
        row != null -> Profile(row, book, plans.filter { it.row.number == row.number }, open, startSale, preview)
        else -> Search(book, displayRows)
    }
}

@Composable
internal fun CustomerSearchField(query: String, launch: (() -> Unit)? = null, autoFocus: Boolean = true, change: (String) -> Unit = {}) {
    val focus = remember { FocusRequester() }
    Box {
        Field("Search", query, change, "Search name, phone or CNIC", search = true,
            readOnly = launch != null, modifier = Modifier.focusRequester(focus))
        if (launch != null) {
            Box(Modifier.matchParentSize().clickable(onClickLabel = "Search customers", role = Role.Button, onClick = launch))
        } else if (autoFocus) {
            LaunchedEffect(Unit) { focus.requestFocus() }
        }
    }
}

@Composable
private fun Search(book: CustomerBook, displayRows: List<Record>) {
    val query = book.search.orEmpty()
    val results = displayRows.matching(query)
    PageColumn {
        Header("Search", book::back)
        CustomerSearchField(query) { book.search = it }
        if (results.isEmpty()) {
            Spacer(Modifier.height(56.dp))
            Column(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
                ScreenBadge(R.drawable.retailer_search, Blue, BlueBackground, 96, 44)
                Text("No customer found", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
                Text("Check the spelling, phone number or CNIC.", textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Action("Add new customer", { book.editor = Editor.Add }, icon = R.drawable.retailer_add)
            }
        } else {
            Caption("${results.size} " + if (results.size == 1) "result" else "results")
            DirectoryRows(results, false, book::open)
        }
    }
}

private val shortcuts = listOf("Call" to R.drawable.payment_call, "WhatsApp" to R.drawable.payment_chat,
    "Password" to R.drawable.key, "Edit" to R.drawable.edit)

@Composable
private fun Profile(row: Record, book: CustomerBook, plans: List<Plan>, open: (Record) -> Unit, startSale: () -> Unit, preview: (String) -> Unit) {
    var reset by remember { mutableStateOf(false) }
    val customer = row.customer
    FormPage("New sale for this customer", startSale, icon = R.drawable.retailer_add) {
        Header("Customer", book::back)
        Panel(padding = PaddingValues(horizontal = 14.dp)) { RecordRow(row, row.phone, plans.firstOrNull()?.status ?: row.status) }
        val columns = if (LocalRetailerLayout.current.stackDetails) 2 else 4
        shortcuts.chunked(columns).forEach { group ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                group.forEach { (label, icon) ->
                    Panel(Modifier.weight(1f).clickable {
                        when (icon) {
                            R.drawable.edit -> book.editor = Editor.Edit
                            R.drawable.key -> reset = true
                            else -> preview(label)
                        }
                    }, PaddingValues(vertical = 10.dp)) {
                        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(painterResource(icon), null, Modifier.size(20.dp), tint = Blue)
                            Text(label, style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
                        }
                    }
                }
            }
        }
        Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
            Text("Plans", Modifier.padding(vertical = 8.dp), style = MaterialTheme.typography.titleLarge)
            if (plans.isEmpty()) Caption("No plans yet")
            plans.forEach { plan ->
                HorizontalDivider(color = Divider)
                val date = plan.next?.let { "Next due " + dueDate(it.due) } ?: "Fully paid"
                RecordRow(plan.row, date, plan.status, phone = true, open = open)
            }
        }
        DetailPanel(listOf("CNIC" to row.cnic, "Address" to customer.address, "Guarantor" to customer.guarantor.name))
        Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)) {
            val count = customer.documents.size
            MenuRow("Documents", R.drawable.detail_document, "$count " + if (count == 1) "file" else "files") {
                book.editor = Editor.Documents
            }
        }
    }
    if (reset) CustomerPassword(row.phone, { reset = false }, preview)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CustomerPassword(phone: String, close: () -> Unit, preview: (String) -> Unit) {
    val password = rememberRetailerForm("") { passwordError(it) == null }
    var attempted by remember { mutableStateOf(false) }
    fun submit(action: String) {
        attempted = true
        password.submit(false) {
            close()
            preview(action)
        }
    }
    RetailerSheet("Reset app password", close) {
        Caption("Set a new password for $phone. Share it with the customer in person.")
        Field("New password", password.value, password::update, "At least 8 characters", password = true,
            error = if (attempted) passwordError(password.value) else null)
        Action("Save password", { submit("Save password") })
        Action("Send on WhatsApp", { submit("Send on WhatsApp") }, secondary = true, icon = R.drawable.payment_chat, accent = true)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun RetailerSheet(title: String, close: () -> Unit, body: @Composable () -> Unit) {
    ModalBottomSheet(onDismissRequest = close, shape = QistShapes.Sheet, containerColor = Color.White,
        dragHandle = null, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
        Column(Modifier.imePadding().verticalScroll(rememberScrollState()).padding(QistSpacing.Screen),
            verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, Modifier.weight(1f), style = MaterialTheme.typography.titleLarge)
                RoundButton(R.drawable.close, "Close", close, Canvas, Navy)
            }
            body()
        }
    }
}

@Composable
internal fun DetailPanel(items: List<Pair<String, String>>) {
    Group(items) { (label, value) ->
        val text = value.ifBlank { "—" }
        if (LocalRetailerLayout.current.stackDetails) {
            Column(Modifier.padding(vertical = 10.dp)) {
                Caption(label)
                Text(text, style = MaterialTheme.typography.labelLarge)
            }
        } else {
            Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Caption(label)
                Text(text, Modifier.weight(1f), textAlign = TextAlign.End, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}
