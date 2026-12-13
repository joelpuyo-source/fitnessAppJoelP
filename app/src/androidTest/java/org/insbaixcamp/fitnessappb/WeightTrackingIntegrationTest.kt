package org.insbaixcamp.fitnessappb

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import org.insbaixcamp.fitnessappb.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessappb.ui.theme.FitnessAppBTheme
import org.junit.Rule
import org.junit.Test

class WeightTrackingIntegrationTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun guardarPes_actualitzaIMC_iAfegeixRegistre() {
        composeRule.setContent {
            FitnessAppBTheme {
                WeightTrackingScreen(70.0, 60.0, 170)
            }
        }

        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")
        composeRule.onNodeWithText("Guardar pes")
            .performClick()

        composeRule.onNodeWithText("27.68", substring = true)
            .assertIsDisplayed()
        composeRule.onNodeWithText("80.0 Kg")
            .assertIsDisplayed()
    }
}
