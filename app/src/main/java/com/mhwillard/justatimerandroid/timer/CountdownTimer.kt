package com.mhwillard.justatimerandroid.timer

import com.mhwillard.justatimerandroid.model.TimerState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CountdownTimer(
    private val ticker: TimerTicker = SystemTimerTicker(),
    private val tickMilliseconds: Long = 100,
) {
    fun countdown(initialSeconds: Long): Flow<TimerState> = flow {
        val safeSeconds = initialSeconds.coerceAtLeast(0)
        if (safeSeconds == 0L) {
            emit(TimerState.finished())
            return@flow
        }

        emit(TimerState.running(safeSeconds))
        val deadline = ticker.nowMilliseconds() + safeSeconds * 1_000
        var lastEmittedSeconds = safeSeconds

        while (true) {
            ticker.waitMilliseconds(tickMilliseconds)
            val remainingMilliseconds = (deadline - ticker.nowMilliseconds()).coerceAtLeast(0)
            if (remainingMilliseconds == 0L) {
                emit(TimerState.finished())
                return@flow
            }

            val remainingSeconds = (remainingMilliseconds + 999) / 1_000
            if (remainingSeconds != lastEmittedSeconds) {
                lastEmittedSeconds = remainingSeconds
                emit(TimerState.running(remainingSeconds))
            }
        }
    }
}
