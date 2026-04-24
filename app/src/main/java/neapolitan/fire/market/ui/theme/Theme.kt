package neapolitan.fire.market.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Terracotta,
    onPrimary = SurfaceWhite,
    secondary = WarmGold,
    onSecondary = RichBrown,
    background = BackgroundCream,
    onBackground = RichBrown,
    surface = SurfaceWhite,
    onSurface = RichBrown,
    onSurfaceVariant = MutedWarm,
    outline = BorderWarm,
)

@Composable
fun ProductAppNPLFRTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
