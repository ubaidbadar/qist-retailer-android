package pk.qist.retailer.ui.retailer

import androidx.compose.runtime.*

internal enum class Document(val label: String) {
    Front("CNIC front"), Back("CNIC back"), Photo("Customer photo"), Agreement("Signed agreement")
}

internal data class Person(val name: String = "", val mobile: String = "", val cnic: String = "")
internal data class Customer(
    val person: Person = Person(),
    val family: String = "",
    val address: String = "",
    val documents: Set<Document> = emptySet(),
    val guarantor: Person = Person(),
    val relationship: String = "",
)

internal fun String.digits() = filter { it in '0'..'9' }
internal fun String.asCnic() = digits().take(13).let {
    listOf(it.take(5), it.drop(5).take(7), it.drop(12)).filter(String::isNotEmpty).joinToString("-")
}

internal data class PersonErrors(val name: String?, val phone: String?, val cnic: String?) {
    val valid get() = name == null && phone == null && cnic == null
}

internal fun Person.errors(duplicate: Boolean = false, guarantor: Boolean = false) = PersonErrors(
    if (name.isBlank()) "Enter the " + (if (guarantor) "guarantor's" else "customer's") + " name." else null,
    if (mobile.digits().length != 10) "Enter a 10-digit mobile number." else null,
    when {
        cnic.digits().length != 13 -> "Enter a 13-digit CNIC."
        duplicate -> "This CNIC is already registered."
        else -> null
    },
)

private fun String.searchKey() = filter(Char::isLetterOrDigit).lowercase()
internal fun List<Record>.matching(query: String, phone: Boolean = false): List<Record> {
    val term = query.searchKey()
    if (term.isEmpty()) return if (query.isBlank()) this else emptyList()
    return filter {
        term in it.name.searchKey() || if (phone) {
            term in it.model.searchKey() || term in it.imei
        } else {
            term in it.phone.searchKey() || term in it.cnic.digits() || term in "0${it.customer.person.mobile}"
        }
    }
}

internal enum class Editor { Add, Edit, Documents }

/** All sample data lives only for the current preview session. */
internal class CustomerBook {
    var rows by mutableStateOf(records)
        private set
    private var nextId = records.size + 1
    private var selectedId by mutableStateOf<Int?>(null)
    val selected get() = rows.firstOrNull { it.number == selectedId }
    var editor by mutableStateOf<Editor?>(null)
    var search by mutableStateOf<String?>(null)
    val active get() = editor != null || selectedId != null || search != null

    fun open(row: Record) { selectedId = row.number }
    fun duplicate(person: Person, exclude: Int? = selectedId) = rows.any {
        it.number != exclude && it.cnic.digits() == person.cnic.digits()
    }

    fun add(customer: Customer): Record {
        val added = Record(customer, "", Status.Active, 0, nextId++)
        rows = listOf(added) + rows
        return added
    }

    fun save(customer: Customer) {
        val row = selected
        if (row == null) {
            open(add(customer))
            search = null
        } else {
            rows = rows.map { if (it.number == row.number) row.copy(customer = customer) else it }
        }
        editor = null
    }

    fun delete() {
        rows = rows.filterNot { it.number == selectedId }
        editor = null
        selectedId = null
    }

    fun back() {
        when {
            editor != null -> editor = null
            selectedId != null -> selectedId = null
            else -> search = null
        }
    }
}
