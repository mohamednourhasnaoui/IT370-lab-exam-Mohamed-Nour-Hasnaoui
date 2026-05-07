package com.example.mohamednourhasnaoui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.mohamednourhasnaoui.screens.MainMenuScreen
import org.junit.Rule
import org.junit.Test

class MainMenuScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun mainMenuShowsTitleAndStartButton() {
        composeTestRule.setContent {
            MainMenuScreen(
                onStartClick = {}
            )
        }

        composeTestRule
            .onNodeWithText("Tunisia Heritage Quest")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Start Quest")
            .assertIsDisplayed()
    }
}