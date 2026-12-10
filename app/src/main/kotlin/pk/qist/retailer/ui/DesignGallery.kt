package pk.qist.retailer.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import pk.qist.retailer.core.*
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.layout.QistViewport
import pk.qist.retailer.ui.theme.*

private enum class GalleryTab { Components, Fields, Feedback }

@Composable
internal fun DesignGallery() {
    var tab by rememberSaveable { mutableStateOf(GalleryTab.Components) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    QistViewport(authentication = false) {
        Scaffold(
            containerColor = Canvas,
            snackbarHost = { QistSnackbarHost(snackbar) },
            bottomBar = {
                QistNavigationBar(
                    listOf(
                        QistNavigationItem(GalleryTab.Components, "Components", R.drawable.tab_home),
                        QistNavigationItem(GalleryTab.Fields, "Fields", R.drawable.detail_document),
                        QistNavigationItem(GalleryTab.Feedback, "Feedback", R.drawable.detail_bell),
                    ), tab, { tab = it },
                )
            },
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
                    .padding(QistSpacing.Screen),
                verticalArrangement = Arrangement.spacedBy(QistSpacing.Section),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Image(painterResource(R.drawable.ic_launcher_foreground), null, Modifier.size(56.dp))
                    Column {
                        Text("Qist Retailer", style = MaterialTheme.typography.headlineMedium)
                        Caption("Design system · component gallery")
                    }
                }
                when (tab) {
                    GalleryTab.Components -> {
                        Panel {
                            Text("Buttons & rows", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(12.dp))
                            Pill("Primary action", { scope.launch { snackbar.qistMessage("Primary action selected") } })
                            Spacer(Modifier.height(12.dp))
                            SecondaryAction("Secondary action", { scope.launch { snackbar.qistMessage("Secondary action selected") } }, icon = R.drawable.detail_check)
                            Spacer(Modifier.height(12.dp))
                            Pill("Loading", {}, busy = true)
                            DetailRow("Detail row", "Supporting description", "Value", R.drawable.detail_document)
                        }
                        Panel {
                            Text("Colors", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(Navy, Blue, Cyan, PaidGreen, DueAmber, Destructive).forEach { color ->
                                    Box(Modifier.weight(1f).height(48.dp).background(color, QistShapes.Input))
                                }
                            }
                        }
                        QistOverlay(trigger = { open -> Pill("Open dialog", open) }) { close ->
                            QistDialog("Confirmation", "This is an example of the shared confirmation dialog.",
                                "Confirm", { close(); scope.launch { snackbar.qistMessage("Confirmed") } }, close,
                                icon = R.drawable.detail_check, dismissLabel = "Cancel")
                        }
                        QistOverlay(trigger = { open -> SecondaryAction("Open bottom sheet", open) }) { close ->
                            QistBottomSheet(onDismiss = close) {
                                Column(Modifier.fillMaxWidth().padding(QistSpacing.AuthScreen), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                    Text("Bottom sheet", style = MaterialTheme.typography.headlineMedium)
                                    Caption("Reusable content, dismissal and presentation.")
                                    Pill("Done", close)
                                }
                            }
                        }
                    }
                    GalleryTab.Fields -> FieldExamples { scope.launch { snackbar.qistMessage("Example form submitted") } }
                    GalleryTab.Feedback -> {
                        Panel {
                            Text("Loading skeleton", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(16.dp))
                            QistSkeleton(Modifier.fillMaxWidth(0.7f).height(20.dp))
                            Spacer(Modifier.height(12.dp))
                            QistSkeleton(Modifier.fillMaxWidth().height(48.dp), QistShapes.Input)
                        }
                        QistMessage("Example of contextual feedback.")
                        Panel {
                            QistEmptyState(R.drawable.detail_document, "Nothing here yet", "An empty state with an optional action.") {
                                Spacer(Modifier.height(16.dp))
                                Pill("Try again", { scope.launch { snackbar.qistMessage("Retry selected") } })
                            }
                        }
                        SecondaryAction("Show error snackbar", { scope.launch { snackbar.qistMessage("Example error", error = true) } })
                        QueryExamples()
                    }
                }
            }
        }
    }
}

private data class ExampleValues(
    val name: String = "",
    val phone: String = "",
    val password: String = "",
    val code: String = "",
    val category: String = "General",
    val date: QistDate? = null,
    val consent: Boolean = false,
)

private val nameField = QistField("name", ExampleValues::name) { m, v -> m.copy(name = v) }
private val phoneField = QistField("phone", ExampleValues::phone) { m, v -> m.copy(phone = v) }
private val passwordField = QistField("password", ExampleValues::password) { m, v -> m.copy(password = v) }
private val codeField = QistField("code", ExampleValues::code) { m, v -> m.copy(code = v) }
private val categoryField = QistField("category", ExampleValues::category) { m, v -> m.copy(category = v) }
private val dateField = QistField("date", ExampleValues::date) { m, v -> m.copy(date = v) }
private val consentField = QistField("consent", ExampleValues::consent) { m, v -> m.copy(consent = v) }

@Composable
private fun FieldExamples(onSubmitted: () -> Unit) {
    val scope = rememberCoroutineScope()
    // Example only: no credentials are persisted, transmitted or logged.
    val form = remember(scope) {
        QistForm(ExampleValues(), scope,
            fieldKeys = setOf("name", "phone", "password", "code", "category", "date", "consent"),
            validate = { values ->
                buildMap {
                    if (values.name.isBlank()) put("name", "Enter a name.")
                    if (!values.phone.matches(Regex("3[0-9]{9}"))) put("phone", "Enter a valid phone number.")
                    if (values.password.length < 8) put("password", "Use at least eight characters.")
                    if (!values.code.matches(Regex("[0-9]{6}"))) put("code", "Enter six digits.")
                    if (values.date == null) put("date", "Choose a date.")
                    if (!values.consent) put("consent", "Confirm to continue.")
                }
            },
            submit = { values: ExampleValues ->
                delay(600)
                if (values.name.equals("taken", ignoreCase = true)) throw QistRequestException(
                    QistError("Check the highlighted field.", mapOf("name" to "This example name is unavailable."))
                )
                Unit
            },
        )
    }
    Panel {
        Text("Form controls", style = MaterialTheme.typography.titleLarge)
        Caption("Local demonstration. Use sample values only. Enter ‘taken’ to simulate a server field error.")
        Spacer(Modifier.height(16.dp))
        QistFormContent(form) {
            TextInput(nameField, "Name", "Enter name")
            PhoneInput(phoneField)
            PasswordInput(passwordField)
            Text("Verification code", style = MaterialTheme.typography.titleMedium)
            CodeInput(codeField)
            Select(categoryField, "Category", listOf("General", "Other")) { it }
            DateInput(dateField, "Date")
            CheckboxInput(consentField, "I confirm the example values.")
            Submit("Submit example") { onSubmitted() }
            Reset()
        }
    }
}

private enum class DemoQuery { Content, Empty, Error }

@Composable
private fun QueryExamples() {
    val scope = rememberCoroutineScope()
    val store = remember(scope) {
        QistQueryStore<DemoQuery, List<String>>(scope, fetch = { mode ->
            delay(500)
            when (mode) {
                DemoQuery.Content -> listOf("Example item")
                DemoQuery.Empty -> emptyList()
                DemoQuery.Error -> throw QistRequestException(QistError("Example read failed."))
            }
        })
    }
    DisposableEffect(store) { onDispose { store.clear() } }
    var mode by remember { mutableStateOf(DemoQuery.Content) }
    val query = remember(store, mode) { store.query(mode) }
    val mutation = remember(scope, store) {
        QistMutation<Unit, List<String>>(scope) {
            delay(500)
            listOf("Updated example item")
        }
    }
    Panel {
        Text("Query and mutation states", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        QistSelect("Example result", mode, DemoQuery.entries, { it.name }, { mode = it })
        Spacer(Modifier.height(12.dp))
        QistQueryContent(query, isEmpty = { it.isEmpty() }) { rows ->
            rows.forEach { Text(it) }
        }
        Spacer(Modifier.height(12.dp))
        SecondaryAction("Refresh", query::refresh)
        Spacer(Modifier.height(12.dp))
        QistMutationButton("Update cached content", mutation, { Unit }) { result ->
            store.update(DemoQuery.Content, result)
            mode = DemoQuery.Content
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DesignGalleryPreview() {
    QistTheme { DesignGallery() }
}
