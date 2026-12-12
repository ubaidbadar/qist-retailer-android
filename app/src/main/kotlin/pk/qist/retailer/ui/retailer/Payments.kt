package pk.qist.retailer.ui.retailer

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*
import pk.qist.retailer.ui.theme.Divider

internal enum class BillingPage { Plan, Record, Saved, Receipt, Collections }

internal class Billing {
    var page by mutableStateOf<BillingPage?>(null)
    var row: Record? = null
    var payment: Payment? = null
    var period by mutableIntStateOf(0)
    var range by mutableStateOf(localDay()..localDay())
    var shareRequested = false

    fun open(record: Record) {
        row = record
        page = BillingPage.Plan
    }

    fun collections() {
        row = null
        page = BillingPage.Collections
    }

    fun back() {
        page = when (page) {
            BillingPage.Receipt -> if (row == null) BillingPage.Collections else BillingPage.Saved
            BillingPage.Record, BillingPage.Saved -> BillingPage.Plan
            else -> null
        }
    }
}

@Composable
internal fun BillingFlow(flow: Billing, ledger: Ledger, staff: String, preview: (String) -> Unit) {
    BackHandler(onBack = flow::back)
    val row = flow.row
    val plan = row?.let(ledger::plan)
    val saved = flow.payment
    fun share() = preview("Share receipt")
    when (flow.page) {
        BillingPage.Plan -> PlanPage(checkNotNull(plan), ledger, flow, preview)
        BillingPage.Record -> RecordPayment(checkNotNull(plan), ledger, flow, staff)
        BillingPage.Collections -> Collections(ledger, flow, preview)
        BillingPage.Receipt -> Receipt(checkNotNull(saved), ledger, flow, preview)
        BillingPage.Saved -> {
            val payment = checkNotNull(saved)
            FormLayout(footer = {
                ShareReceipt(::share)
                Action("View receipt", { flow.page = BillingPage.Receipt }, secondary = true)
                TextButton(onClick = flow::back, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text("Done") }
            }) {
                ResultMessage("Payment saved", "${money(payment.amount)} from ${payment.row.name}.",
                    R.drawable.detail_check, PaidGreen, PaidBackground) {
                    if (payment.row.status == Status.Locked && plan?.status != Status.Locked) {
                        Info(R.drawable.notice_unlock, "Unlock request simulated. No phone settings changed.")
                    }
                    if (flow.shareRequested) Caption("Preview only · No WhatsApp message was sent.")
                }
            }
        }
        null -> Unit
    }
}

@Composable
internal fun ProgressBar(fraction: Float) {
    LinearProgressIndicator(progress = { fraction.coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().height(8.dp),
        color = Blue, trackColor = Divider, gapSize = 0.dp, drawStopIndicator = {})
}

@Composable
private fun PlanPage(plan: Plan, ledger: Ledger, flow: Billing, preview: (String) -> Unit) {
    val row = plan.row
    val next = plan.next
    if (next == null) {
        FormLayout(footer = {
            Action("Release phone", { preview("Release phone") }, icon = R.drawable.notice_unlock)
            Action("Share completion receipt", { preview("Share completion receipt") }, secondary = true, icon = R.drawable.detail_share)
        }) {
            Header("Plan", flow::back)
            ResultMessage("Fully paid", "All installments are received. Release the phone so the customer has full control.",
                R.drawable.detail_check, PaidGreen, PaidBackground) {
                DetailPanel(listOf("Customer" to row.name, "Total received" to money(plan.paid)))
            }
        }
        return
    }
    var editing by remember { mutableStateOf(false) }
    FormLayout(footer = {
        Action("Record payment", { flow.page = BillingPage.Record }, icon = R.drawable.retail_cash)
        Action("Phone controls", { preview("Phone controls") }, secondary = true, icon = R.drawable.phone_outline)
    }) {
        Header("Plan", flow::back) { RoundButton(R.drawable.edit, "Change due date", { editing = true }) }
        Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
            RecordRow(row, row.name, plan.status, phone = true)
            ProgressBar(plan.paid.toFloat() / plan.total)
            Spacer(Modifier.height(8.dp))
            AdaptiveGroup(8.dp) { cell ->
                Text("Paid ${money(plan.paid)}", cell, color = PaidGreen, style = MaterialTheme.typography.labelLarge)
                Text("Left ${money(plan.total - plan.paid)}", cell, textAlign = TextAlign.End, style = MaterialTheme.typography.labelLarge)
            }
        }
        Group(plan.parts, "Schedule") { item ->
            RecordRow(row.copy(amount = if (item.balance == 0) item.price else item.balance), dueDate(item.due),
                item.status, amount = true, installment = item.number)
        }
    }
    if (editing) RetailerSheet("Change due date", { editing = false }) {
        var date by remember { mutableLongStateOf(next.due) }
        var reason by remember { mutableStateOf("") }
        var later by remember { mutableStateOf(false) }
        var invalid by remember { mutableStateOf(false) }
        Caption("Move installment ${next.number} when the customer has asked for more time.")
        DateField("New due date", date, error = if (invalid) "Choose a later date before the next installment or move later installments too." else null) {
            date = it
            invalid = false
        }
        Field("Reason", reason, { reason = it }, "Short note")
        CheckLine("Also move the later installments", later) { later = it }
        Action("Save new date", {
            invalid = !ledger.postpone(row, date, reason, later)
            if (!invalid) editing = false
        }, enabled = reason.isNotBlank())
    }
}

@Composable
private fun RecordPayment(plan: Plan, ledger: Ledger, flow: Billing, staff: String) {
    val item = checkNotNull(plan.next)
    var value by remember { mutableStateOf(item.balance.toString()) }
    var method by remember { mutableIntStateOf(0) }
    var date by remember { mutableLongStateOf(ledger.today) }
    var note by remember { mutableStateOf("") }
    var send by remember { mutableStateOf(true) }
    val amount = value.toIntOrNull() ?: 0
    val valid = amount in 1..item.balance
    FormPage("Save payment", {
        if (flow.page == BillingPage.Record) {
            flow.payment = ledger.collect(plan.row, item.number, amount, date, methods[method], note, staff)
            flow.shareRequested = send
            flow.page = BillingPage.Saved
        }
    }, enabled = valid && date <= ledger.today) {
        Header("Record payment", flow::back)
        Panel(padding = PaddingValues(horizontal = QistSpacing.Section)) {
            RecordRow(plan.row, "Installment ${item.number} · due ${dueDate(item.due)}", selected = false)
        }
        AmountField("Amount received", value, if (valid) null else "Enter Rs. 1 to ${money(item.balance)}.") { value = it }
        Text("Payment method", style = MaterialTheme.typography.titleMedium)
        Filters(methods, method) { method = it }
        DateField("Payment date", date, if (date == ledger.today) "Today" else dueDate(date),
            if (date > ledger.today) "Select today or an earlier date." else null) { date = it }
        Field("Note (optional)", note, { note = it }, "Reference or comment")
        if (valid && amount < item.balance) Info(R.drawable.notice_overdue,
            "Part payment. ${money(item.balance - amount)} will stay due on this installment.", warning = true)
        CheckLine("Send receipt to customer on WhatsApp", send) { send = it }
    }
}

@Composable
private fun ShareReceipt(click: () -> Unit) = Action("Share receipt", click, icon = R.drawable.detail_share)

@Composable
private fun Receipt(entry: Payment, ledger: Ledger, flow: Billing, preview: (String) -> Unit) {
    var cancelling by remember { mutableStateOf(false) }
    FormLayout(footer = {
        ShareReceipt { preview("Share receipt") }
        Action("Print or save PDF", { preview("Print or save PDF") }, secondary = true, icon = R.drawable.detail_document)
    }) {
        Header("Receipt", flow::back) {
            if (entry.reason == null) RoundButton(R.drawable.detail_delete, "Cancel payment", { cancelling = true }, DestructiveBackground, Destructive)
        }
        Panel {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (entry.reason == null) ScreenBadge(R.drawable.detail_check, PaidGreen, PaidBackground, 64, 32)
                else ScreenBadge(R.drawable.notice_overdue, Destructive, DestructiveBackground, 64, 32)
                Caption(if (entry.reason == null) "Payment received" else "Payment cancelled")
                Text(money(entry.amount), style = MaterialTheme.typography.headlineLarge)
                Caption(dueDate(entry.date))
            }
        }
        DetailPanel(buildList {
            add("Customer" to entry.row.name)
            add("Phone" to entry.row.model)
            add("Installment" to "${entry.part} of ${ledger.plan(entry.row).parts.size}")
            add("Method" to entry.method)
            add("Received by" to entry.staff)
            add("Receipt no." to "Q-${entry.id.toString().padStart(5, '0')}")
            if (entry.note.isNotBlank()) add("Note" to entry.note)
            entry.reason?.let { add("Cancelled" to it) }
        })
    }
    if (cancelling) Dialog(onDismissRequest = { cancelling = false }) {
        var reason by remember { mutableStateOf("") }
        Surface(shape = QistShapes.Dialog, color = Color.White) {
            Column(Modifier.imePadding().verticalScroll(rememberScrollState()).padding(QistSpacing.Screen),
                horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
                ScreenBadge(R.drawable.detail_delete, Destructive, DestructiveBackground, 64, 30)
                Text("Cancel this payment?", style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
                Caption("The amount will become due again. The record is kept in history.")
                Field("Reason", reason, { reason = it }, "Why is it cancelled?")
                AdaptiveGroup(12.dp) { cell ->
                    Action("Keep", { cancelling = false }, cell, secondary = true)
                    Action("Cancel it", {
                        ledger.cancel(entry.id, reason)
                        cancelling = false
                        flow.page = if (flow.row == null) BillingPage.Collections else BillingPage.Plan
                    }, cell, destructive = true, enabled = reason.isNotBlank())
                }
            }
        }
    }
}

@Composable
private fun Collections(ledger: Ledger, flow: Billing, preview: (String) -> Unit) {
    val range = flow.range
    val rows = ledger.payments(flow.period, range.first, range.last)
    PageColumn {
        Header("Collections", flow::back) {
            RoundButton(R.drawable.detail_document, "Export collections", { preview("Export collections") })
        }
        Filters(periods, flow.period) { flow.period = it }
        if (flow.period == 3) {
            DateField("From", range.first) { flow.range = it..maxOf(it, range.last) }
            DateField("To", range.last) { flow.range = minOf(it, range.first)..it }
        }
        Panel {
            Caption("Total collected")
            Text(money(rows.collected()), style = MaterialTheme.typography.headlineLarge, color = PaidGreen)
            val count = rows.count { it.reason == null }
            Caption(if (count == 1) "1 payment" else "$count payments")
        }
        Group(rows) { entry ->
            val date = if (entry.date == ledger.today) entry.time else dueDate(entry.date)
            RecordRow(entry.row, "$date · " + if (entry.reason == null) entry.method else "Cancelled", payment = entry) {
                flow.payment = entry
                flow.page = BillingPage.Receipt
            }
        }
    }
}
