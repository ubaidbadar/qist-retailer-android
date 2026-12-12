package pk.qist.retailer.ui.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import pk.qist.retailer.ui.theme.Canvas

@Immutable
internal data class RetailerLayout(
    val screenPadding: Dp,
    val authPadding: Dp,
    val stackDetails: Boolean,
    val maxContentWidth: Dp,
)

internal fun retailerLayout(width: Dp, fontScale: Float, authentication: Boolean): RetailerLayout {
    val narrow = width < 360.dp
    return RetailerLayout(
        screenPadding = if (narrow) 16.dp else 20.dp,
        authPadding = if (narrow) 16.dp else 24.dp,
        stackDetails = narrow || fontScale >= 1.3f,
        maxContentWidth = if (authentication) 600.dp else 840.dp,
    )
}

internal val LocalRetailerLayout = staticCompositionLocalOf { retailerLayout(390.dp, 1f, false) }

/** Bound content, rather than overriding density or the customer's accessibility font size. */
@Composable
internal fun RetailerViewport(authentication: Boolean, content: @Composable () -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize().background(Canvas)
        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal)), contentAlignment = Alignment.TopCenter) {
        val layout = retailerLayout(maxWidth, LocalDensity.current.fontScale, authentication)
        CompositionLocalProvider(LocalRetailerLayout provides layout) {
            Box(Modifier.widthIn(max = layout.maxContentWidth).fillMaxSize()) { content() }
        }
    }
}
