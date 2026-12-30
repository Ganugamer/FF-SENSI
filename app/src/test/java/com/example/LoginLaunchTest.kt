package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w412dp-h915dp-xxhdpi")
class LoginLaunchTest {
  @get:Rule
  val composeTestRule = createAndroidComposeRule<MainActivity>()

  @Test
  fun wrong_credentials_show_error() {
    composeTestRule.onNodeWithTag("username_input").assertIsDisplayed().performTextInput("wrong")
    composeTestRule.onNodeWithTag("password_input").assertIsDisplayed().performTextInput("wrong")
    composeTestRule.onNodeWithTag("get_key_button").assertIsDisplayed()
    composeTestRule.onNodeWithTag("instagram_button").assertIsDisplayed()
    composeTestRule.onNodeWithTag("get_key_helper_text").assertIsDisplayed()
    composeTestRule.onNodeWithTag("login_button").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("login_error_message").assertIsDisplayed()
  }

  @Test
  fun full_flow_login_select_device_ram_results_and_logout() {
    composeTestRule.onNodeWithTag("username_input").performTextInput("ganugamer69")
    composeTestRule.onNodeWithTag("password_input").performTextInput("ganu@4574")
    composeTestRule.onNodeWithTag("login_button").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("logout_button").assertIsDisplayed()
    composeTestRule.onNodeWithTag("search_phone_input").assertIsDisplayed().performTextInput("Poco X6 Pro")
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("device_row_poc_x6p").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("ram_option_ram_8gb").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("sens_bar_general").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("copy_settings_button").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("reset_button").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("logout_button").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("username_input").assertIsDisplayed()
  }
}
