package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val BelajarInggrisColorScheme = lightColorScheme(
    primary = GoogleBlueDark,
    onPrimary = CardWhite,
    primaryContainer = GoogleBlueSoft,
    onPrimaryContainer = InkBlack,
    secondary = GoogleYellowDark,
    onSecondary = InkBlack,
    secondaryContainer = GoogleYellowSoft,
    onSecondaryContainer = InkBlack,
    tertiary = GoogleGreenDark,
    onTertiary = CardWhite,
    tertiaryContainer = GoogleGreenSoft,
    onTertiaryContainer = InkBlack,
    background = AppCanvas,
    onBackground = InkBlack,
    surface = CardWhite,
    onSurface = InkBlack,
    surfaceVariant = FlatSurface,
    onSurfaceVariant = MutedBlack,
    outline = HairlineBorder,
    outlineVariant = SoftGrayBorder,
    error = ErrorRed,
    onError = CardWhite,
    errorContainer = GoogleRedSoft,
    onErrorContainer = ErrorRed
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(22.dp)
)

@Composable
fun BelajarInggrisTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BelajarInggrisColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
