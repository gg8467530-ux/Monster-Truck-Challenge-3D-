package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.core.AppContainer
import com.example.core.navigation.AppRoute
import com.example.core.navigation.GameNavHost
import com.example.core.save.SharedPreferencesSaveSystem
import com.example.ui.theme.MonsterTruckTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MonsterTruckAppTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `app name matches Monster Truck Challenge 3D`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Monster Truck Challenge 3D", context.getString(R.string.app_name))
    }

    @Test
    fun `loading screen skips cleanly to main menu`() {
        val container = AppContainer()
        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.LOADING)
            }
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("loading_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("loading_skip_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("main_menu_screen").assertIsDisplayed()
    }

    @Test
    fun `all five dedicated game mode screens and placeholders navigate cleanly with back`() {
        val container = AppContainer()
        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.MAIN_MENU)
            }
        }
        composeTestRule.waitForIdle()

        // 5 Dedicated Day 2 Game Mode screens + Day 1 Play placeholder
        val leftMenuTargets = listOf(
            "menu_play_button" to "mode_placeholder_screen_play",
            "menu_career_button" to "career_mode_screen",
            "menu_multiplayer_button" to "multiplayer_screen",
            "menu_stunt_button" to "stunt_mode_screen",
            "menu_free_drive_button" to "free_drive_screen",
            "menu_time_trial_button" to "time_trial_screen"
        )

        for ((buttonTag, screenTag) in leftMenuTargets) {
            composeTestRule.onNodeWithTag(buttonTag).performScrollTo().performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag(screenTag).assertIsDisplayed()
            composeTestRule.onNodeWithTag("back_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("main_menu_screen").assertIsDisplayed()
        }

        // Bottom dock buttons
        val dockTargets = listOf(
            "menu_events_button" to "mode_placeholder_screen_events",
            "menu_leaderboard_button" to "mode_placeholder_screen_leaderboard",
            "menu_achievements_button" to "mode_placeholder_screen_achievements",
            "menu_settings_button" to "settings_screen"
        )

        for ((buttonTag, screenTag) in dockTargets) {
            composeTestRule.onNodeWithTag(buttonTag).performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag(screenTag).assertIsDisplayed()
            composeTestRule.onNodeWithTag("back_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("main_menu_screen").assertIsDisplayed()
        }

        // Garage shortcut
        composeTestRule.onNodeWithTag("menu_garage_button").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("garage_screen").assertIsDisplayed()
    }

    @Test
    fun `player profile opens from HUD showing coins, XP, and editable callsign`() {
        val container = AppContainer()
        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.MAIN_MENU)
            }
        }
        composeTestRule.waitForIdle()

        // Main menu HUD shows starter coins & XP
        composeTestRule.onNodeWithText("25,000").assertIsDisplayed()
        composeTestRule.onNodeWithText("0 / 1000 XP").assertIsDisplayed()

        // Navigate to Player Profile
        composeTestRule.onNodeWithTag("menu_profile_hud_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("player_profile_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("profile_coins_value").assertIsDisplayed()
        composeTestRule.onNodeWithText("0 / 100").assertIsDisplayed()
        composeTestRule.onNodeWithText("1 / 3").assertIsDisplayed()

        // Edit driver callsign locally
        composeTestRule.onNodeWithTag("profile_edit_name_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("profile_name_input").performTextClearance()
        composeTestRule.onNodeWithTag("profile_name_input").performTextInput("APEX ACE")
        composeTestRule.onNodeWithTag("profile_name_save_button").performClick()
        composeTestRule.waitForIdle()
        assertEquals("APEX ACE", container.saveSystem.snapshot.value.progress.driverCallsign)
    }

    @Test
    fun `career repository provides 100 planned missions and multiplayer shows honest empty state`() {
        val container = AppContainer()
        assertEquals(100, container.gameModeContentRepository.getCareerMissions().size)

        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.MULTIPLAYER)
            }
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("NO LIVE PLAYERS CONNECTED").assertIsDisplayed()
        composeTestRule.onNodeWithText("0 ONLINE").assertIsDisplayed()
    }

    @Test
    fun `free drive truck shortcut opens garage and time trial displays honest empty best time`() {
        val container = AppContainer()
        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.FREE_DRIVE)
            }
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("freedrive_truck_shortcut").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("garage_screen").assertIsDisplayed()
    }

    @Test
    fun `time trial displays honest placeholder best time and target time`() {
        val container = AppContainer()
        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.TIME_TRIAL)
            }
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("--:--.--").assertIsDisplayed()
        composeTestRule.onNodeWithText("01:12.50").assertIsDisplayed()
    }

    @Test
    fun `settings screen shows all 5 sections and Day 7 graphics notice`() {
        val container = AppContainer()
        composeTestRule.setContent {
            MonsterTruckTheme {
                GameNavHost(container = container, startDestination = AppRoute.SETTINGS)
            }
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("GRAPHICS FOUNDATION").assertIsDisplayed()
        composeTestRule.onNodeWithText("LOCKED • DAY 7").assertIsDisplayed()

        composeTestRule.onNodeWithTag("settings_tab_audio").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("AUDIO PIPELINE FOUNDATION").assertIsDisplayed()

        composeTestRule.onNodeWithTag("settings_tab_controls").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("CONTROLS LAYOUT").assertIsDisplayed()

        composeTestRule.onNodeWithTag("settings_tab_camera").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("CAMERA PRESET").assertIsDisplayed()

        composeTestRule.onNodeWithTag("settings_tab_language").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("LANGUAGE PREFERENCE").assertIsDisplayed()
    }

    @Test
    fun `shared preferences save system persists callsign and selected truck`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val writer = SharedPreferencesSaveSystem(context)
        writer.updateDriverCallsign("THUNDER KING")
        writer.selectTruck("volt_crusher")

        val reader = SharedPreferencesSaveSystem(context)
        assertEquals("THUNDER KING", reader.snapshot.value.progress.driverCallsign)
        assertEquals("volt_crusher", reader.snapshot.value.progress.selectedTruckId)
    }
}
