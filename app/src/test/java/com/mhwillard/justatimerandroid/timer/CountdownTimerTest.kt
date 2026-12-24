package com.mhwillard.justatimerandroid.timer

import com.mhwillard.justatimerandroid.model.TimerStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class CountdownTimerTest {
    @Test
    fun `countdown emits each whole second and stops at zero`() = runTest {
        val ticker = VirtualTimerTicker()
        val states = CountdownTimer(ticker, tickMilliseconds = 100)
            .countdown(3)
            .toList()

        assertEquals(listOf(3L, 2L, 1L, 0L), states.map { it.remainingSeconds })
        assertEquals(TimerStatus.Finished, states.last().status)
        assertEquals(1, states.count { it.status == TimerStatus.Finished })
    }

    @Test
    fun `zero duration finishes immediately`() = runTest {
        val states = CountdownTimer(VirtualTimerTicker()).countdown(0).toList()

        assertEquals(1, states.size)
        assertEquals(0, states.single().remainingSeconds)
        assertEquals(TimerStatus.Finished, states.single().status)
    }
}

private class VirtualTimerTicker : TimerTicker {
    private var now = 0L

    override fun nowMilliseconds(): Long = now

    override suspend fun waitMilliseconds(milliseconds: Long) {
        delay(milliseconds)
        now += milliseconds
    }
}
