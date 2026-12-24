package com.mhwillard.justatimerandroid.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.mhwillard.justatimerandroid.timer.toTimerDigits

@Composable
fun TimerDisplay(
    remainingSeconds: Long,
    modifier: Modifier = Modifier,
) {
    val digits = remainingSeconds.toTimerDigits()

    Row(
        modifier = modifier
            .testTag("timer_readout")
            .semantics { contentDescription = digits.formatted },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TimerDigit(digits.hours)
        TimerSeparator()
        TimerDigit(digits.minutes)
        TimerSeparator()
        TimerDigit(digits.seconds)
    }
}

@Composable
private fun TimerSeparator() {
    Text(
        text = ":",
        fontFamily = FontFamily.SansSerif,
        fontSize = 52.sp,
        color = MaterialTheme.colorScheme.onBackground,
    )
}
