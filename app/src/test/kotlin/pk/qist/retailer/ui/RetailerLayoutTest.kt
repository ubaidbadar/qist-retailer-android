package pk.qist.retailer.ui

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import pk.qist.retailer.ui.layout.retailerLayout
import pk.qist.retailer.ui.retailer.stackHeaderAction

class RetailerLayoutTest {
    @Test fun smallWindowsReduceBothInsetsAndStackDetails() {
        for (width in listOf(280, 320, 359)) {
            val layout = retailerLayout(width.dp, 1f, false)
            assertEquals(16.dp, layout.screenPadding)
            assertEquals(16.dp, layout.authPadding)
            assertTrue(layout.stackDetails)
        }
    }

    @Test fun regularWindowsKeepDefaultSpacing() {
        for (width in listOf(360, 390, 412, 600, 840, 1280)) {
            val layout = retailerLayout(width.dp, 1f, false)
            assertEquals(20.dp, layout.screenPadding)
            assertEquals(24.dp, layout.authPadding)
            assertFalse(layout.stackDetails)
        }
    }

    @Test fun tabletsLimitFormAndPageWidthsSeparately() {
        assertEquals(600.dp, retailerLayout(1280.dp, 1f, true).maxContentWidth)
        assertEquals(840.dp, retailerLayout(1280.dp, 1f, false).maxContentWidth)
    }

    @Test fun systemFontScaleCanStackWithoutChangingPadding() {
        assertFalse(retailerLayout(390.dp, 1.29f, false).stackDetails)
        for (scale in listOf(1.3f, 1.5f, 2f)) {
            assertTrue(retailerLayout(390.dp, scale, false).stackDetails)
            assertTrue(retailerLayout(900.dp, scale, true).stackDetails)
        }
    }

    @Test fun headerStacksAtOverflowOrWhenCompact() {
        assertFalse(stackHeaderAction(false, 350, 238, 12, 100))
        assertTrue(stackHeaderAction(false, 349, 238, 12, 100))
        assertTrue(stackHeaderAction(true, 500, 238, 12, 100))
    }
}
