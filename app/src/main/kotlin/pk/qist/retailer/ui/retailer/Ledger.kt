package pk.qist.retailer.ui.retailer

import androidx.compose.runtime.*
import java.util.*

internal const val DAY = 86400000L
internal fun localDay(now: Long = System.currentTimeMillis()) =
    (now + TimeZone.getDefault().getOffset(now)) / DAY * DAY

internal fun calendarDate(day: Long, months: Int = 0) =
    GregorianCalendar(TimeZone.getTimeZone("UTC")).apply {
        timeInMillis = day
        add(Calendar.MONTH, months)
    }

internal data class Payment(
    val id: Int, val row: Record, val part: Int, val amount: Int, val date: Long,
    val method: String, val note: String, val time: String, val staff: String, val reason: String? = null,
)

internal data class Installment(val number: Int, val due: Long, val price: Int, val received: Int, val today: Long) {
    val balance get() = price - received
    val status get() = when {
        balance == 0 -> Status.Paid
        due < today -> Status.Overdue
        due == today -> Status.Today
        else -> Status.Upcoming
    }
}

internal data class Plan(val row: Record, val parts: List<Installment>) {
    val total = parts.sumOf { it.price }
    val paid = parts.sumOf { it.received }
    val next = parts.firstOrNull { it.balance > 0 }
    val status = when {
        next == null -> Status.Completed
        row.status == Status.Locked && next.status == Status.Overdue -> Status.Locked
        next.status == Status.Overdue -> Status.Overdue
        row.status == Status.Soon && next.status == Status.Upcoming -> Status.Soon
        else -> Status.Active
    }
}

internal val methods = listOf("Cash", "Easypaisa", "JazzCash", "Bank")
internal val periods = listOf("Today", "Week", "Month", "Custom")
internal fun List<Payment>.collected() = sumOf { if (it.reason == null) it.amount else 0 }

internal class Ledger(val today: Long = localDay()) {
    private val changes = mutableStateMapOf<Pair<Int, Int>, Pair<Long, String>>()
    private val history = mutableStateListOf<Payment>()
    private val count = 5
    private val month = today - (calendarDate(today).get(Calendar.DAY_OF_MONTH) - 1) * DAY
    private val week = today - ((calendarDate(today).get(Calendar.DAY_OF_WEEK) + 5) % 7) * DAY

    init {
        for (row in records) {
            val paid = if (row.status == Status.Completed) count else 2
            for (n in 1..paid) {
                history.add(Payment(history.size + 1, row, n, row.amount, today - (paid - n) * 30 * DAY,
                    methods[row.number % methods.size], "", "${9 + row.number}:15", "Ahmed Khan"))
            }
        }
    }

    fun payments(period: Int, from: Long = today, to: Long = today): List<Payment> {
        val range = when (period) {
            0 -> today..today
            1 -> week..today
            2 -> month..today
            else -> from..to
        }
        return history.filter { it.date in range }.sortedWith(compareByDescending<Payment> { it.date }.thenByDescending { it.id })
    }

    fun plan(row: Record): Plan {
        val paid = IntArray(count)
        history.forEach {
            if (it.row.number == row.number && it.reason == null) paid[it.part - 1] += it.amount
        }
        val anchor = today + DAY * when (row.status) {
            Status.Locked, Status.Overdue -> -row.number
            Status.Soon -> 4
            else -> 0
        }
        return Plan(row, List(count) { i ->
            val due = changes[row.number to (i + 1)]?.first ?: calendarDate(anchor, i - 2).timeInMillis
            Installment(i + 1, due, row.amount, paid[i], today)
        })
    }

    fun collect(row: Record, part: Int, amount: Int, date: Long, method: String, note: String, staff: String): Payment {
        val item = checkNotNull(plan(row).next)
        require(item.number == part && amount in 1..item.balance && date <= today)
        val time = java.text.SimpleDateFormat("HH:mm", Locale.ENGLISH).format(Date())
        val entry = Payment(history.size + 1, row, part, amount, date, method, note.trim(), time, staff)
        history.add(entry)
        return entry
    }

    fun cancel(id: Int, reason: String) {
        val index = history.indexOfFirst { it.id == id }
        require(index >= 0 && reason.isNotBlank() && history[index].reason == null)
        history[index] = history[index].copy(reason = reason.trim())
    }

    fun postpone(row: Record, date: Long, reason: String, later: Boolean): Boolean {
        val plan = plan(row)
        val item = plan.next ?: return false
        if (reason.isBlank() || date <= item.due) return false
        val nextDate = plan.parts.getOrNull(item.number)?.due
        if (!later && nextDate != null && date >= nextDate) return false
        for (part in plan.parts) {
            if (part.number < item.number || part.balance == 0) continue
            val newDate = calendarDate(date, part.number - item.number).timeInMillis
            changes[row.number to part.number] = newDate to reason.trim()
            if (!later) break
        }
        return true
    }
}
