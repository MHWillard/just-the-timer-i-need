package com.mhwillard.justatimerandroid.ui

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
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
        composeRule.onNodeWithText("Play").assertIsEnabled().performClick()
        composeRule.onNodeWithText("Play").assertIsNotEnabled()

        composeRule.waitUntil(timeoutMillis = 2_500) {
            composeRule.onAllNodes(
                hasContentDescription("00:00:00"),
            ).fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithContentDescription("00:00:00").fetchSemanticsNode()
        composeRule.onNodeWithText("Play").assertIsEnabled()
    }
}
