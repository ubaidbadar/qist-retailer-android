package pk.qist.retailer

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.SystemClock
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
                // Accessibility can briefly have no active root after a new window opens.
                var activePackage = uiAutomation.rootInActiveWindow?.packageName?.toString()
                val deadline = SystemClock.uptimeMillis() + 5000
                while (activePackage == null && SystemClock.uptimeMillis() < deadline) {
                    SystemClock.sleep(200)
                    activePackage = uiAutomation.rootInActiveWindow?.packageName?.toString()
                }
                check(activePackage == targetContext.packageName || (activePackage == null && activity.hasWindowFocus())) {
                    "Expected Qist for ${screen.name}, found $activePackage"
                }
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
}
