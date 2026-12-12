package pk.qist.retailer.ui.retailer

import org.junit.Assert.*
import org.junit.Test

class SaleDraftTest {
    @Test fun remainderIsCollectedExactlyOnce() {
        for (months in listOf(1, 3, 6, 9, 12, 17)) {
            val plan = checkNotNull(schedule("100000", "10001", months))
            assertEquals(plan.total, plan.advance + plan.monthly * (months - 1) + plan.last)
        }
        assertEquals(15000, schedule("90000", "", 6)?.monthly)
    }

    @Test fun invalidTermsDoNotProduceInstallments() {
        assertNull(schedule("100", "101", 6))
        assertNull(schedule("100", "100", 6))
        assertNull(schedule("100", "99", 6))
        assertNull(schedule("", "", 6))
        assertNull(schedule("100", "-1", 6))
        assertNull(schedule("100", "10", 0))
    }

    @Test fun dueDatesAnchorToFirstMonthAcrossLeapYear() {
        val january = 1706659200000L
        assertEquals("31 Jan 2024", dueDate(january))
        assertEquals("29 Feb 2024", dueDate(january, 1))
        assertEquals("31 Mar 2024", dueDate(january, 2))
    }

    @Test fun scanAndBackPreservePhoneDraft() {
        val draft = SaleDraft(records.first())
        assertEquals(SaleStage.Phone, draft.stage)
        draft.model = "Sample"
        draft.variant = "128 GB"
        draft.imei = "123456789012345"
        draft.scanning = true
        draft.back { fail() }
        assertFalse(draft.scanning)
        assertTrue(draft.phoneValid)
        draft.secondImei = draft.imei
        assertFalse(draft.phoneValid)
        draft.secondImei = "123456789012346"
        assertTrue(draft.phoneValid)
    }

    @Test fun newCustomerCanBeSelectedWithoutChangingProfile() {
        val book = CustomerBook()
        book.open(records.first())
        val added = book.add(Customer(Person("Demo", "3001234560", "00000-0000000-1")))
        assertEquals(added, book.rows.first())
        assertEquals(records.first(), book.selected)
        assertTrue(added !in book.rows.outstanding())
    }

    @Test fun backExitsNestedStepsCorrectly() {
        val draft = SaleDraft(null)
        draft.adding = true
        draft.back { fail() }
        assertFalse(draft.adding)
        draft.stage = SaleStage.Failed
        draft.back { fail() }
        assertEquals(SaleStage.Code, draft.stage)
        draft.back { fail() }
        assertEquals(SaleStage.Setup, draft.stage)
        draft.stage = SaleStage.Complete
        var exited = false
        draft.back { exited = true }
        assertTrue(exited)
    }
}
