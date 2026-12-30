package com.example.feature.gameplay

/**
 * Gameplay module contract.
 * Intentionally contains NO fake 3D simulation on Day 1.
 * Defines clean interfaces for the physics engine, race HUD, and session lifecycle in future milestones.
 */
enum class RaceSessionPhase {
    IDLE,
    LOADING_ARENA,
    COUNTDOWN,
    ACTIVE,
    PAUSED,
    FINISHED
}

data class RaceTelemetrySnapshot(
    val speedKph: Float = 0f,
    val rpmRatio: Float = 0f,
    val gear: Int = 1,
    val nitroRatio: Float = 1f,
    val lap: Int = 1,
    val totalLaps: Int = 3,
    val elapsedMillis: Long = 0L,
    val phase: RaceSessionPhase = RaceSessionPhase.IDLE
)

interface GameplayEngineContract {
    val engineStatus: String
    fun isPlayableBuildAvailable(): Boolean
}

class Day1GameplayStub : GameplayEngineContract {
    override val engineStatus: String = "Architecture Ready — Physics & 3D Arena Pending"
    override fun isPlayableBuildAvailable(): Boolean = false
}
