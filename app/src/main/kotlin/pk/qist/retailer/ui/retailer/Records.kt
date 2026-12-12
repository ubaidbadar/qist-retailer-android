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
import pk.qist.retailer.ui.layout.LocalRetailerLayout
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*
import pk.qist.retailer.ui.theme.Canvas
import pk.qist.retailer.ui.theme.Divider
import androidx.compose.foundation.selection.selectable
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow

internal enum class Status(val label: String, val color: Color, val background: Color, val icon: Int) {
    Paid("Paid", PaidGreen, PaidBackground, R.drawable.detail_check),
    Active("Active", PaidGreen, PaidBackground, R.drawable.detail_check),
    Overdue("Overdue", Destructive, DestructiveBackground, R.drawable.notice_overdue),
    Locked("Locked", Color.White, Navy, R.drawable.detail_lock),
    Completed("Completed", Blue, BlueBackground, R.drawable.detail_check),
    Soon("Due soon", DueAmber, DueBackground, R.drawable.detail_clock),
    Today("Due today", DueAmber, DueBackground, R.drawable.detail_clock),
    Upcoming("Upcoming", Navy, Divider, R.drawable.tab_plan),
    Pending("Pending", Navy, Divider, R.drawable.detail_clock),
}

internal data class Record(
    val customer: Customer, val model: String, val status: Status, val amount: Int, val number: Int,
) {
    val name get() = customer.person.name
    val phone get() = "+92 " + customer.person.mobile.let { it.take(3) + " " + it.drop(3) }
    val imei get() = "00000000000000$number"
    val cnic get() = customer.person.cnic
    val initials get() = name.trim().split(" ").filter(String::isNotBlank).take(2).joinToString("") { it.take(1) }
}

private fun sample(name: String, model: String, status: Status, amount: Int, number: Int) = Record(
    Customer(
        Person(name, "300123456$number", "00000-000000$number-0"),
        family = "Ahmed Ali", address = "Madina Town, Faisalabad",
        documents = setOf(Document.Front, Document.Back, Document.Photo),
        guarantor = Person("Ali Hassan", "3111234567", "00000-0000010-0"), relationship = "Brother",
    ), model, status, amount, number,
)

internal val records = listOf(
    sample("Ali Raza", "Tecno Spark 40", Status.Active, 7500, 1),
    sample("Sara Khan", "Samsung A16", Status.Overdue, 8200, 2),
    sample("Usman Malik", "Infinix Hot 50", Status.Locked, 6300, 3),
    sample("Ayesha Noor", "Redmi Note 14", Status.Active, 9600, 4),
    sample("Hamza Ali", "Nokia X20", Status.Completed, 5100, 5),
    sample("Bilal Ahmed", "Vivo Y29", Status.Soon, 7800, 6),
)
internal fun List<Record>.outstanding() = filter { it.amount > 0 && it.status != Status.Completed }
internal val dues = listOf(Status.Today, Status.Overdue, Status.Upcoming)
internal fun money(amount: Int) = String.format(java.util.Locale.US, "Rs. %,d", amount)

@Composable
internal fun Avatar(text: String, size: Int = 40) {
    Box(Modifier.size(size.dp).background(Navy, CircleShape), contentAlignment = Alignment.Center) {
        Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = if (size == 40) 13.sp else 18.sp)
    }
}

@Composable
private fun StatusPill(status: Status) {
    Row(Modifier.background(status.background, CircleShape).padding(horizontal = 9.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Icon(painterResource(status.icon), null, Modifier.size(12.dp), tint = status.color)
        Text(status.label, color = status.color, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
internal fun AdaptiveGroup(gap: Dp, content: @Composable (Modifier) -> Unit) {
    if (LocalRetailerLayout.current.stackDetails) {
        Column(verticalArrangement = Arrangement.spacedBy(gap)) { content(Modifier.fillMaxWidth()) }
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(gap)) { content(Modifier.weight(1f)) }
    }
}

@Composable
internal fun Summary(value: String, label: String, modifier: Modifier, color: Color = Navy) {
    Panel(modifier) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontSize = 19.sp, color = color)
        Caption(label)
    }
}

@Composable
internal fun RecordRow(record: Record, detail: String, status: Status = record.status,
    phone: Boolean = false, amount: Boolean = false, selected: Boolean? = null,
    installment: Int? = null, payment: Payment? = null, open: ((Record) -> Unit)? = null) {
    val stacked = LocalRetailerLayout.current.stackDetails
    Row(Modifier.fillMaxWidth().then(if (open == null) Modifier else Modifier.clickable { open(record) }).heightIn(min = if (phone) 64.dp else 68.dp)
        .padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (installment != null) Badge(status.icon, status.color, status.background)
        else if (payment != null) ScreenBadge(R.drawable.retail_cash, PaidGreen, PaidBackground, 40, 20)
        else if (phone) ScreenBadge(R.drawable.phone_outline, Blue, BlueBackground, 40, 19)
        else Avatar(record.initials)
        Column(Modifier.weight(1f)) {
            Text(if (installment != null) "Installment $installment" else if (phone) record.model else record.name, maxLines = if (stacked) Int.MAX_VALUE else 1, overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(detail, maxLines = if (stacked) Int.MAX_VALUE else 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (stacked && selected == null) RecordStatus(record, amount, status, payment, Alignment.Start)
        }
        if (selected == true) Icon(painterResource(R.drawable.detail_check), "Selected", tint = Blue)
        if (!stacked && selected == null) RecordStatus(record, amount, status, payment, Alignment.End)
        if (phone && open != null) Chevron()
    }
}

@Composable
private fun RecordStatus(record: Record, amount: Boolean, status: Status, payment: Payment?, alignment: Alignment.Horizontal) {
    Column(horizontalAlignment = alignment) {
        if (payment != null) {
            Text(money(payment.amount), color = if (payment.reason == null) PaidGreen else Destructive, style = MaterialTheme.typography.labelLarge)
            return@Column
        }
        if (amount) Text(money(record.amount), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        StatusPill(status)
    }
}

@Composable
internal fun Filters(options: List<String>, selected: Int, choose: (Int) -> Unit) {
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEachIndexed { index, option ->
            val active = index == selected
            Surface(color = if (active) Blue else Color.White, shape = CircleShape,
                border = if (active) null else BorderStroke(1.dp, InputBorder)) {
                Box(Modifier.selectable(active, role = Role.Tab) { choose(index) }
                    .heightIn(min = 44.dp).padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
                    Text(option, style = MaterialTheme.typography.labelLarge, color = if (active) Color.White else Navy)
                }
            }
        }
    }
}

@Composable
internal fun Directory(records: List<Record>, phone: Boolean, search: () -> Unit, open: (Record) -> Unit, action: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var filter by rememberSaveable { mutableIntStateOf(0) }
    val options = if (phone) listOf("All", "Locked", "Pending", "Active") else listOf("All", "Active", "Overdue", "Completed")
    val source = if (phone) records.filter { it.model.isNotBlank() }.map {
        if (it.status == Status.Soon) it.copy(status = Status.Pending) else it
    } else records
    val rows = source.matching(query, phone).filter { filter == 0 || it.status.label == options[filter] }
    PageColumn {
        Header(if (phone) "Phones" else "Customers") {
            if (phone) RoundButton(R.drawable.scan, "Scan IMEI", action)
            else RoundButton(R.drawable.retailer_add, "Add customer", action, Blue)
        }
        if (phone) Field("Search", query, { query = it }, "Search IMEI, model or customer", search = true)
        else CustomerSearchField("", launch = search)
        Filters(options, filter) { filter = it }
        DirectoryRows(rows, phone, open)
    }
}

@Composable
internal fun DirectoryRows(rows: List<Record>, phone: Boolean, open: (Record) -> Unit) {
    Group(rows) { row ->
        RecordRow(row, if (phone) row.name else row.phone, phone = phone, open = open)
    }
}

@Composable
internal fun DueRow(plan: Plan, detail: String, open: (Record) -> Unit) {
    val item = plan.next ?: return
    RecordRow(plan.row.copy(amount = item.balance), detail, item.status, amount = true) { open(plan.row) }
}

@Composable
internal fun Dues(plans: List<Plan>, selected: Int, choose: (Int) -> Unit, open: (Record) -> Unit) {
    val status = dues[selected]
    val rows = plans.filter { it.next?.status == status }
    PageColumn {
        Header("Dues")
        Filters(listOf("Today", "Overdue", "Upcoming"), selected, choose)
        AdaptiveGroup(10.dp) { cell ->
            Summary(rows.size.toString(), "Installments", cell)
            Summary(money(rows.sumOf { it.next?.balance ?: 0 }), listOf("Due today", "Overdue total", "Upcoming total")[selected],
                cell, if (selected == 1) Destructive else Navy)
        }
        Group(rows) { plan ->
            val item = checkNotNull(plan.next)
            val detail = if (selected == 1) "${(item.today - item.due) / DAY} days late" else "Installment ${item.number} of ${plan.parts.size}"
            DueRow(plan, detail, open)
        }
    }
}

@Composable
internal fun <T> Group(rows: List<T>, title: String? = null, content: @Composable (T) -> Unit) {
    Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)) {
        if (title != null) {
            Text(title, Modifier.padding(vertical = 10.dp), style = MaterialTheme.typography.titleMedium)
            HorizontalDivider(color = Divider)
        }
        if (rows.isEmpty()) Text("No matches found", Modifier.padding(vertical = 16.dp))
        rows.forEachIndexed { index, row ->
            if (index > 0) HorizontalDivider(color = Divider)
            content(row)
        }
    }
}

@Composable
internal fun PageColumn(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(QistSpacing.Screen),
        verticalArrangement = Arrangement.spacedBy(QistSpacing.Section), content = content)
}
