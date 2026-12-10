package pk.qist.retailer.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import pk.qist.retailer.R
import pk.qist.retailer.ui.localization.copy
import pk.qist.retailer.ui.theme.Blue
import pk.qist.retailer.ui.theme.BrandGradientStart
import pk.qist.retailer.ui.theme.Canvas
import pk.qist.retailer.ui.theme.Muted
import pk.qist.retailer.ui.theme.Navy
import pk.qist.retailer.ui.theme.InputBorder
import pk.qist.retailer.ui.theme.QistShapes
import pk.qist.retailer.ui.theme.QistSpacing

internal fun normalizePhone(input: String): String {
    val digits = input.mapNotNull { it.digitToIntOrNull() }.joinToString("")
    return digits.removePrefix("92").removePrefix("0").take(10)
}

@Composable
internal fun PhoneField(phone: String, error: Boolean, enabled: Boolean = true, onChange: (String) -> Unit) {
    val label = copy("Phone number", "فون نمبر")
    Text(label, style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(8.dp))
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.width(84.dp).heightIn(min = 56.dp),
                shape = QistShapes.Input,
                color = Color.White,
                border = BorderStroke(1.dp, InputBorder),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("+92", style = MaterialTheme.typography.titleMedium)
                }
            }
            OutlinedTextField(
                value = phone,
                enabled = enabled,
                onValueChange = onChange,
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                    .semantics { contentDescription = label; contentType = ContentType.PhoneNumber + ContentType.Username },
                singleLine = true,
                placeholder = { Text("3XX XXXXXXX") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                shape = QistShapes.Input,
                isError = error,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    unfocusedBorderColor = InputBorder,
                    focusedBorderColor = Blue,
                ),
            )
        }
    }
}

@Composable
internal fun CodeField(code: String, error: Boolean = false, enabled: Boolean = true, onChange: (String) -> Unit) {
    val label = copy("Six-digit verification code", "چھ ہندسوں کا تصدیقی کوڈ")
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        BasicTextField(
            value = code, enabled = enabled,
            onValueChange = { input -> onChange(input.mapNotNull { it.digitToIntOrNull() }.take(6).joinToString("")) },
            modifier = Modifier.fillMaxWidth().semantics { contentDescription = label },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.Transparent),
            cursorBrush = SolidColor(Color.Transparent),
            decorationBox = { field ->
                Box {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        repeat(6) { index ->
                            Surface(
                                Modifier.weight(1f).heightIn(min = 60.dp),
                                shape = QistShapes.CodeCell,
                                color = if (!enabled) pk.qist.retailer.ui.theme.Divider else if (error) pk.qist.retailer.ui.theme.DestructiveBackground.copy(alpha = 0.4f) else Color.White,
                                border = BorderStroke(if (error || (enabled && index == code.length)) 2.dp else 1.dp,
                                    if (error) pk.qist.retailer.ui.theme.Destructive else if (enabled && index == code.length) Blue else InputBorder),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(code.getOrNull(index)?.toString().orEmpty(), style = MaterialTheme.typography.titleLarge)
                                }
                            }
                        }
                    }
                    Box(Modifier.matchParentSize()) { field() }
                }
            },
        )
    }
}

/** Visibility stays local; passwords never enter saved instance state. */
@Composable
internal fun PasswordField(
    password: String,
    creating: Boolean = false,
    enabled: Boolean = true,
    label: String? = null,
    onChange: (String) -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    Column {
        Text(label ?: copy("Password", "پاس ورڈ"), style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = onChange,
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
                .semantics { contentType = if (creating) ContentType.NewPassword else ContentType.Password },
            enabled = enabled,
            singleLine = true,
            placeholder = { Text(if (creating) copy("Create a password", "پاس ورڈ بنائیں") else copy("Enter your password", "اپنا پاس ورڈ درج کریں")) },
            shape = QistShapes.Input,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { visible = !visible }, enabled = enabled) {
                    Icon(painterResource(if (visible) R.drawable.password_eye_off else R.drawable.password_eye),
                        contentDescription = if (visible) copy("Hide password", "پاس ورڈ چھپائیں") else copy("Show password", "پاس ورڈ دکھائیں"))
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                unfocusedBorderColor = Blue,
                focusedBorderColor = Blue,
            ),
        )
    }
}

