package com.example.mohamednourhasnaoui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.rememberNavController
import com.example.mohamednourhasnaoui.navigation.AppNavigation
import org.junit.Rule
import org.junit.Test

class AppNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun clickingStartQuestNavigatesToCategoryScreen() {
        composeTestRule.setContent {
            val navController = rememberNavController()
            AppNavigation(navController = navController)
        }

        composeTestRule.waitUntil(timeoutMillis = 7000)  {
            composeTestRule
                .onAllNodesWithText("Start Quest")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }

        composeTestRule
            .onNodeWithText("Start Quest")
            .performClick()

        composeTestRule
            .onNodeWithText("Choose a Category")
            .assertIsDisplayed()
    }
}