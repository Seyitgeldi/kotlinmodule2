package com.example.kotlinmodule2

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun addWaterButtonTest() {
        composeTestRule.setContent {
            WaterTracker()
        }

        composeTestRule
            .onNodeWithText("+250 мл")
            .assertIsDisplayed()
            .performClick()

        composeTestRule
            .onNodeWithText("250 мл")
            .assertIsDisplayed()
    }

    @Test
    fun finishDayButtonTest() {
        composeTestRule.setContent {
            WaterTracker()
        }

        repeat(6) {
            composeTestRule
                .onNodeWithText("+250 мл")
                .performClick()
        }

        composeTestRule
            .onNodeWithText("1500 мл")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Завершить день")
            .assertIsDisplayed()
            .performClick()

        composeTestRule
            .onNodeWithText("0 мл")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Дней подряд: 1")
            .assertIsDisplayed()
    }

    @Test
    fun consecutiveDaysTest() {
        composeTestRule.setContent {
            WaterTracker()
        }

        repeat(2) {
            repeat(6) {
                composeTestRule
                    .onNodeWithText("+250 мл")
                    .performClick()
            }

            composeTestRule
                .onNodeWithText("Завершить день")
                .performClick()
        }

        composeTestRule
            .onNodeWithText("Дней подряд: 2")
            .assertIsDisplayed()
    }

    @Test
    fun resetDaysTest() {
        composeTestRule.setContent {
            WaterTracker()
        }

        repeat(6) {
            composeTestRule
                .onNodeWithText("+250 мл")
                .performClick()
        }

        composeTestRule
            .onNodeWithText("Завершить день")
            .performClick()

        composeTestRule
            .onNodeWithText("Дней подряд: 1")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("+250 мл")
            .performClick()

        composeTestRule
            .onNodeWithText("Завершить день")
            .performClick()

        composeTestRule
            .onNodeWithText("Дней подряд: 0")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("0 мл")
            .assertIsDisplayed()
    }
}