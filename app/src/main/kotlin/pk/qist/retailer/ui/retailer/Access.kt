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
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*
import pk.qist.retailer.ui.theme.Canvas
import pk.qist.retailer.ui.theme.Divider
import androidx.compose.ui.text.style.TextAlign

@Composable
internal fun Splash() {
    Column(Modifier.fillMaxSize().background(Navy), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Logo(104)
        Spacer(Modifier.height(20.dp))
        Text("Qist for Retailers", style = MaterialTheme.typography.headlineSmall, color = Color.White)
        Spacer(Modifier.height(8.dp))
        Text("Sell on installments with confidence.", color = Muted)
    }
}

@Composable
internal fun FormPage(
    primary: String, submit: () -> Unit, link: String? = null, linkClick: () -> Unit = {},
    inset: Dp = QistSpacing.Screen, icon: Int? = null, enabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    FormLayout(inset, footer = {
        Action(primary, submit, icon = icon, enabled = enabled)
        if (link != null) TextButton(onClick = linkClick, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text(link)
        }
    }, content = content)
}

@Composable
internal fun FormLayout(
    inset: Dp = QistSpacing.Screen, footer: @Composable ColumnScope.() -> Unit, content: @Composable ColumnScope.() -> Unit,
) {
    BoxWithConstraints(Modifier.fillMaxSize().imePadding()) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = maxHeight)
            .padding(horizontal = inset, vertical = 20.dp), verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
            content()
            Spacer(Modifier.weight(1f))
            footer()
        }
    }
}

@Composable
internal fun SignIn(go: (Page) -> Unit) {
    var number by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rejected by remember { mutableStateOf(false) }
    FormPage("Sign in", {
        if (number.isBlank() && password.isBlank() || number.length == 10 && password == "retailer") go(Page.Home)
        else rejected = true
    }, "Create a shop account", { go(Page.Account) }, QistSpacing.AuthScreen) {
        Box(Modifier.padding(top = 24.dp)) { Logo(64) }
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Sign in to your shop", style = MaterialTheme.typography.headlineMedium)
            Text("Use your phone number and password.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Field("Phone number", number, { number = it; rejected = false }, "3XX XXXXXXX", phone = true)
        Field("Password", password, { password = it; rejected = false }, "Enter your password", password = true,
            error = if (rejected) "Phone number or password is incorrect." else null)
        TextButton(onClick = { go(Page.Forgot) }, modifier = Modifier.align(Alignment.End), contentPadding = PaddingValues(0.dp)) {
            Text("Forgot password?")
        }
    }
}

@Composable
internal fun ForgotPassword(back: () -> Unit, reset: () -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        Column(Modifier.verticalScroll(rememberScrollState()).heightIn(min = maxHeight).padding(QistSpacing.Screen),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Header("Forgot password", back)
            Spacer(Modifier.weight(1f))
            ScreenBadge(R.drawable.key, Blue, BlueBackground, 96, 44)
            Spacer(Modifier.height(20.dp))
            Text("Reset through Qist support", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
            Text("Contact support from your registered number. They will verify your shop and set a new password.",
                Modifier.padding(horizontal = 28.dp, vertical = 12.dp), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Column(Modifier.padding(horizontal = 8.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Action("WhatsApp support", reset, icon = R.drawable.payment_chat)
                Action("Call support", reset, secondary = true, icon = R.drawable.payment_call)
            }
            TextButton(onClick = back) { Text("Back to sign in", color = MaterialTheme.colorScheme.onSurfaceVariant) }
            Spacer(Modifier.weight(1f))
        }
    }
}

internal fun passwordError(value: String) = if (value.length < 8) "Use at least 8 characters." else null

private data class Passwords(val first: String = "", val confirm: String = "") {
    val error: String? get() = passwordError(first) ?: "Passwords do not match.".takeIf { first != confirm }
}

@Composable
private fun PasswordFields(newPassword: Boolean, showError: Boolean, form: RetailerForm<Passwords>) {
    val values = form.value
    Field(if (newPassword) "New password" else "Password", values.first,
        { form.update(values.copy(first = it)) }, "At least 8 characters", password = true)
    Field("Confirm password", values.confirm, { form.update(values.copy(confirm = it)) }, "Type it again",
        password = true, error = if (showError) values.error else null)
}

@Composable
internal fun ResetPassword(change: Boolean, back: () -> Unit, done: () -> Unit) {
    val form = rememberRetailerForm(Passwords()) { it.error == null }
    var attempted by remember { mutableStateOf(false) }
    var complete by remember { mutableStateOf(false) }
    val title = if (change) "Change password" else "Reset password"
    if (complete) {
        FormPage(if (change) "Back to More" else "Back to sign in", done) {
            Header("Password updated", done)
            Info(R.drawable.detail_check, "Preview complete. Your real password has not changed.")
        }
    } else FormPage(title, {
        attempted = true
        form.submit(false) { form.update(Passwords()); complete = true }
    }) {
        Header(title, back)
        Info(R.drawable.detail_shield, "Demo only. Use a sample password to preview this step.")
        PasswordFields(true, attempted, form)
    }
}

@Composable
internal fun Setup(page: Page, go: (Page) -> Unit, back: () -> Unit, shop: ShopDraft) {
    val step = when (page) {
        Page.Account -> 1
        Page.Shop -> 2
        else -> 3
    }
    val passwords = rememberRetailerForm(Passwords()) { it.error == null }
    var attempted by remember { mutableStateOf(false) }
    FormPage(if (step == 3) "Finish setup" else "Continue", {
        when (step) {
            1 -> {
                attempted = true
                if (passwords.value == Passwords()) go(Page.Shop)
                else passwords.submit(false) { go(Page.Shop) }
            }
            2 -> go(Page.Methods)
            else -> go(Page.Home)
        }
    }, when (step) {
        1 -> "I already have an account"
        3 -> "Do this later"
        else -> null
    }, { go(if (step == 1) Page.SignIn else Page.Home) }) {
        Header(when (step) {
            1 -> "Create account"
            2 -> "Your shop"
            else -> "How customers pay you"
        }, back)
        StepProgress(step, when (step) {
            1 -> "Your account"
            2 -> "Shop details"
            else -> "Payment methods"
        })
        when (step) {
            1 -> {
                Field("Your name", shop.owner, { shop.owner = it }, "Full name")
                Field("Phone number", shop.phone, { shop.phone = it }, "3XX XXXXXXX", phone = true)
                PasswordFields(false, attempted, passwords)
            }
            2 -> {
                Field("Shop name", shop.name, { shop.name = it }, "e.g. as on your signboard")
                Field("City", shop.city, { shop.city = it }, "City")
                Field("Shop address", shop.address, { shop.address = it }, "Street and market")
                Field("Support number shown to customers", shop.support, { shop.support = it }, "3XX XXXXXXX", phone = true)
                Info(R.drawable.payment_shop, "Customers see these on the lock screen and in the Qist app.")
            }
            else -> PaymentOptions(shop)
        }
    }
}

internal class ShopDraft {
    var owner by mutableStateOf("")
    var phone by mutableStateOf("")
    var name by mutableStateOf("")
    var city by mutableStateOf("")
    var address by mutableStateOf("")
    var support by mutableStateOf("")
    val enabled = mutableStateListOf(true, true, false, false)
    val displayName get() = name.ifBlank { "Crescent Mobiles" }
}

@Composable
internal fun PaymentOptions(shop: ShopDraft) {
    listOf("Cash at shop", "Easypaisa", "JazzCash", "Bank transfer").forEachIndexed { index, title ->
        Panel(padding = PaddingValues(horizontal = 16.dp, vertical = 9.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ScreenBadge(when (index) {
                    0 -> R.drawable.payment_shop
                    3 -> R.drawable.payment_bank
                    else -> R.drawable.phone_outline
                }, Blue, BlueBackground, 40, 20)
                Column(Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Caption(when (index) {
                        0 -> "Always available at your counter"
                        1 -> "0300 1234567"
                        else -> if (shop.enabled[index]) "Enabled" else "Not added"
                    })
                }
                Switch(checked = shop.enabled[index], onCheckedChange = { shop.enabled[index] = it })
            }
        }
    }
    Info(R.drawable.detail_shield, "Qist does not collect money. These details are only shown to your customers.")
}

@Composable
internal fun StepProgress(step: Int, label: String, total: Int = 3) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            repeat(total) { index ->
                Box(Modifier.weight(1f).height(6.dp).background(if (index < step) Blue else InputBorder, CircleShape))
            }
        }
        Caption("Step $step of $total · $label")
    }
}
