package com.example.core.progress

/**
 * Player Progress module.
 * Stores honest local driver data with zero invented victories or achievements.
 * Preserves Day 1 fields and adds Day 2 XP, missions, and race victory counters.
 */
data class PlayerProgressState(
    val driverCallsign: String = "ROOKIE DRIVER",
    val driverLevel: Int = 1,
    val totalXp: Int = 0,
    val xpPerLevel: Int = 1000,
    val credits: Int = 25000,
    val selectedTruckId: String = "terminus",
    val careerStage: String = "DAY 2 — NAVIGATION",
    val completedMissions: Int = 0,
    val totalPlannedMissions: Int = 100,
    val raceVictories: Int = 0,
    val trophiesCount: Int = 0,
    val achievementsUnlocked: Int = 0,
    val achievementsTotal: Int = 24
) {
    /** Coin balance alias matching Day 2 UI terminology while preserving Day 1 credits field. */
    val coins: Int get() = credits

    /** XP earned within the current level bracket. */
    val xpIntoCurrentLevel: Int
        get() = if (xpPerLevel > 0) (totalXp.coerceAtLeast(0) % xpPerLevel) else 0

    /** Normalized 0..1 progress bar ratio for the current level. */
    val xpProgress: Float
        get() = if (xpPerLevel > 0) xpIntoCurrentLevel.toFloat() / xpPerLevel.toFloat() else 0f

    /** Normalized 0..1 progress across the 100 planned career missions. */
    val careerCompletionRatio: Float
        get() = if (totalPlannedMissions > 0) {
            completedMissions.toFloat() / totalPlannedMissions.toFloat()
        } else 0f
}

interface PlayerProgressRepository {
    fun getInitialProgress(): PlayerProgressState
}

class DefaultPlayerProgressRepository : PlayerProgressRepository {
    override fun getInitialProgress(): PlayerProgressState = PlayerProgressState()
}
