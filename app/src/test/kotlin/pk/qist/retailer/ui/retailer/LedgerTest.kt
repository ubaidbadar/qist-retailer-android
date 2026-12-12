package pk.qist.retailer.ui.retailer

import org.junit.Assert.*
import org.junit.Test

class LedgerTest {
    private val ledger = Ledger(1706659200000L)
    private val row = records.first()
    private fun pay(amount: Int, part: Int = 3) =
        ledger.collect(row, part, amount, ledger.today, "Cash", "test", "Staff")

    @Test fun partialPaymentAndCancellationReconcile() {
        val before = ledger.payments(0).collected()
        val receipt = pay(1000)
        assertEquals(before + 1000, ledger.payments(0).collected())
        assertEquals(row.amount - 1000, ledger.plan(row).next?.balance)
        ledger.cancel(receipt.id, "Correction")
        assertEquals(before, ledger.payments(0).collected())
        assertEquals("Correction", ledger.payments(0).first().reason)
        assertEquals(row.amount, ledger.plan(row).next?.balance)
        assertTrue(runCatching { ledger.cancel(receipt.id, "Again") }.isFailure)
    }

    @Test fun finalPaymentAndReopening() {
        val receipt = pay(row.amount)
        pay(row.amount, 4)
        pay(row.amount, 5)
        assertEquals(Status.Completed, ledger.plan(row).status)
        ledger.cancel(receipt.id, "Correction")
        assertEquals(3, ledger.plan(row).next?.number)
        assertEquals(row.amount * 4, ledger.plan(row).paid)
    }

    @Test fun rejectInvalidAmountsAndWrongInstallment() {
        assertTrue(runCatching { pay(0) }.isFailure)
        assertTrue(runCatching { pay(row.amount + 1) }.isFailure)
        assertTrue(runCatching { pay(1, 4) }.isFailure)
    }

    @Test fun changeOnlyOneDateOrAllRemainingDates() {
        val first = ledger.today + DAY
        val original = ledger.plan(row).parts
        assertTrue(ledger.postpone(row, first, "Requested", false))
        assertEquals(original[3], ledger.plan(row).parts[3])
        assertFalse(ledger.postpone(row, first + 40 * DAY, "Requested", false))
        assertTrue(ledger.postpone(row, first + DAY, "Requested", true))
        assertEquals("2 Mar 2024", dueDate(ledger.plan(row).parts[3].due))
        assertEquals(original.take(2), ledger.plan(row).parts.take(2))
    }

    @Test fun collectionWindowsIncludeBothEndpoints() {
        assertEquals(ledger.payments(0), ledger.payments(3, ledger.today, ledger.today))
        assertTrue(ledger.payments(2).size > ledger.payments(1).size)
        assertTrue(ledger.payments(3, ledger.today + DAY, ledger.today + DAY).isEmpty())
    }
}
