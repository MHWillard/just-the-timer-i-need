package com.mhwillard.justatimerandroid.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun TimerDigit(
    digits: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = digits,
        modifier = modifier,
        fontFamily = FontFamily.SansSerif,
        fontSize = 52.sp,
        fontWeight = FontWeight.Normal,
        color = androidx.compose.material3.MaterialTheme.colorScheme.onBackground,
    )
}
