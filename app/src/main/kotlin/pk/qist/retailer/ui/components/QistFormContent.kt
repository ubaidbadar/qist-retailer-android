package pk.qist.retailer.ui.components

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.util.Calendar
import pk.qist.retailer.core.*
import pk.qist.retailer.ui.theme.QistSpacing

/** The form and every control observe the same canonical form and mutation state. */
internal class QistFormScope<M, R>(
    private val form: QistForm<M, R>,
    private val snapshot: FormState<M>,
    val busy: Boolean,
) {
    val values get() = snapshot.values

    @Composable
    fun TextInput(field: QistField<M, String>, label: String, placeholder: String = "") {
        QistTextField(label, field.read(values), { form.change(field, it) },
            placeholder = placeholder, error = snapshot.errors[field.key], enabled = !busy)
    }

    @Composable
    fun PhoneInput(field: QistField<M, String>) {
        PhoneField(field.read(values), error = snapshot.errors[field.key] != null, enabled = !busy) {
            form.change(field, normalizePhone(it))
        }
        FieldError(snapshot.errors[field.key])
    }

    @Composable
    fun PasswordInput(field: QistField<M, String>, creating: Boolean = false) {
        PasswordField(field.read(values), creating = creating, enabled = !busy) { form.change(field, it) }
        FieldError(snapshot.errors[field.key])
    }

    @Composable
    fun CodeInput(field: QistField<M, String>) {
        CodeField(field.read(values), error = snapshot.errors[field.key] != null, enabled = !busy) { form.change(field, it) }
        FieldError(snapshot.errors[field.key])
    }

    @Composable
    fun <V> Select(field: QistField<M, V>, label: String, options: List<V>, display: (V) -> String) {
        QistSelect(label, field.read(values), options, display, { form.change(field, it) }, enabled = !busy)
        FieldError(snapshot.errors[field.key])
    }

    @Composable
    fun CheckboxInput(field: QistField<M, Boolean>, label: String) {
        QistCheckbox(label, field.read(values), { form.change(field, it) }, enabled = !busy)
        FieldError(snapshot.errors[field.key])
    }

    @Composable
    fun DateInput(field: QistField<M, QistDate?>, label: String) {
        QistDateField(label, field.read(values), { form.change(field, it) }, enabled = !busy)
        FieldError(snapshot.errors[field.key])
    }

    @Composable
    fun Submit(label: String, onSuccess: (R) -> Unit = {}) {
        Pill(label, { form.submit(onSuccess) }, busy = busy)
    }

    @Composable
    fun Reset(label: String = "Reset") {
        SecondaryAction(label, { form.reset() }, enabled = !busy)
    }
}

@Composable
internal fun <M, R> QistFormContent(form: QistForm<M, R>, content: @Composable QistFormScope<M, R>.() -> Unit) {
    val snapshot by form.state.collectAsStateWithLifecycle()
    val submission by form.submission.collectAsStateWithLifecycle()
    Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
        QistFormScope(form, snapshot, submission == MutationState.Running).content()
        FieldError(snapshot.formError)
    }
}

@Composable
private fun FieldError(error: String?) {
    if (error != null) Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(top = 4.dp).semantics { liveRegion = LiveRegionMode.Polite })
}

@Composable
internal fun <V> QistSelect(label: String, value: V, options: List<V>, display: (V) -> String,
    onChange: (V) -> Unit, enabled: Boolean = true) {
    var expanded by remember { mutableStateOf(false) }
    LaunchedEffect(enabled) { if (!enabled) expanded = false }
    Column {
        Text(label, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Box {
            OutlinedButton(onClick = { expanded = true }, enabled = enabled,
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp), shape = pk.qist.retailer.ui.theme.QistShapes.Input) {
                Text(display(value), Modifier.weight(1f))
                ExpansionChevron(expanded)
            }
            DropdownMenu(expanded = expanded && enabled, onDismissRequest = { expanded = false }) {
                options.forEach { option ->
                    DropdownMenuItem(text = { Text(display(option)) }, onClick = { expanded = false; onChange(option) })
                }
            }
        }
    }
}

@Composable
internal fun QistCheckbox(label: String, checked: Boolean, onChange: (Boolean) -> Unit, enabled: Boolean = true) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked, onChange, enabled = enabled)
        Text(label, Modifier.weight(1f))
    }
}

/** Calendar date, without time zone conversion or API-26-only java.time requirements. */
internal data class QistDate(val year: Int, val month: Int, val day: Int) {
    override fun toString(): String = "%04d-%02d-%02d".format(java.util.Locale.ROOT, year, month, day)
}

@Composable
internal fun QistDateField(label: String, value: QistDate?, onChange: (QistDate) -> Unit, enabled: Boolean = true) {
    val context = LocalContext.current
    var open by remember { mutableStateOf(false) }
    LaunchedEffect(enabled) { if (!enabled) open = false }
    val latestChange by rememberUpdatedState(onChange)
    Column {
        Text(label, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { open = true }, enabled = enabled, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            shape = pk.qist.retailer.ui.theme.QistShapes.Input) {
            Text(value?.toString() ?: "Choose date")
        }
    }
    if (open && enabled) {
        DisposableEffect(context) {
            val now = Calendar.getInstance()
            val initial = value ?: QistDate(now.get(Calendar.YEAR), now.get(Calendar.MONTH) + 1, now.get(Calendar.DAY_OF_MONTH))
            val dialog = DatePickerDialog(context, { _, y, m, d -> latestChange(QistDate(y, m + 1, d)); open = false },
                initial.year, initial.month - 1, initial.day)
            dialog.setOnDismissListener { open = false }
            dialog.show()
            onDispose { dialog.setOnDismissListener(null); dialog.dismiss() }
        }
    }
}
