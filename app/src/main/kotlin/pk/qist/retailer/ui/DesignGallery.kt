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
                    GalleryTab.Fields -> FieldExamples()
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
                    }
                }
            }
        }
    }
}

@Composable
private fun FieldExamples() {
    var name by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    Panel {
        Text("Form controls", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        QistTextField("Name", name, { name = it }, placeholder = "Enter name")
        Spacer(Modifier.height(16.dp))
        PhoneField(phone, error = false) { phone = normalizePhone(it) }
        Spacer(Modifier.height(16.dp))
        PasswordField(password) { password = it }
        Spacer(Modifier.height(16.dp))
        Text("Verification code", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        CodeField(code, onChange = { code = it })
    }
}

@Preview(showBackground = true)
@Composable
private fun DesignGalleryPreview() {
    QistTheme { DesignGallery() }
}
