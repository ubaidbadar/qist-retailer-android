package pk.qist.retailer.ui.retailer

import androidx.compose.runtime.*
import java.text.SimpleDateFormat
import java.util.*

internal enum class SaleStage { Customer, Phone, Plan, Confirm, Setup, Code, Progress, Failed, Complete }

internal class SaleDraft(initial: Record?) {
    var stage by mutableStateOf(if (initial == null) SaleStage.Customer else SaleStage.Phone)
    var selected by mutableStateOf(initial)
    var query by mutableStateOf("")
    var adding by mutableStateOf(false)
    var scanning by mutableStateOf(false)
    var model by mutableStateOf("")
    var variant by mutableStateOf("")
    var imei by mutableStateOf("")
    var secondImei by mutableStateOf("")
    var condition by mutableStateOf("New, sealed box")
    var total by mutableStateOf("")
    var advance by mutableStateOf("")
    var duration by mutableIntStateOf(1)
    var customMonths by mutableStateOf("")
    var due by mutableStateOf<Long?>(null)
    var generation by mutableIntStateOf(1)
    val months get() = terms[duration].toIntOrNull() ?: customMonths.toIntOrNull() ?: 0
    val plan get() = schedule(total, advance, months)
    val phoneValid get() = model.isNotBlank() && variant.isNotBlank() && imei.length == 15 &&
        (secondImei.isEmpty() || (secondImei.length == 15 && secondImei != imei))

    fun back(exit: () -> Unit) {
        when {
            scanning -> scanning = false
            adding -> adding = false
            stage == SaleStage.Customer || stage == SaleStage.Complete -> exit()
            stage == SaleStage.Failed -> stage = SaleStage.Code
            else -> stage = SaleStage.entries[stage.ordinal - 1]
        }
    }
}

internal val terms = listOf("3", "6", "9", "12", "Other")
internal data class Schedule(val total: Int, val advance: Int, val months: Int) {
    val monthly = (total - advance) / months
    val last = monthly + (total - advance) % months
    val description get() = if (monthly == last) "${money(monthly)} × $months"
        else "${money(monthly)} × ${months - 1} + ${money(last)}"
}

internal fun schedule(price: String, paid: String, months: Int): Schedule? {
    val total = price.toIntOrNull() ?: return null
    val advance = paid.ifBlank { "0" }.toIntOrNull() ?: return null
    if (months <= 0 || advance !in 0 until total || total - advance < months) return null
    return Schedule(total, advance, months)
}

// Material date selections are UTC midnight. Offset from the first due date to preserve month ends.
internal fun dueDate(first: Long?, offset: Int = 0): String {
    if (first == null) return "Select date"
    val utc = TimeZone.getTimeZone("UTC")
    val date = GregorianCalendar(utc).apply {
        timeInMillis = first
        add(Calendar.MONTH, offset)
    }
    return SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).apply { timeZone = utc }.format(date.time)
}
