package pk.qist.retailer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import pk.qist.retailer.ui.theme.Canvas
import pk.qist.retailer.ui.theme.Divider

/** Static, geometry-preserving skeleton; no perpetual shimmer or animation. */
@Composable
internal fun QistSkeleton(modifier: Modifier, shape: Shape = CircleShape, onNavy: Boolean = false) {
    val brush = remember { Brush.horizontalGradient(listOf(Divider, Canvas, Divider)) }
    val fill = if (onNavy) Modifier.background(Color.White.copy(alpha = 0.14f), shape) else Modifier.background(brush, shape)
    Box(modifier.then(fill))
}
