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
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextOverflow

@Composable
internal fun Logo(size: Int) {
    Box(Modifier.size(size.dp).background(Brush.linearGradient(listOf(BrandGradientStart, Blue)), CircleShape),
        contentAlignment = Alignment.Center) {
        Icon(painterResource(R.drawable.ic_launcher_foreground), null, Modifier.fillMaxSize(), tint = Color.White)
    }
}

@Composable
internal fun Header(title: String, back: (() -> Unit)? = null, action: @Composable () -> Unit = {}) {
    Row(Modifier.fillMaxWidth().heightIn(min = 44.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
        if (back != null) RoundButton(R.drawable.notice_back, "Back", back)
        Text(title, Modifier.weight(1f).semantics { heading() },
            style = if (back == null) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.headlineSmall)
        action()
    }
}

@Composable
internal fun RoundButton(icon: Int, label: String, click: () -> Unit, background: Color = Color.White) {
    IconButton(onClick = click, modifier = Modifier.size(44.dp).background(background, CircleShape)) {
        Icon(painterResource(icon), label, Modifier.size(20.dp), tint = if (background == Color.White) Navy else Color.White)
    }
}

@Composable
internal fun Action(
    label: String, click: () -> Unit, modifier: Modifier = Modifier,
    secondary: Boolean = false, icon: Int? = null, accent: Boolean = false,
) {
    val tint = if (accent) Blue else Navy
    Button(
        onClick = click,
        modifier = modifier.fillMaxWidth().heightIn(min = 56.dp),
        colors = ButtonDefaults.buttonColors(if (secondary) Color.White else Blue, if (secondary) tint else Color.White),
        border = if (secondary) BorderStroke(1.dp, if (accent) Blue else InputBorder) else null,
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
    ) {
        if (icon != null) {
            Icon(painterResource(icon), null, Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
        }
        Text(label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
internal fun Field(
    label: String, value: String, change: (String) -> Unit, hint: String,
    phone: Boolean = false, password: Boolean = false, error: String? = null, search: Boolean = false,
) {
    var visible by remember { mutableStateOf(false) }
    var focused by remember { mutableStateOf(false) }
    val shape = if (search) CircleShape else QistShapes.Input
    val outline = when {
        error != null -> Destructive
        focused -> Blue
        else -> InputBorder
    }
    Column {
        if (!search) {
            Text(label, style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(6.dp))
        }
        BasicTextField(
            value = value, onValueChange = { change(if (phone) it.filter(Char::isDigit).take(10) else it) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().onFocusChanged { focused = it.isFocused }
                .semantics { contentDescription = label },
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = Navy),
            cursorBrush = SolidColor(Blue),
            visualTransformation = if (password && !visible) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = when {
                phone -> KeyboardType.Phone
                password -> KeyboardType.Password
                else -> KeyboardType.Text
            }),
        ) { input ->
            Row(Modifier.fillMaxWidth().heightIn(min = if (search) 48.dp else 52.dp)
                .background(Color.White, shape).border(if (focused || error != null) 2.dp else 1.dp, outline, shape)
                .padding(start = 16.dp, end = if (password) 4.dp else 16.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (phone) Text("+92", fontWeight = FontWeight.Bold)
                if (search) Icon(painterResource(R.drawable.retailer_search), null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Box(Modifier.weight(1f)) {
                    if (value.isEmpty()) Text(hint, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    input()
                }
                if (password) IconButton(onClick = { visible = !visible }) {
                    Icon(painterResource(if (visible) R.drawable.password_eye_off else R.drawable.password_eye),
                        if (visible) "Hide password" else "Show password", Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        if (error != null) Row(Modifier.padding(top = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(R.drawable.notice_overdue), null, Modifier.size(16.dp), tint = Destructive)
            Text(error, Modifier.padding(start = 6.dp), style = MaterialTheme.typography.labelMedium, color = Destructive)
        }
    }
}

@Composable
internal fun Info(icon: Int, message: String) {
    Row(Modifier.fillMaxWidth().background(BlueBackground, QistShapes.Input).padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Icon(painterResource(icon), null, Modifier.size(18.dp), tint = Blue)
        Text(message, style = MaterialTheme.typography.bodyMedium)
    }
}
