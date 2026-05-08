package com.example.kashtakala.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF8B5E3C),
    onPrimary = Color.White,
    secondary = Color(0xFFD4A96A),
    onSecondary = Color.Black,
    background = Color(0xFFFDF6EE),
    onBackground = Color(0xFF1C1B1F),
    surface = Color.White,
    onSurface = Color(0xFF1C1B1F),
    error = Color(0xFFB00020),
    onError = Color.White
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFD4A96A),
    onPrimary = Color.Black,
    secondary = Color(0xFF8B5E3C),
    onSecondary = Color.White,
    background = Color(0xFF1A1208),
    onBackground = Color(0xFFFDF6EE),
    surface = Color(0xFF2C1F10),
    onSurface = Color(0xFFFDF6EE),
    error = Color(0xFFCF6679),
    onError = Color.Black
)

@Composable
fun KashtaKalaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography, // Defined in next file
        content = content
    )
}
