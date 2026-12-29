package com.mhwillard.justatimerandroid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SoftLight = Color(0xFFF0F0F0)
private val SoftDark = Color(0xFF0F0F0F)
private val LightInk = Color(0xFF202124)
private val DarkInk = Color(0xFFE3E5E8)
private val MutedButton = Color(0xFF555B63)
private val ButtonContent = Color(0xFFF4F5F7)

private val LightTimerColors = lightColorScheme(
    primary = MutedButton,
    onPrimary = ButtonContent,
    background = SoftLight,
    onBackground = LightInk,
    surface = SoftLight,
    onSurface = LightInk,
)

private val DarkTimerColors = darkColorScheme(
    primary = MutedButton,
    onPrimary = ButtonContent,
    background = SoftDark,
    onBackground = DarkInk,
    surface = SoftDark,
    onSurface = DarkInk,
)

@Composable
fun TimerTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkTimerColors else LightTimerColors,
        typography = Typography(),
        content = content,
    )
}
