package com.mhwillard.justatimerandroid.timer

data class TimerDigits(
    val hours: String,
    val minutes: String,
    val seconds: String,
) {
    val formatted: String
        get() = "$hours:$minutes:$seconds"
}

fun Long.toTimerDigits(): TimerDigits {
    val safeSeconds = coerceAtLeast(0)
    val hours = safeSeconds / 3_600
    val minutes = (safeSeconds % 3_600) / 60
    val seconds = safeSeconds % 60

    return TimerDigits(
        hours = hours.toString().padStart(2, '0'),
        minutes = minutes.toString().padStart(2, '0'),
        seconds = seconds.toString().padStart(2, '0'),
    )
}

fun formatTimer(seconds: Long): String = seconds.toTimerDigits().formatted
