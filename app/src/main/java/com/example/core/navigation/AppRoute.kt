package com.example.core.navigation

/**
 * Navigation routes for MONSTER TRUCK CHALLENGE 3D.
 */
object AppRoute {
    const val LOADING = "loading"
    const val MAIN_MENU = "main_menu"
    const val CAREER = "career"
    const val MULTIPLAYER = "multiplayer"
    const val STUNT = "stunt"
    const val FREE_DRIVE = "free_drive"
    const val TIME_TRIAL = "time_trial"
    const val PROFILE = "player_profile"
    const val GARAGE = "garage"
    const val SETTINGS = "settings"
    const val MODE_PLACEHOLDER = "mode_placeholder/{modeKey}"

    fun modePlaceholder(modeKey: String): String = "mode_placeholder/$modeKey"
}
