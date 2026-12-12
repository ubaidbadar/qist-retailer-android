package pk.qist.retailer.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.*
import pk.qist.retailer.ui.theme.*

@Composable
internal fun Panel(modifier: Modifier = Modifier, padding: PaddingValues = PaddingValues(QistSpacing.Section), content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier = modifier.fillMaxWidth(), color = Color.White, shape = QistShapes.Card) {
        Column(Modifier.padding(padding), content = content)
    }
}

@Composable
internal fun ScreenBadge(icon: Int, color: Color, background: Color, size: Int, iconSize: Int = 24) {
    Box(Modifier.size(size.dp).background(background, CircleShape), contentAlignment = Alignment.Center) {
        Icon(painterResource(icon), contentDescription = null, tint = color, modifier = Modifier.size(iconSize.dp))
    }
}

@Composable
internal fun Badge(icon: Int, tint: Color, background: Color) = ScreenBadge(icon, tint, background, 36, 19)

@Composable
internal fun Caption(text: String) {
    Text(text, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
}

@Composable
internal fun Chevron() {
    Icon(painterResource(pk.qist.retailer.R.drawable.chevron_forward), null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
}
