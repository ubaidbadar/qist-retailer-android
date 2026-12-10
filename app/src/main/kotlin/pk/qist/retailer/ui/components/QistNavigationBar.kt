package pk.qist.retailer.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import pk.qist.retailer.ui.theme.Blue

internal data class QistNavigationItem<T>(val id: T, val label: String, val icon: Int)

/** The customer navigation appearance, with retailer destinations supplied by the caller. */
@Composable
internal fun <T> QistNavigationBar(items: List<QistNavigationItem<T>>, selected: T, onSelect: (T) -> Unit) {
    NavigationBar(containerColor = Color.White, tonalElevation = 0.dp) {
        items.forEach { item ->
            NavigationBarItem(
                selected = selected == item.id, onClick = { onSelect(item.id) },
                icon = { Icon(painterResource(item.icon), null, Modifier.size(24.dp)) },
                label = { Text(item.label, maxLines = 2, style = MaterialTheme.typography.labelMedium) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Blue, selectedTextColor = Blue,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = Color.Transparent,
                ),
            )
        }
    }
}
