package neapolitan.fire.market

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import neapolitan.fire.market.ui.composable.approot.AppRoot
import neapolitan.fire.market.ui.theme.ProductAppNPLFRTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductAppNPLFRTheme {
                AppRoot()
            }
        }
    }
}