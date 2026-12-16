package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SahabatLightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = SurfaceWhite,
    primaryContainer = SurfaceBlue,
    onPrimaryContainer = NavyPrimary,
    secondary = GoldAccent,
    onSecondary = NavyPrimary,
    secondaryContainer = ColorTokens.GoldSoft,
    onSecondaryContainer = NavyPrimary,
    tertiary = NavyHover,
    onTertiary = SurfaceWhite,
    background = SurfaceWhite,
    onBackground = Slate900,
    surface = SurfaceWhite,
    onSurface = Slate900,
    surfaceVariant = SurfaceBlue,
    onSurfaceVariant = Slate600,
    outline = Slate200,
    outlineVariant = Slate300,
    error = RedError,
    onError = SurfaceWhite
)

private object ColorTokens {
    val GoldSoft = androidx.compose.ui.graphics.Color(0xFFFFF6D6)
}

val SahabatShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun SahabatHolidayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SahabatLightColorScheme,
        typography = SahabatTypography,
        shapes = SahabatShapes,
        content = content
    )
}
