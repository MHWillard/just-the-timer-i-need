package com.mhwillard.justatimerandroid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CoolWhite = Color(0xFFF7F9FC)
private val Ink = Color(0xFF111111)

private val TimerColors = lightColorScheme(
    primary = Ink,
    onPrimary = CoolWhite,
    background = CoolWhite,
    onBackground = Ink,
    surface = CoolWhite,
    onSurface = Ink,
)

@Composable
fun TimerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TimerColors,
        typography = Typography(),
        content = content,
    )
}
