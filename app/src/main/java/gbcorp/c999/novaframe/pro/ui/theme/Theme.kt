package gbcorp.c999.novaframe.pro.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SpiritbeColorScheme = lightColorScheme(
    primary = TealDeep,
    onPrimary = ParchmentLight,
    primaryContainer = TealLight,
    onPrimaryContainer = InkDark,
    secondary = TealMedium,
    onSecondary = ParchmentLight,
    secondaryContainer = TealLight,
    onSecondaryContainer = InkDark,
    background = ParchmentLight,
    onBackground = InkDark,
    surface = ParchmentSurface,
    onSurface = InkDark,
    surfaceVariant = TealLight,
    onSurfaceVariant = SlateMuted,
    outline = BorderSoft,
    error = ErrorRed,
    onError = ParchmentLight,
)

@Composable
fun ServiceAppSPRBTTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpiritbeColorScheme,
        typography = Typography,
        content = content,
    )
}

@Composable
fun ServiceNOFRTheme(content: @Composable () -> Unit) = ServiceAppSPRBTTheme(content = content)
