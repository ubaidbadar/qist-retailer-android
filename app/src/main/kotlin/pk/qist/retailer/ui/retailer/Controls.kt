package pk.qist.retailer.ui.retailer

import androidx.compose.foundation.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.*
import pk.qist.retailer.R
import pk.qist.retailer.ui.theme.*
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextOverflow
import pk.qist.retailer.ui.layout.LocalRetailerLayout

@Composable
internal fun Logo(size: Int) {
    Box(Modifier.size(size.dp).background(Brush.linearGradient(listOf(BrandGradientStart, Blue)), CircleShape),
        contentAlignment = Alignment.Center) {
        Icon(painterResource(R.drawable.ic_launcher_foreground), null, Modifier.fillMaxSize(), tint = Color.White)
    }
}

internal fun stackHeaderAction(compact: Boolean, width: Int, title: Int, gap: Int, action: Int): Boolean =
    compact || title + gap + action > width

@Composable
internal fun Header(title: String, back: (() -> Unit)? = null, action: (@Composable () -> Unit)? = null) {
    val stack = LocalRetailerLayout.current.stackDetails
    val gap = QistSpacing.Item
    // Measure the actual label and action so intermediate font sizes also fit.
    androidx.compose.ui.layout.Layout(
        modifier = Modifier.fillMaxWidth(),
        content = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(gap)) {
                if (back != null) RoundButton(R.drawable.notice_back, "Back", back)
                Text(title, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineMedium)
            }
            if (action != null) Box { action() }
        },
    ) { children, constraints ->
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val heading = children.first().measure(loose)
        val button = children.getOrNull(1)?.measure(loose)
        val width = constraints.maxWidth
        val stacked = button != null && stackHeaderAction(stack, width, heading.width, gap.roundToPx(), button.width)
        val buttonHeight = button?.height ?: 0
        val height = if (stacked) heading.height + buttonHeight else maxOf(heading.height, buttonHeight)
        layout(width, height) {
            heading.placeRelative(0, if (stacked) 0 else (height - heading.height) / 2)
            button?.placeRelative(width - button.width, if (stacked) heading.height else (height - buttonHeight) / 2)
        }
    }
}

@Composable
internal fun RoundButton(icon: Int, label: String, click: () -> Unit, background: Color = Color.White, tint: Color = if (background == Color.White) Navy else Color.White) {
    FilledIconButton(
        onClick = click, modifier = Modifier.size(48.dp),
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = background, contentColor = tint,
        ),
    ) { Icon(painterResource(icon), label) }
}

@Composable
internal fun Action(
    label: String, click: () -> Unit, modifier: Modifier = Modifier,
    secondary: Boolean = false, icon: Int? = null, accent: Boolean = false, enabled: Boolean = true, cyan: Boolean = false, destructive: Boolean = false,
) {
    val tint = if (accent) Blue else Navy
    Button(
        onClick = click, enabled = enabled,
        modifier = modifier.fillMaxWidth().heightIn(min = 54.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = when { destructive -> Destructive; cyan -> Cyan; secondary -> Color.White; else -> Blue },
            contentColor = if (secondary || cyan) tint else Color.White,
            disabledContainerColor = InputBorder, disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
        border = if (secondary) BorderStroke(1.dp, if (accent) Blue else InputBorder) else null,
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
    ) {
        if (icon != null) {
            Icon(painterResource(icon), null, Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
        }
        Text(label, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
internal fun Field(
    label: String, value: String, change: (String) -> Unit, hint: String,
    phone: Boolean = false, password: Boolean = false, error: String? = null, search: Boolean = false,
    modifier: Modifier = Modifier, numeric: Boolean = false, readOnly: Boolean = false, leading: Int? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    var visible by remember { mutableStateOf(false) }
    Column {
        if (!search) {
            Text(label, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (phone) {
                Surface(
                    modifier = Modifier.width(84.dp).heightIn(min = 56.dp),
                    shape = QistShapes.Input, color = Color.White, border = BorderStroke(1.dp, InputBorder),
                ) {
                    Box(contentAlignment = Alignment.Center) { Text("+92", style = MaterialTheme.typography.titleMedium) }
                }
            }
            OutlinedTextField(
                value = value, readOnly = readOnly,
                onValueChange = { change(if (phone) it.filter(Char::isDigit).take(10) else it) },
                singleLine = true,
                modifier = modifier.weight(1f).heightIn(min = 56.dp).semantics { contentDescription = label },
                placeholder = { Text(hint, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                shape = if (search) CircleShape else QistShapes.Input,
                isError = error != null,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White, focusedContainerColor = Color.White,
                    errorContainerColor = Color.White, errorBorderColor = Destructive,
                    unfocusedBorderColor = if (password) Blue else InputBorder, focusedBorderColor = Blue,
                ),
                visualTransformation = if (password && !visible) PasswordVisualTransformation() else VisualTransformation.None,
                keyboardOptions = KeyboardOptions(keyboardType = when {
                    numeric -> KeyboardType.Number
                    phone -> KeyboardType.Phone
                    password -> KeyboardType.Password
                    else -> KeyboardType.Text
                }),
                leadingIcon = if (!search && leading == null) null else ({
                    Icon(painterResource(leading ?: R.drawable.retailer_search), null, Modifier.size(18.dp))
                }),
                trailingIcon = if (!password) trailing else ({
                    IconButton(onClick = { visible = !visible }) {
                        Icon(painterResource(if (visible) R.drawable.password_eye_off else R.drawable.password_eye),
                            if (visible) "Hide password" else "Show password")
                    }
                }),
            )
        }
        if (error != null) Row(Modifier.padding(top = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(R.drawable.notice_overdue), null, Modifier.size(16.dp), tint = Destructive)
            Text(error, Modifier.padding(start = 6.dp), style = MaterialTheme.typography.labelMedium, color = Destructive)
        }
    }
}

@Composable
internal fun Info(icon: Int, message: String, warning: Boolean = false) {
    val tint = if (warning) DueAmber else Blue
    Row(Modifier.fillMaxWidth().background(if (warning) DueBackground else BlueBackground, QistShapes.Input).padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Icon(painterResource(icon), null, Modifier.size(18.dp), tint = tint)
        Text(message, color = if (warning) tint else Navy, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
internal fun AmountField(label: String, value: String, error: String? = null, change: (String) -> Unit) {
    Field(label, value, { change(it.digits().take(9)) }, "0", numeric = true, error = error,
        trailing = { Text("Rs.", style = MaterialTheme.typography.labelLarge) })
}

@Composable
internal fun CheckLine(text: String, checked: Boolean, change: (Boolean) -> Unit) {
    Row(Modifier.toggleable(checked, role = Role.Checkbox, onValueChange = change),
        horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
        Checkbox(checked, onCheckedChange = null)
        Text(text, style = MaterialTheme.typography.bodyMedium)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DateField(label: String, value: Long?, display: String = value?.let { dueDate(it) }.orEmpty(),
    error: String? = null, change: (Long) -> Unit) {
    var picking by remember { mutableStateOf(false) }
    Box {
        Field(label, display, {}, "Select date", readOnly = true,
            leading = R.drawable.tab_plan, trailing = { Icon(painterResource(R.drawable.chevron_down), null) },
            error = error)
        Box(Modifier.matchParentSize().clickable(role = Role.Button, onClickLabel = label) { picking = true })
    }
    if (picking) {
        val state = rememberDatePickerState(initialSelectedDateMillis = value)
        DatePickerDialog(onDismissRequest = { picking = false }, confirmButton = {
            TextButton(enabled = state.selectedDateMillis != null, onClick = {
                state.selectedDateMillis?.let(change)
                picking = false
            }) { Text("Done") }
        }, dismissButton = { TextButton(onClick = { picking = false }) { Text("Cancel") } }) { DatePicker(state) }
    }
}
