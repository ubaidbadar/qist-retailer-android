package pk.qist.retailer.ui.retailer

import androidx.compose.runtime.*
import kotlinx.coroutines.CoroutineScope
import pk.qist.retailer.core.QistField
import pk.qist.retailer.core.QistForm
import java.text.NumberFormat
import java.util.Locale

/** Process-local fixtures for the linked design previews. Never used for authentication or IO. */
internal class RetailerSample {
    var branch by mutableStateOf("All branches")
    var amount by mutableStateOf("8750")
    var method by mutableStateOf("Cash")
    var customer by mutableStateOf("Hamza Sheikh")
    var phone by mutableStateOf("Infinix Hot 50")
    var imei by mutableStateOf("356938035643817")
    val drafts = mutableMapOf<Route, Map<String, String>>()
}

private fun Long?.isZeroOrEmpty() = this == null || this == 0L

internal fun digits(text: String) = text.filter { it in '0'..'9' }.take(9)
internal fun currency(text: String): String =
    "Rs " + NumberFormat.getIntegerInstance(Locale.US).format(digits(text).toLongOrNull() ?: 0L)

@Composable
internal fun rememberScreenPresenter(screen: Screen, sample: RetailerSample, open: (Route) -> Unit,
    notify: (String) -> Unit): ScreenPresenter {
    val scope = rememberCoroutineScope()
    val latestOpen = rememberUpdatedState(open)
    val latestNotify = rememberUpdatedState(notify)
    return remember(screen, sample, scope) {
        ScreenPresenter(screen, sample, scope, { latestOpen.value(it) }, { latestNotify.value(it) })
    }
}

internal class ScreenPresenter(val screen: Screen, val sample: RetailerSample, scope: CoroutineScope,
    private val open: (Route) -> Unit, private val notify: (String) -> Unit) {
    val route = screen.route
    private val fields = (screen.tools + screen.body + screen.footer).leaves().filterIsInstance<Field>()
    private val initial = fields.associate { it.label to it.initial }.toMutableMap().apply {
        putAll(sample.drafts[route].orEmpty())
        if (route == Route.CollectWallet) put("Amount received (Rs)", sample.amount)
    }
    val form = QistForm(initial.toMap(), scope, initial.keys, validate = { values ->
        buildMap {
            fields.filter { it.label == "Reason" && values[it.label].isNullOrBlank() }
                .forEach { put(it.label, "Enter a reason to continue.") }
            if (route == Route.CollectWallet && digits(values["Amount received (Rs)"].orEmpty()).toLongOrNull().isZeroOrEmpty())
                put("Amount received (Rs)", "Enter a payment amount.")
        }
    }, submit = { values: Map<String, String> -> values })
    private val choices = mutableStateMapOf<Choices, Int>()
    private val toggles = mutableStateMapOf<Toggle, Boolean>()
    private var selectedEntry by mutableStateOf<String?>(null)
    private var replaceAmount = true

    fun field(label: String) = QistField<Map<String, String>, String>(label, { it[label].orEmpty() },
        { values, value -> values + (label to value) })

    fun change(input: Field, value: String) {
        form.change(field(input.label), value)
        if (route == Route.CollectWallet && input.label == "Amount received (Rs)") sample.amount = digits(value)
    }

    fun isChecked(toggle: Toggle) = toggles[toggle] ?: toggle.checked
    fun toggle(toggle: Toggle, value: Boolean) { toggles[toggle] = value }

    fun selection(group: Choices): Int = if (isPaymentMethod(group)) group.labels.indexOf(sample.method)
        else choices[group] ?: group.selected

    private fun isPaymentMethod(group: Choices) = route in setOf(Route.CollectAmount, Route.CollectWallet) &&
        group.labels.firstOrNull() == "Cash"

    fun choose(group: Choices, index: Int) {
        val value = group.labels[index]
        choices[group] = index
        when {
            isPaymentMethod(group) -> {
                sample.method = value
                open(if (value == "Cash") Route.CollectAmount else Route.CollectWallet)
            }
            route == Route.CollectAmount -> {
                sample.amount = listOf("8750", "17500", "35000")[index]
                replaceAmount = true
            }
            else -> group.targets[index]?.let(open)
        }
    }

    fun tapDigit(key: String) {
        sample.amount = when {
            key == "⌫" -> sample.amount.dropLast(1)
            replaceAmount -> digits(key)
            else -> digits(sample.amount + key)
        }.trimStart('0')
        replaceAmount = false
    }

    fun selected(entry: Entry): Boolean = when (route) {
        Route.BranchSwitcher -> entry.title == sample.branch
        Route.SaleCustomer -> entry.title == sample.customer
        Route.SalePhone -> entry.title.substringBefore(" ·") == sample.phone
        else -> entry.title == selectedEntry
    }

    fun select(entry: Entry) {
        entry.target?.let { open(it); return }
        selectedEntry = entry.title
        when (route) {
            Route.BranchSwitcher -> { sample.branch = entry.title; open(Route.Main) }
            Route.SaleCustomer -> sample.customer = entry.title
            Route.SalePhone -> {
                sample.phone = entry.title.substringBefore(" ·")
                sample.imei = entry.detail.substringAfter("IMEI ").substringBefore(' ')
            }
            else -> Unit
        }
    }

    fun matches(entry: Entry, values: Map<String, String>): Boolean {
        val query = values.entries.firstOrNull { it.key.startsWith("Search") || it.key.startsWith("Find ") }?.value.orEmpty()
        val text = entry.title + " " + entry.detail
        if (!text.contains(query.trim(), ignoreCase = true)) return false
        val filter = choices.entries.firstOrNull()?.let { it.key.labels[it.value] }
        return when (route) {
            Route.Customers -> when (filter) {
                "Overdue" -> text.contains("late") || text.contains("Locked")
                "Due today" -> text.contains("Due today")
                "Clear" -> listOf("New", "Completed", "On time").any { text.contains(it) }
                else -> true
            }
            Route.Inventory -> filter == null || filter == "In stock"
            else -> true
        }
    }

    fun act(action: Action) {
        if (action.disabled) return
        val target = action.target ?: run { notify(action.label); return }
        if (target == Route.Receipt && route == Route.CollectAmount && sample.amount.toLongOrNull().isZeroOrEmpty()) {
            notify("Enter a payment amount")
            return
        }
        if (action.primary && fields.isNotEmpty()) {
            form.submit { values ->
                sample.drafts[route] = values.filterKeys { key -> fields.none { it.label == key && it.password } }
                open(target)
            }
        } else open(target)
    }

    fun display(text: String): String = when (route) {
        Route.Main, Route.HomeNew -> if (text == "All branches") sample.branch else text
        Route.CollectAmount, Route.CollectWallet, Route.Receipt -> when {
            text == "Cash" && route == Route.Receipt -> sample.method
            text.contains("Rs 8,750") -> text.replace("Rs 8,750", currency(sample.amount))
            text == "Rs 26,250" -> currency((35000L - (sample.amount.toLongOrNull() ?: 0L)).coerceAtLeast(0).toString())
            else -> text
        }
        Route.SaleReview, Route.SetupQr, Route.SetupDone -> text.replace("Hamza Sheikh", sample.customer)
            .replace("Infinix Hot 50", sample.phone).replace("356938035643817", sample.imei)
        else -> text
    }
}
