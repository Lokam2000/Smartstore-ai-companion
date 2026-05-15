package com.smartstore.aicompanion.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = RetailBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE6F1FF),
    onPrimaryContainer = Ink,
    secondary = ValueRed,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE8E9),
    onSecondaryContainer = Ink,
    tertiary = SmartGreen,
    tertiaryContainer = FreshMint,
    background = SurfaceMist,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    outline = OutlineSoft
)

@Composable
fun SmartStoreTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = SmartStoreTypography,
        content = content
    )
}
