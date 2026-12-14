package uz.ustoz.tuzatuvchi.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val UstozColorScheme = lightColorScheme(
    primary = Emerald,
    onPrimary = White,
    primaryContainer = EmeraldLight,
    onPrimaryContainer = EmeraldDeep,
    secondary = Navy,
    onSecondary = White,
    secondaryContainer = BgSlate,
    onSecondaryContainer = SlateText,
    tertiary = Amber,
    background = BgSlate,
    onBackground = Navy,
    surface = White,
    onSurface = Navy,
    surfaceVariant = SurfaceSoft,
    onSurfaceVariant = MutedText,
    outline = LineBorder,
    error = RedAccent,
    onError = White
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(22.dp)
)

@Composable
fun UstozTuzatuvchiTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = UstozColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
