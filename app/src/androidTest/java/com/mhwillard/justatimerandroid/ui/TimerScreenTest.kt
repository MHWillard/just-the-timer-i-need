package com.mhwillard.justatimerandroid.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mhwillard.justatimerandroid.model.TimerState
import com.mhwillard.justatimerandroid.ui.theme.TimerTheme
import com.mhwillard.justatimerandroid.viewmodel.TimerViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TimerScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun playStartsCountdownAndFinishesAtZero() {
        val viewModel = TimerViewModel(initialSeconds = 1)
        composeRule.setContent {
            TimerTheme {
                TimerScreen(viewModel)
            }
        }

        composeRule.onNodeWithContentDescription("00:00:01").fetchSemanticsNode()
        composeRule.onNodeWithText("Stop").assertIsNotEnabled()
        composeRule.onNodeWithText("Play").assertIsEnabled().performClick()
        composeRule.onAllNodes(hasText("Play")).assertCountEquals(0)
        composeRule.onNodeWithText("Pause").assertIsEnabled()
        composeRule.onNodeWithText("Stop").assertIsEnabled()

        composeRule.waitUntil(timeoutMillis = 2_500) {
            composeRule.onAllNodes(
                hasContentDescription("00:00:00"),
            ).fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithContentDescription("00:00:00").fetchSemanticsNode()
        composeRule.onNodeWithText("Play").assertIsEnabled()
        composeRule.onAllNodes(hasText("Pause")).assertCountEquals(0)
        composeRule.onNodeWithText("Stop").assertIsEnabled()
    }

    @Test
    fun stopRestoresOriginalDurationAndStopsCountdown() {
        val viewModel = TimerViewModel(initialSeconds = 2)
        composeRule.setContent {
            TimerTheme {
                TimerScreen(viewModel)
            }
        }

        composeRule.onNodeWithText("Stop").assertIsNotEnabled()
        composeRule.onNodeWithText("Play").performClick()
        composeRule.onAllNodes(hasText("Play")).assertCountEquals(0)
        composeRule.onNodeWithText("Pause").assertIsEnabled()
        composeRule.onNodeWithText("Stop").assertIsEnabled()

        composeRule.waitUntil(timeoutMillis = 2_000) {
            composeRule.onAllNodes(
                hasContentDescription("00:00:01"),
            ).fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Stop").performClick()

        composeRule.onNodeWithContentDescription("00:00:02").fetchSemanticsNode()
        composeRule.onNodeWithText("Play").assertIsEnabled()
        composeRule.onNodeWithText("Stop").assertIsNotEnabled()
    }

    @Test
    fun pauseAndResumePreserveCountdown() {
        val viewModel = TimerViewModel(initialSeconds = 2)
        composeRule.setContent {
            TimerTheme {
                TimerScreen(viewModel)
            }
        }

        composeRule.onNodeWithText("Play").performClick()
        composeRule.waitUntil(timeoutMillis = 2_000) {
            composeRule.onAllNodes(
                hasContentDescription("00:00:01"),
            ).fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithText("Pause").performClick()

        composeRule.onNodeWithContentDescription("00:00:01").fetchSemanticsNode()
        composeRule.onAllNodes(hasText("Pause")).assertCountEquals(0)
        composeRule.onNodeWithText("Play").assertIsEnabled()
        composeRule.onNodeWithText("Stop").assertIsEnabled()

        composeRule.onNodeWithText("Play").performClick()
        composeRule.onAllNodes(hasText("Play")).assertCountEquals(0)
        composeRule.onNodeWithText("Pause").assertIsEnabled()
    }

    @Test
    fun tappingTimerOpensDurationPicker() {
        composeRule.setContent {
            TimerTheme {
                TimerScreen(TimerViewModel(initialSeconds = 0))
            }
        }

        composeRule.onNodeWithContentDescription("00:00:00").performClick()

        composeRule.onNodeWithTag("duration_picker_dialog").fetchSemanticsNode()
        composeRule.onNodeWithContentDescription("Hours selector").fetchSemanticsNode()
        composeRule.onNodeWithContentDescription("Minutes selector").fetchSemanticsNode()
        composeRule.onNodeWithContentDescription("Seconds selector").fetchSemanticsNode()
    }

    @Test
    fun themeToggleSwitchesSunAndMoonIcons() {
        var darkTheme by mutableStateOf(false)
        composeRule.setContent {
            TimerTheme(darkTheme = darkTheme) {
                TimerScreen(
                    state = TimerState.idle(60),
                    darkTheme = darkTheme,
                    onThemeToggle = { darkTheme = !darkTheme },
                    onPlay = {},
                    onPause = {},
                    onStop = {},
                )
            }
        }

        composeRule.onNodeWithContentDescription("Light mode. Switch to dark mode")
            .performClick()

        composeRule.onNodeWithContentDescription("Dark mode. Switch to light mode")
            .fetchSemanticsNode()
        composeRule.onAllNodes(
            hasContentDescription("Light mode. Switch to dark mode"),
        ).assertCountEquals(0)
    }
}
