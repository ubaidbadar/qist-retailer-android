package pk.qist.retailer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import pk.qist.retailer.ui.retailer.RetailerApp
import pk.qist.retailer.ui.theme.QistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { QistTheme { RetailerApp() } }
    }
}
