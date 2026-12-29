package com.mhwillard.justatimerandroid.viewmodel

import com.mhwillard.justatimerandroid.model.TimerStatus
import com.mhwillard.justatimerandroid.timer.CountdownTimer
import com.mhwillard.justatimerandroid.timer.TimerTicker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TimerViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `start counts down resets timer and notifies completion`() = runTest(dispatcher) {
        val ticker = ViewModelTimerTicker()
        var completionCount = 0
        val viewModel = TimerViewModel(
            initialSeconds = 3,
            countdownTimer = CountdownTimer(ticker, 100),
            onTimerFinished = { completionCount += 1 },
        )

        assertEquals(3L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)

        viewModel.start()
        runCurrent()
        advanceTimeBy(3_000)
        runCurrent()

        assertEquals(3L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
        assertEquals(1, completionCount)

        viewModel.start()
        runCurrent()

        assertEquals(3L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Running, viewModel.state.value.status)
        assertEquals(1, completionCount)
    }

    @Test
    fun `pause preserves remaining duration and start resumes countdown`() = runTest(dispatcher) {
        val ticker = ViewModelTimerTicker()
        val viewModel = TimerViewModel(3, CountdownTimer(ticker, 100))

        viewModel.start()
        runCurrent()
        advanceTimeBy(1_100)
        runCurrent()
        assertEquals(2L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Running, viewModel.state.value.status)

        viewModel.pause()

        assertEquals(2L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Paused, viewModel.state.value.status)

        advanceTimeBy(3_000)
        runCurrent()
        assertEquals(2L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Paused, viewModel.state.value.status)

        viewModel.start()
        runCurrent()
        assertEquals(2L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Running, viewModel.state.value.status)

        advanceTimeBy(2_000)
        runCurrent()
        assertEquals(3L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
    }

    @Test
    fun `stop resets a paused timer`() = runTest(dispatcher) {
        val ticker = ViewModelTimerTicker()
        val viewModel = TimerViewModel(3, CountdownTimer(ticker, 100))

        viewModel.start()
        runCurrent()
        advanceTimeBy(1_100)
        runCurrent()
        viewModel.pause()
        viewModel.stop()

        assertEquals(3L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
    }

    @Test
    fun `stop leaves automatically reset completed timer unchanged`() = runTest(dispatcher) {
        val ticker = ViewModelTimerTicker()
        val viewModel = TimerViewModel(1, CountdownTimer(ticker, 100))

        viewModel.stop()
        assertEquals(1L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)

        viewModel.start()
        advanceTimeBy(1_000)
        runCurrent()
        assertEquals(1L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)

        viewModel.stop()
        assertEquals(1L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
    }

    @Test
    fun `repeated start does not create another countdown`() = runTest(dispatcher) {
        val ticker = ViewModelTimerTicker()
        val viewModel = TimerViewModel(2, CountdownTimer(ticker, 100))

        viewModel.start()
        viewModel.start()
        advanceTimeBy(2_000)
        runCurrent()

        assertEquals(20, ticker.waitCalls)
        assertEquals(2L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
    }

    @Test
    fun `set duration persists selection and resets timer`() = runTest(dispatcher) {
        var persistedSeconds = -1L
        val viewModel = TimerViewModel(
            initialSeconds = 3,
            onDurationChanged = { persistedSeconds = it },
        )

        viewModel.setDuration(125)

        assertEquals(125L, viewModel.configuredSeconds.value)
        assertEquals(125L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
        assertEquals(125L, persistedSeconds)
    }

    @Test
    fun `stop restores the newly configured duration`() = runTest(dispatcher) {
        val ticker = ViewModelTimerTicker()
        val viewModel = TimerViewModel(3, CountdownTimer(ticker, 100))
        viewModel.setDuration(7)
        viewModel.start()
        runCurrent()
        advanceTimeBy(1_100)
        runCurrent()

        viewModel.stop()

        assertEquals(7L, viewModel.configuredSeconds.value)
        assertEquals(7L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
    }

    @Test
    fun `default timer duration is zero`() = runTest(dispatcher) {
        val viewModel = TimerViewModel()

        assertEquals(0L, viewModel.configuredSeconds.value)
        assertEquals(0L, viewModel.state.value.remainingSeconds)
        assertEquals(TimerStatus.Idle, viewModel.state.value.status)
    }
}

private class ViewModelTimerTicker : TimerTicker {
    private var now = 0L
    var waitCalls = 0
        private set

    override fun nowMilliseconds(): Long = now

    override suspend fun waitMilliseconds(milliseconds: Long) {
        waitCalls += 1
        delay(milliseconds)
        now += milliseconds
    }
}
