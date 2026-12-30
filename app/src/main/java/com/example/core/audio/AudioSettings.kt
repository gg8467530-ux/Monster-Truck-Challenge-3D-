package com.example.core.audio

/**
 * Audio Settings module.
 * Foundation preferences prepared for the future sound effects & engine audio pipeline.
 */
data class AudioSettingsState(
    val masterVolume: Float = 0.85f,
    val engineSfxVolume: Float = 0.90f,
    val crowdAmbienceVolume: Float = 0.65f,
    val menuMusicVolume: Float = 0.70f,
    val hapticsEnabled: Boolean = true,
    val audioEngineMilestoneDay: Int = 8
)

interface AudioSettingsController {
    fun getDefaults(): AudioSettingsState
}

class DefaultAudioSettingsController : AudioSettingsController {
    override fun getDefaults(): AudioSettingsState = AudioSettingsState()
}
