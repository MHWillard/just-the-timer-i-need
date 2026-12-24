package com.mhwillard.justatimerandroid.timer

import org.junit.Assert.assertEquals
import org.junit.Test

class TimerFormattingTest {
    @Test
    fun `formats five seconds as hours minutes and seconds`() {
        assertEquals("00:00:05", formatTimer(5))
    }

    @Test
    fun `formats minute and hour boundaries`() {
        assertEquals("00:01:00", formatTimer(60))
        assertEquals("01:00:00", formatTimer(3_600))
        assertEquals("12:34:56", formatTimer(45_296))
    }

    @Test
    fun `formats zero and clamps negative input`() {
        assertEquals("00:00:00", formatTimer(0))
        assertEquals("00:00:00", formatTimer(-5))
    }

    @Test
    fun `hour field grows for durations over ninety nine hours`() {
        assertEquals("100:00:00", formatTimer(360_000))
    }
}
