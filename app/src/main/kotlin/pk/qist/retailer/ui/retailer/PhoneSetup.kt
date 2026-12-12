package pk.qist.retailer.ui.retailer

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import pk.qist.retailer.R
import pk.qist.retailer.ui.components.*
import pk.qist.retailer.ui.theme.*
import pk.qist.retailer.ui.theme.Divider
import kotlin.random.Random

@Composable
internal fun ScanPreview(close: () -> Unit, manual: () -> Unit) {
    Box(Modifier.fillMaxSize().background(Navy)) {
        FormLayout(footer = { Action("Type IMEI instead", manual, cyan = true) }) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                RoundButton(R.drawable.close, "Close", close, DeepSurface)
                Text("Scan IMEI", color = Color.White, style = MaterialTheme.typography.headlineSmall)
            }
            Spacer(Modifier.weight(1f))
            Box(Modifier.fillMaxWidth().height(180.dp).border(3.dp, Cyan, QistShapes.Card).padding(20.dp),
                contentAlignment = Alignment.Center) { HorizontalDivider(thickness = 2.dp, color = Cyan) }
            Text("Point the camera at the IMEI barcode on the box.", color = Muted, textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth())
        }
    }
}

private val instructions = listOf(
    "Start with a new or factory-reset Android phone.",
    "On the first welcome screen, tap the same spot 6 times to open the QR scanner.",
    "Connect to Wi-Fi when asked.",
    "Scan the Qist setup code shown on the next screen.",
)
private val checks = listOf("Code scanned", "Qist Lock downloaded", "Applying protection", "Confirming with Qist")

@Composable
internal fun SetupPreview(d: SaleDraft, back: () -> Unit, exit: () -> Unit, preview: (String) -> Unit) {
    key(d.stage) {
        when (d.stage) {
            SaleStage.Setup -> FormPage("Show setup code", { d.stage = SaleStage.Code }, "Set up later", exit) {
                Header("Set up phone", back)
                Text("Do this on the new phone before handing it over.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Panel {
                    Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
                        instructions.forEachIndexed { i, text ->
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                                Box(Modifier.size(28.dp).background(BlueBackground, CircleShape), contentAlignment = Alignment.Center) {
                                    Text((i + 1).toString(), color = Blue, style = MaterialTheme.typography.labelLarge)
                                }
                                Text(text, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
                Info(R.drawable.detail_shield, "The customer must see the phone management notice during setup.")
            }
            SaleStage.Code -> FormPage("I have scanned it", { d.stage = SaleStage.Progress },
                "Create a new code", { d.generation++ }) {
                Header("Scan on new phone", back)
                Panel {
                    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                        SampleCode(d.generation)
                        Text(d.model, style = MaterialTheme.typography.titleMedium)
                        Caption("IMEI ${d.imei}")
                    }
                }
                Info(R.drawable.detail_clock, "Demo code · 10-minute example. This preview cannot enroll a phone.")
            }
            SaleStage.Progress -> Progress(back, exit) { d.stage = it }
            SaleStage.Failed -> FormLayout(footer = {
                Action("Try again", { d.stage = SaleStage.Code })
                Action("Contact support", { preview("Contact support") }, secondary = true, icon = R.drawable.payment_chat)
            }) {
                Header("Set up phone", back)
                ResultMessage("Setup did not finish", "The phone lost its connection or was not factory reset. Do not hand it over yet.",
                    R.drawable.notice_overdue, Destructive, DestructiveBackground) { Caption("Error code DEMO-01") }
            }
            SaleStage.Complete -> FormLayout(footer = {
                Action("Share app link on WhatsApp", { preview("Share app link on WhatsApp") }, icon = R.drawable.payment_chat)
                Action("Done", exit, secondary = true)
            }) {
                ResultMessage("Phone is protected", "Preview only. The sale and phone protection are simulated.",
                    R.drawable.detail_check, PaidGreen, PaidBackground) {
                    DetailPanel(listOf("Customer" to checkNotNull(d.selected).name, "First due" to dueDate(d.due)))
                }
            }
            else -> Unit
        }
    }
}

@Composable
internal fun ColumnScope.ResultMessage(title: String, body: String, icon: Int, tint: Color, fill: Color, details: @Composable () -> Unit) {
    Spacer(Modifier.weight(1f))
    Column(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(QistSpacing.Section)) {
        ScreenBadge(icon, tint, fill, 96, 44)
        Text(title, textAlign = TextAlign.Center, style = MaterialTheme.typography.headlineMedium)
        Text(body, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
        details()
    }
}

@Composable
private fun Progress(back: () -> Unit, exit: () -> Unit, move: (SaleStage) -> Unit) {
    var current by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        for (i in checks.indices) {
            current = i
            delay(1800)
        }
        move(SaleStage.Complete)
    }
    FormLayout(footer = { Action("Run in background", exit, secondary = true) }) {
        Header("Setting up", back)
        ResultMessage("Setting up the phone", "Keep it connected to the internet. This can take a few minutes.",
            R.drawable.phone_outline, Blue, BlueBackground) {
            Panel {
                Column(verticalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                    checks.forEachIndexed { i, text ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(QistSpacing.Item)) {
                            when {
                                i < current -> ScreenBadge(R.drawable.detail_check, PaidGreen, PaidBackground, 32, 18)
                                i == current -> ScreenBadge(R.drawable.detail_clock, DueAmber, DueBackground, 32, 18)
                                else -> ScreenBadge(R.drawable.detail_clock, Navy, Divider, 32, 18)
                            }
                            Text(text, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
            TextButton(onClick = { move(SaleStage.Failed) }) { Text("Preview setup failure") }
        }
    }
}

// Decorative matrix only. No device information, account data or provisioning payload.
@Composable
private fun SampleCode(generation: Int) {
    val cells = remember(generation) {
        val random = Random(generation)
        List(25 * 25) { index ->
            val x = index % 25
            val y = index / 25
            val a = minOf(x, 24 - x)
            val b = minOf(y, 24 - y)
            if (a < 8 && b < 8 && (x < 8 || y < 8)) {
                a < 7 && b < 7 && (a == 0 || a == 6 || b == 0 || b == 6 || (a in 2..4 && b in 2..4))
            } else random.nextBoolean()
        }
    }
    androidx.compose.foundation.Canvas(Modifier.size(200.dp)) {
        val unit = size.minDimension / 25
        cells.forEachIndexed { i, filled ->
            if (filled) drawRect(Navy, Offset(i % 25 * unit, i / 25 * unit), Size(unit, unit))
        }
    }
}
