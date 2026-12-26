package `in`.ac.siddhartha.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import `in`.ac.siddhartha.app.navigation.SiddharthaAppRoot
import `in`.ac.siddhartha.app.ui.theme.SiddharthaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SiddharthaTheme {
                SiddharthaAppRoot()
            }
        }
    }
}
