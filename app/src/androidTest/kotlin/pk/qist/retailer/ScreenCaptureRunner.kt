package pk.qist.retailer

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.SystemClock
import android.view.accessibility.AccessibilityNodeInfo
import androidx.activity.compose.setContent
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import pk.qist.retailer.ui.retailer.RetailerApp
import pk.qist.retailer.ui.retailer.Route
import pk.qist.retailer.ui.theme.QistTheme
import java.io.File

/** Runs only in the test APK. Exercise every catalog destination through the production Compose host. */
class ScreenCaptureRunner : Instrumentation() {
    override fun onCreate(arguments: Bundle?) {
        super.onCreate(arguments)
        start()
    }

    override fun onStart() {
        val result = Bundle()
        try {
            val activity = startActivitySync(Intent(targetContext, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) as MainActivity
            val route = mutableStateOf(Route.Main)
            runOnMainSync {
                activity.setContent { QistTheme { key(route.value) { RetailerApp(route.value) } } }
            }
            val directory = File(targetContext.filesDir, "screen-captures").apply { mkdirs() }
            for (screen in Route.entries) {
                runOnMainSync { route.value = screen }
                waitForIdleSync()
                // Allow the IME/insets and modal entrance animations to settle before taking the frame.
                SystemClock.sleep(if (screen.ordinal < 4) 2500 else 1000)
                awaitAppWindow(activity, screen)
                val bitmap = checkNotNull(uiAutomation.takeScreenshot()) { screen.name }
                try {
                    File(directory, "${screen.name}.png").outputStream().use {
                        check(bitmap.compress(Bitmap.CompressFormat.PNG, 100, it))
                    }
                } finally {
                    bitmap.recycle()
                }
            }
            result.putString("stream", "Captured ${Route.entries.size} native screens.")
            finish(Activity.RESULT_OK, result)
        } catch (error: Exception) {
            result.putString("stream", error.stackTraceToString())
            finish(Activity.RESULT_CANCELED, result)
        }
    }
    private fun awaitAppWindow(activity: Activity, screen: Route) {
        val deadline = SystemClock.uptimeMillis() + 30_000
        var labels = emptyList<String>()
        do {
            val root = uiAutomation.rootInActiveWindow
            val foreground = root?.packageName?.toString()
            if (foreground == targetContext.packageName || (root == null && activity.hasWindowFocus())) return
            if (root != null) {
                val nodes = mutableListOf(root)
                var i = 0
                while (i < nodes.size) {
                    val node = nodes[i++]
                    for (j in 0 until node.childCount) node.getChild(j)?.let(nodes::add)
                }
                labels = nodes.mapNotNull { it.text?.toString() }
                if (foreground == "android" || foreground == "com.android.systemui") {
                    val button = nodes.firstOrNull { it.viewIdResourceName == "android:id/aerr_close" }
                        ?: nodes.firstOrNull { it.isClickable && it.text?.toString() in setOf("Close app", "Got it", "OK", "Wait") }
                    button?.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                }
            }
            SystemClock.sleep(400)
        } while (SystemClock.uptimeMillis() < deadline)
        error("Could not capture ${screen.name}. Foreground window text: $labels")
    }

}
