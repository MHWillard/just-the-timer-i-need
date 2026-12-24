package com.mhwillard.justatimerandroid.timer

import kotlinx.coroutines.delay

interface TimerTicker {
    fun nowMilliseconds(): Long
    suspend fun waitMilliseconds(milliseconds: Long)
}

class SystemTimerTicker : TimerTicker {
    override fun nowMilliseconds(): Long = System.nanoTime() / 1_000_000

    override suspend fun waitMilliseconds(milliseconds: Long) {
        delay(milliseconds)
    }
}
