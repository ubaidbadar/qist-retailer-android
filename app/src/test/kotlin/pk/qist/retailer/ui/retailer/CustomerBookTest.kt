package pk.qist.retailer.ui.retailer

import org.junit.Assert.*
import org.junit.Test

class CustomerBookTest {
    private val person = Person("Sample Customer", "3001234560", "11111-1111111-1")

    @Test fun cnicFormattingHandlesPartialAndPastedInput() {
        assertEquals("11111", "11111-".asCnic())
        assertEquals("11111-1", "111111".asCnic())
        assertEquals(person.cnic, "11111 1111111 1x99".asCnic())
        assertEquals(person.cnic, person.cnic.asCnic())
    }

    @Test fun errorsCoverCustomerAndGuarantor() {
        assertTrue(person.errors().valid)
        assertFalse(person.errors(duplicate = true).valid)
        assertFalse(person.copy(name = " ").errors(guarantor = true).valid)
        assertFalse(person.copy(mobile = "30012").errors().valid)
        assertFalse(person.copy(cnic = "123").errors().valid)
    }

    @Test fun duplicateCheckIgnoresOnlyTheEditedRow() {
        val book = CustomerBook()
        val first = book.rows.first()
        assertTrue(book.duplicate(first.customer.person.copy(cnic = first.cnic.digits())))
        book.open(first)
        assertFalse(book.duplicate(first.customer.person))
        assertTrue(book.duplicate(book.rows.last().customer.person))
    }

    @Test fun searchMatchesNameNationalAndLocalPhoneAndCnic() {
        val row = records.first()
        for (term in listOf("ali RAZA", row.phone, "0" + row.customer.person.mobile, row.cnic.digits())) {
            assertEquals(listOf(row), records.matching(term))
        }
        assertTrue(records.matching("unmatched").isEmpty())
        assertTrue(records.matching("---").isEmpty())
    }

    @Test fun addEditDocumentsAndDeleteStayLocal() {
        val book = CustomerBook()
        book.editor = Editor.Add
        book.save(Customer(person))
        val row = book.selected!!
        assertTrue(row.model.isBlank())
        assertEquals(row, book.rows.first())
        book.editor = Editor.Edit
        book.save(row.customer.copy(address = "New address"))
        book.editor = Editor.Documents
        book.save(book.selected!!.customer.copy(documents = setOf(Document.Photo)))
        assertEquals("New address", book.selected!!.customer.address)
        assertEquals(1, book.selected!!.customer.documents.size)
        assertEquals(records, CustomerBook().rows)
        book.delete()
        assertEquals(records, book.rows)
        assertFalse(book.active)
    }

    @Test fun backRestoresTheSearchAfterEditing() {
        val book = CustomerBook()
        book.search = "Ali"
        book.open(records.first())
        book.editor = Editor.Edit
        book.back()
        assertNull(book.editor)
        assertEquals(records.first(), book.selected)
        book.back()
        assertNull(book.selected)
        assertEquals("Ali", book.search)
        book.back()
        assertFalse(book.active)
    }
}
