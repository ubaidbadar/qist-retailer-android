package pk.qist.retailer.ui.retailer

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*

@Composable
internal fun CustomerEditor(book: CustomerBook, mode: Editor,
    cancel: () -> Unit = book::back, save: (Customer) -> Unit = book::save) {
    val adding = mode == Editor.Add
    var step by remember { mutableIntStateOf(if (mode == Editor.Documents) 2 else 1) }
    val current = if (adding) null else book.selected
    fun errors(person: Person) = person.errors(book.duplicate(person, current?.number))
    val form = rememberRetailerForm(current?.customer ?: Customer()) { draft ->
        when (step) {
            1 -> errors(draft.person).valid
            2 -> true
            else -> draft.guarantor.errors(guarantor = true).valid && draft.relationship.isNotEmpty()
        }
    }
    val draft = form.value
    var attempted by remember(step) { mutableStateOf(false) }
    var deleting by remember { mutableStateOf(false) }
    fun back() {
        if (adding && step > 1) step-- else cancel()
    }
    BackHandler(onBack = ::back)
    val label = when (mode) {
        Editor.Add -> if (step == 3) "Save customer" else "Continue"
        Editor.Edit -> "Save changes"
        Editor.Documents -> "Done"
    }
    key(step) {
        FormPage(label, {
            attempted = true
            form.submit(false) {
                if (adding && step < 3) step++ else save(it)
            }
        }, if (step == 3) "Skip guarantor" else null, {
            save(draft.copy(guarantor = Person(), relationship = ""))
        }) {
            when (mode) {
                Editor.Add -> {
                    Header("Add customer", ::back)
                    StepProgress(step, when (step) {
                        1 -> "Personal details"
                        2 -> "Documents"
                        else -> "Guarantor"
                    })
                }
                Editor.Edit -> Header("Edit customer", ::back) {
                    RoundButton(R.drawable.detail_delete, "Delete customer", { deleting = true }, DestructiveBackground, Destructive)
                }
                Editor.Documents -> Header("Documents", ::back)
            }
            when (step) {
                1 -> {
                    PersonFields(draft.person, if (attempted) errors(draft.person) else null) {
                        form.update(draft.copy(person = it))
                    }
                    Field("Father or husband name", draft.family, { form.update(draft.copy(family = it)) }, "Name")
                    Field("Home address", draft.address, { form.update(draft.copy(address = it)) }, "House, street, area")
                    if (!adding) Info(R.drawable.notice_overdue, "Changing the phone number also changes the customer's sign-in number.")
                }
                2 -> DocumentFields(draft.documents, adding) { form.update(draft.copy(documents = it)) }
                else -> {
                    PersonFields(draft.guarantor, if (attempted) draft.guarantor.errors(guarantor = true) else null, true) {
                        form.update(draft.copy(guarantor = it))
                    }
                    SelectField("Relationship to customer", draft.relationship,
                        listOf("Parent", "Spouse", "Brother", "Sister", "Friend", "Other"),
                        if (attempted && draft.relationship.isEmpty()) "Select a relationship." else null) { form.update(draft.copy(relationship = it)) }
                }
            }
        }
    }
    if (deleting) AlertDialog(
        onDismissRequest = { deleting = false },
        title = { Text("Delete customer?") },
        text = { Text("Remove ${draft.person.name} from this preview session?") },
        confirmButton = { TextButton(onClick = book::delete) { Text("Delete", color = Destructive) } },
        dismissButton = { TextButton(onClick = { deleting = false }) { Text("Cancel") } },
    )
}

@Composable
private fun PersonFields(person: Person, errors: PersonErrors?, guarantor: Boolean = false, update: (Person) -> Unit) {
    Field(if (guarantor) "Guarantor name" else "Full name", person.name, { update(person.copy(name = it)) },
        if (guarantor) "Full name" else "As on CNIC", error = errors?.name)
    Field(if (guarantor) "Guarantor phone" else "Phone number", person.mobile, { update(person.copy(mobile = it)) },
        "3XX XXXXXXX", phone = true, error = errors?.phone)
    Field(if (guarantor) "Guarantor CNIC" else "CNIC number", person.cnic, { update(person.copy(cnic = it.asCnic())) },
        "XXXXX-XXXXXXX-X", numeric = true, error = errors?.cnic)
}

@Composable
internal fun SelectField(label: String, value: String, options: List<String>, error: String? = null, choose: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Field(label, value, {}, "Select", readOnly = true,
            error = error,
            trailing = { Icon(painterResource(R.drawable.chevron_down), null) })
        Box(Modifier.matchParentSize().clickable(onClickLabel = label, role = Role.Button) { expanded = true })
        DropdownMenu(expanded, { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(text = { Text(option) }, onClick = {
                    choose(option)
                    expanded = false
                })
            }
        }
    }
}

@Composable
private fun DocumentFields(files: Set<Document>, adding: Boolean, update: (Set<Document>) -> Unit) {
    var pending by remember { mutableStateOf<Document?>(null) }
    Document.entries.forEach { document ->
        val added = document in files
        Panel(Modifier.clickable { pending = document }.drawWithCache {
            val stroke = Stroke(2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 3.dp.toPx())))
            val radius = CornerRadius(QistShapes.Card.topStart.toPx(size, this))
            onDrawWithContent {
                drawContent()
                drawRoundRect(InputBorder, cornerRadius = radius, style = stroke)
            }
        }, PaddingValues(12.dp)) {
            Column(Modifier.fillMaxWidth().heightIn(min = 96.dp), horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically)) {
                if (added) ScreenBadge(R.drawable.detail_check, PaidGreen, PaidBackground, 40, 20)
                else ScreenBadge(R.drawable.camera, Blue, BlueBackground, 40, 20)
                Text(document.label + if (adding && document == Document.Agreement) " (optional)" else "",
                    style = MaterialTheme.typography.titleMedium)
                if (added) Text("Added · Retake", color = Blue, style = MaterialTheme.typography.labelLarge)
                else Caption("Take photo or choose")
            }
        }
    }
    pending?.let { document ->
        AlertDialog(
            onDismissRequest = { pending = null },
            title = { Text(document.label) },
            text = { Text("This preview uses a sample document. No photo is captured or uploaded.") },
            confirmButton = {
                TextButton(onClick = {
                    update(files + document)
                    pending = null
                }) { Text(if (document in files) "Retake sample" else "Add sample") }
            },
            dismissButton = { TextButton(onClick = { pending = null }) { Text("Cancel") } },
        )
    }
}
