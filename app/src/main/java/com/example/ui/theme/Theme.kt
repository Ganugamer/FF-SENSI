package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val FFSensiDarkColorScheme = darkColorScheme(
    primary = NeonOrange,
    onPrimary = ObsidianBg,
    primaryContainer = NeonOrangeDim,
    onPrimaryContainer = NeonOrangeBright,
    secondary = ElectricYellow,
    onSecondary = ObsidianBg,
    secondaryContainer = ElectricYellowDim,
    onSecondaryContainer = ElectricYellow,
    tertiary = SuccessGreen,
    onTertiary = ObsidianBg,
    tertiaryContainer = SuccessGreenDim,
    onTertiaryContainer = SuccessGreen,
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = SurfaceDark,
    surfaceContainer = SurfaceElevated,
    surfaceContainerHigh = SurfaceHighlight,
    surfaceContainerHighest = BorderSubtle,
    outline = BorderSubtle,
    outlineVariant = BorderMuted,
    error = ErrorRed,
    onError = ObsidianBg,
)

private val FFSensiShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun FFSensiTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = false
            insetsController.isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = FFSensiDarkColorScheme,
        typography = FFSensiTypography,
        shapes = FFSensiShapes,
        content = content,
    )
}
