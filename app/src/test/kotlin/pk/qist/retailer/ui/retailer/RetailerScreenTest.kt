package pk.qist.retailer.ui.retailer

import org.junit.Assert.*
import org.junit.Test

class RetailerScreenTest {
    @Test fun everyReferenceStateHasContentAndResolvableActions() {
        assertEquals(86, screens.size)
        assertEquals(Route.entries.toSet(), screens.keys)
        screens.values.forEach { screen ->
            assertTrue(screen.description, screen.body.isNotEmpty())
            val leaves = (screen.body + screen.tools + screen.footer).leaves()
            for (choice in leaves.filterIsInstance<Choices>()) {
                assertEquals(choice.labels.size, choice.targets.size)
                assertTrue(choice.selected in choice.labels.indices)
            }
            if (screen.presentation == Presentation.Alert) {
                assertEquals(screen.description, 2, leaves.filterIsInstance<Action>().size)
            }
        }
    }

    @Test fun sampleCurrencyHandlesEmptyAndGroupedInput() {
        assertEquals("Rs 0", currency(""))
        assertEquals("Rs 17,500", currency("17,500"))
    }
}
