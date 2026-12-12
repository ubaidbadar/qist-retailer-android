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
    val name: String, val model: String, val status: Status, val amount: Int, val number: Int,
) {
    val phone get() = "+92 300 123456$number"
    val imei get() = "00000000000000$number"
    val cnic get() = "00000-000000$number-0"
    val initials get() = name.split(" ").joinToString("") { it.take(1) }
}

internal val records = listOf(
    Record("Ali Raza", "Tecno Spark 40", Status.Active, 7500, 1),
    Record("Sara Khan", "Samsung A16", Status.Overdue, 8200, 2),
    Record("Usman Malik", "Infinix Hot 50", Status.Locked, 6300, 3),
    Record("Ayesha Noor", "Redmi Note 14", Status.Active, 9600, 4),
    Record("Hamza Ali", "Nokia X20", Status.Completed, 5100, 5),
    Record("Bilal Ahmed", "Vivo Y29", Status.Soon, 7800, 6),
)
private val phones = listOf(records[0], records[2], records[1], records[5].copy(status = Status.Pending), records[3], records[4])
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
    phone: Boolean = false, amount: Boolean = false, open: (Record) -> Unit) {
    val stacked = LocalRetailerLayout.current.stackDetails
    Row(Modifier.fillMaxWidth().clickable { open(record) }.heightIn(min = if (phone) 64.dp else 68.dp)
        .padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (phone) ScreenBadge(R.drawable.phone_outline, Blue, BlueBackground, 40, 19)
        else Avatar(record.initials)
        Column(Modifier.weight(1f)) {
            Text(if (phone) record.model else record.name, maxLines = if (stacked) Int.MAX_VALUE else 1, overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(detail, maxLines = if (stacked) Int.MAX_VALUE else 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (stacked) RecordStatus(record, amount, status, Alignment.Start)
        }
        if (!stacked) RecordStatus(record, amount, status, Alignment.End)
        if (phone) Chevron()
    }
}

@Composable
private fun RecordStatus(record: Record, amount: Boolean, status: Status, alignment: Alignment.Horizontal) {
    Column(horizontalAlignment = alignment) {
        if (amount) Text(money(record.amount), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        StatusPill(status)
    }
}

@Composable
private fun Filters(options: List<String>, selected: Int, choose: (Int) -> Unit) {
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
internal fun Directory(phone: Boolean, open: (Record) -> Unit, action: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var filter by rememberSaveable { mutableIntStateOf(0) }
    val options = if (phone) listOf("All", "Locked", "Pending", "Active") else listOf("All", "Active", "Overdue", "Completed")
    val rows = (if (phone) phones else records).filter { row ->
        val term = query.trim().replace(" ", "").replace("-", "")
        val fields = if (phone) listOf(row.name, row.model, row.imei) else listOf(row.name, row.phone, row.cnic)
        (filter == 0 || row.status.label == options[filter]) &&
            fields.any { it.replace(" ", "").replace("-", "").contains(term, ignoreCase = true) }
    }
    PageColumn {
        Header(if (phone) "Phones" else "Customers") {
            if (phone) RoundButton(R.drawable.scan, "Scan IMEI", action)
            else RoundButton(R.drawable.retailer_add, "Add customer", action, Blue)
        }
        Field("Search", query, { query = it }, if (phone) "Search IMEI, model or customer" else "Search name, phone or CNIC", search = true)
        Filters(options, filter) { filter = it }
        Group(rows) { row ->
            RecordRow(row, if (phone) row.name else row.phone, phone = phone, open = open)
        }
    }
}

@Composable
internal fun Dues(selected: Int, choose: (Int) -> Unit, open: (Record) -> Unit) {
    val status = dues[selected]
    val rows = records.filter { it.status != Status.Completed }
    PageColumn {
        Header("Dues")
        Filters(listOf("Today", "Overdue", "Upcoming"), selected, choose)
        AdaptiveGroup(10.dp) { cell ->
            Summary(rows.size.toString(), "Installments", cell)
            Summary(money(rows.sumOf { it.amount }), listOf("Due today", "Overdue total", "Next 7 days")[selected],
                cell, if (selected == 1) Destructive else Navy)
        }
        Group(rows) { row ->
            val detail = if (selected == 1) "${row.number + 1} days late" else "Installment ${row.number} of 12"
            RecordRow(row, detail, status, amount = true, open = open)
        }
    }
}

@Composable
internal fun <T> Group(rows: List<T>, content: @Composable (T) -> Unit) {
    Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)) {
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
