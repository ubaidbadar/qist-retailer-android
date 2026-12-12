package pk.qist.retailer.ui.retailer

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*

@Composable
internal fun SaleFlow(d: SaleDraft, book: CustomerBook, exit: () -> Unit, preview: (String) -> Unit) {
    val back = { d.back(exit) }
    BackHandler(onBack = back)
    val focus = remember { FocusRequester() }
    var manual by remember { mutableStateOf(false) }
    when {
        d.adding -> CustomerEditor(book, Editor.Add, back) {
            d.selected = book.add(it)
            d.query = ""
            d.adding = false
            d.stage = SaleStage.Phone
        }
        d.scanning -> ScanPreview(back) {
            manual = true
            d.scanning = false
        }
        d.stage >= SaleStage.Setup -> SetupPreview(d, back, exit, preview)
        else -> key(d.stage) {
            val stage = d.stage
            val review = stage == SaleStage.Confirm
            var attempted by remember { mutableStateOf(false) }
            var consent by remember { mutableStateOf(false) }
            val password = rememberRetailerForm("") { passwordError(it) == null }
            val label = when (stage) {
                SaleStage.Plan -> "Review sale"
                SaleStage.Confirm -> "Create sale"
                else -> "Continue"
            }
            FormPage(label, {
                attempted = true
                val ready = when (stage) {
                    SaleStage.Customer -> d.selected != null
                    SaleStage.Phone -> d.phoneValid
                    SaleStage.Plan -> d.plan != null && d.due != null
                    SaleStage.Confirm -> consent && password.isValid
                    else -> false
                }
                if (ready) d.stage = SaleStage.entries[stage.ordinal + 1]
            }, enabled = (stage != SaleStage.Customer || d.selected != null) && (!review || consent)) {
                Header(if (review) "Review sale" else "New sale", back)
                StepProgress(stage.ordinal + 1, stage.name, total = 4)
                when (stage) {
                    SaleStage.Customer -> {
                        CustomerSearchField(d.query, autoFocus = false) {
                            d.query = it
                            d.selected = null
                        }
                        Action("Add new customer", { d.adding = true }, secondary = true, icon = R.drawable.retailer_add, accent = true)
                        val recent = d.query.isBlank()
                        val rows = if (recent) book.rows.take(5) else book.rows.matching(d.query)
                        Group(rows, if (recent) "Recent" else "Results") { row ->
                            RecordRow(row, row.phone, selected = row.number == d.selected?.number) { d.selected = it }
                        }
                    }
                    SaleStage.Phone -> {
                        PhoneFields(d, attempted, focus)
                        if (manual) LaunchedEffect(Unit) {
                            focus.requestFocus()
                            manual = false
                        }
                    }
                    SaleStage.Plan -> PlanFields(d, attempted)
                    SaleStage.Confirm -> {
                        val plan = checkNotNull(d.plan)
                        DetailPanel(listOf(
                            "Customer" to checkNotNull(d.selected).name,
                            "Phone" to d.model, "IMEI" to d.imei,
                            "Total" to money(plan.total), "Advance" to money(plan.advance),
                            "Monthly" to plan.description,
                        ))
                        Field("Customer app password", password.value, password::update, "Set a first password",
                            password = true, error = if (attempted) passwordError(password.value) else null)
                        Row(Modifier.toggleable(consent, role = Role.Checkbox) { consent = it },
                            horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                            Checkbox(consent, onCheckedChange = null)
                            Text("The customer has read and agreed that this phone can be locked if an installment is overdue.",
                                style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    else -> Unit
                }
            }
        }
    }
}

@Composable
private fun PhoneFields(d: SaleDraft, attempted: Boolean, focus: FocusRequester) {
    Field("Brand and model", d.model, { d.model = it }, "e.g. brand, model",
        error = if (attempted && d.model.isBlank()) "Enter a brand and model." else null)
    SelectField("Storage and colour", d.variant, listOf("64 GB · Black", "128 GB · Blue", "128 GB · Black", "256 GB · Silver", "256 GB · Black"),
        if (attempted && d.variant.isEmpty()) "Select storage and colour." else null) { d.variant = it }
    Field("IMEI 1", d.imei, { d.imei = it.digits().take(15) }, "15 digits", numeric = true,
        modifier = Modifier.focusRequester(focus), error = if (attempted && d.imei.length != 15) "Enter a 15-digit IMEI." else null)
    Action("Scan IMEI from box", { d.scanning = true }, secondary = true, icon = R.drawable.scan, accent = true)
    Field("IMEI 2 (optional)", d.secondImei, { d.secondImei = it.digits().take(15) }, "15 digits", numeric = true,
        error = when {
            !attempted || d.secondImei.isEmpty() -> null
            d.secondImei == d.imei -> "Enter a different IMEI."
            d.secondImei.length != 15 -> "Enter a 15-digit IMEI."
            else -> null
        })
    SelectField("Condition", d.condition, listOf("New, sealed box", "Open box", "Used")) { d.condition = it }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlanFields(d: SaleDraft, attempted: Boolean) {
    val plan = d.plan
    val currency: @Composable () -> Unit = { Text("Rs.", style = MaterialTheme.typography.labelLarge) }
    Field("Total installment price", d.total, { d.total = it.digits().take(9) }, "0", numeric = true, trailing = currency)
    Field("Advance received", d.advance, { d.advance = it.digits().take(9) }, "0", numeric = true, trailing = currency)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Number of months", style = MaterialTheme.typography.titleMedium)
        Filters(terms, d.duration) { d.duration = it }
    }
    if (d.duration == terms.lastIndex) {
        Field("Custom months", d.customMonths, { d.customMonths = it.digits().take(3) }, "Months", numeric = true)
    }
    var picking by remember { mutableStateOf(false) }
    Box {
        Field("First due date", d.due?.let { dueDate(it) }.orEmpty(), {}, "Select date", readOnly = true,
            leading = R.drawable.tab_plan, trailing = { Icon(painterResource(R.drawable.chevron_down), null) },
            error = if (attempted && d.due == null) "Select a due date." else null)
        Box(Modifier.matchParentSize().clickable(role = Role.Button, onClickLabel = "Select due date") { picking = true })
    }
    if (picking) {
        val state = rememberDatePickerState(initialSelectedDateMillis = d.due)
        DatePickerDialog(onDismissRequest = { picking = false }, confirmButton = {
            TextButton(enabled = state.selectedDateMillis != null, onClick = {
                d.due = state.selectedDateMillis
                picking = false
            }) { Text("Done") }
        }, dismissButton = { TextButton(onClick = { picking = false }) { Text("Cancel") } }) { DatePicker(state) }
    }
    Panel {
        Caption("Monthly installment")
        Text(money(plan?.monthly ?: 0), style = MaterialTheme.typography.headlineMedium)
        if (attempted && plan == null) Text("Choose a positive term and leave at least Rs. 1 per payment after the advance.", color = Destructive)
        else if (plan != null) {
            Caption("${plan.months} payments" + if (d.due == null) "" else " · last on ${dueDate(d.due, plan.months - 1)}")
            if (plan.last != plan.monthly) Caption("Final payment ${money(plan.last)}")
        }
    }
}
