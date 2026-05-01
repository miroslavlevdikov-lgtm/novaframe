package gbcorp.c999.novaframe.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import gbcorp.c999.novaframe.pro.ui.composable.approot.AppRoot
import gbcorp.c999.novaframe.pro.ui.theme.BlueAccent
import gbcorp.c999.novaframe.pro.ui.theme.ServiceNOFRTheme

class NOFRMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(BlueAccent.toArgb()))
        setContent {
            ServiceNOFRTheme {
                AppRoot()
            }
        }
    }
}