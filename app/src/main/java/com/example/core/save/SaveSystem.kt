package com.example.core.save

import android.content.Context
import android.content.SharedPreferences
import com.example.core.audio.AudioSettingsState
import com.example.core.graphics.GraphicsSettingsState
import com.example.core.progress.PlayerProgressState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Save System abstraction.
 * Day 2 adds SharedPreferencesSaveSystem for durable local player profile & preference data
 * while preserving the exact SaveSystem contract for Day 1 tests and future Room/Cloud upgrades.
 */
enum class ControlLayoutOption(val displayName: String) {
    TOUCH_PEDALS("TOUCH PEDALS"),
    STEERING_WHEEL("STEERING WHEEL"),
    TILT_STEER("TILT STEER")
}

enum class CameraPresetOption(val displayName: String) {
    CHASE_NEAR("CHASE NEAR"),
    CHASE_FAR("CHASE FAR"),
    HOOD_CAM("HOOD VIEW"),
    STADIUM_DYNAMIC("ARENA DYNAMIC")
}

enum class LanguageOption(val displayName: String, val code: String) {
    ENGLISH("ENGLISH", "EN"),
    SPANISH("ESPAÑOL", "ES"),
    FRENCH("FRANÇAIS", "FR"),
    GERMAN("DEUTSCH", "DE")
}

data class GameSaveSnapshot(
    val progress: PlayerProgressState = PlayerProgressState(),
    val graphics: GraphicsSettingsState = GraphicsSettingsState(),
    val audio: AudioSettingsState = AudioSettingsState(),
    val controlLayout: ControlLayoutOption = ControlLayoutOption.TOUCH_PEDALS,
    val cameraPreset: CameraPresetOption = CameraPresetOption.CHASE_NEAR,
    val language: LanguageOption = LanguageOption.ENGLISH,
    val lastSavedLabel: String = "LOCAL STORAGE • DAY 2"
)

interface SaveSystem {
    val snapshot: StateFlow<GameSaveSnapshot>
    fun selectTruck(truckId: String)
    fun updateDriverCallsign(callsign: String)
    fun updateAudio(transform: (AudioSettingsState) -> AudioSettingsState)
    fun updateControlLayout(option: ControlLayoutOption)
    fun updateCameraPreset(option: CameraPresetOption)
    fun updateLanguage(option: LanguageOption)
}

class InMemorySaveSystem(
    initial: GameSaveSnapshot = GameSaveSnapshot(lastSavedLabel = "SESSION ONLY • DAY 2")
) : SaveSystem {
    private val _snapshot = MutableStateFlow(initial)
    override val snapshot: StateFlow<GameSaveSnapshot> = _snapshot.asStateFlow()

    override fun selectTruck(truckId: String) {
        _snapshot.value = _snapshot.value.copy(
            progress = _snapshot.value.progress.copy(selectedTruckId = truckId)
        )
    }

    override fun updateDriverCallsign(callsign: String) {
        val cleaned = callsign.trim().take(20).ifEmpty { "ROOKIE DRIVER" }.uppercase()
        _snapshot.value = _snapshot.value.copy(
            progress = _snapshot.value.progress.copy(driverCallsign = cleaned)
        )
    }

    override fun updateAudio(transform: (AudioSettingsState) -> AudioSettingsState) {
        _snapshot.value = _snapshot.value.copy(
            audio = transform(_snapshot.value.audio)
        )
    }

    override fun updateControlLayout(option: ControlLayoutOption) {
        _snapshot.value = _snapshot.value.copy(controlLayout = option)
    }

    override fun updateCameraPreset(option: CameraPresetOption) {
        _snapshot.value = _snapshot.value.copy(cameraPreset = option)
    }

    override fun updateLanguage(option: LanguageOption) {
        _snapshot.value = _snapshot.value.copy(language = option)
    }
}

class SharedPreferencesSaveSystem(
    context: Context,
    defaults: GameSaveSnapshot = GameSaveSnapshot()
) : SaveSystem {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _snapshot = MutableStateFlow(loadSnapshot(defaults))
    override val snapshot: StateFlow<GameSaveSnapshot> = _snapshot.asStateFlow()

    private fun loadSnapshot(defaults: GameSaveSnapshot): GameSaveSnapshot {
        val callsign = prefs.getString(KEY_CALLSIGN, defaults.progress.driverCallsign)
            ?.takeIf { it.isNotBlank() } ?: defaults.progress.driverCallsign
        val truckId = prefs.getString(KEY_SELECTED_TRUCK, defaults.progress.selectedTruckId)
            ?.takeIf { it.isNotBlank() } ?: defaults.progress.selectedTruckId
        val level = prefs.getInt(KEY_LEVEL, defaults.progress.driverLevel).coerceAtLeast(1)
        val totalXp = prefs.getInt(KEY_TOTAL_XP, defaults.progress.totalXp).coerceAtLeast(0)
        val credits = prefs.getInt(KEY_CREDITS, defaults.progress.credits).coerceAtLeast(0)
        val completedMissions = prefs.getInt(KEY_COMPLETED_MISSIONS, defaults.progress.completedMissions)
            .coerceIn(0, defaults.progress.totalPlannedMissions)
        val raceVictories = prefs.getInt(KEY_RACE_VICTORIES, defaults.progress.raceVictories).coerceAtLeast(0)
        val achievements = prefs.getInt(KEY_ACHIEVEMENTS, defaults.progress.achievementsUnlocked)
            .coerceIn(0, defaults.progress.achievementsTotal)

        val masterVol = prefs.getFloat(KEY_MASTER_VOL, defaults.audio.masterVolume).coerceIn(0f, 1f)
        val engineVol = prefs.getFloat(KEY_ENGINE_VOL, defaults.audio.engineSfxVolume).coerceIn(0f, 1f)
        val crowdVol = prefs.getFloat(KEY_CROWD_VOL, defaults.audio.crowdAmbienceVolume).coerceIn(0f, 1f)
        val musicVol = prefs.getFloat(KEY_MUSIC_VOL, defaults.audio.menuMusicVolume).coerceIn(0f, 1f)
        val haptics = prefs.getBoolean(KEY_HAPTICS, defaults.audio.hapticsEnabled)

        val control = runCatching {
            ControlLayoutOption.valueOf(
                prefs.getString(KEY_CONTROL_LAYOUT, defaults.controlLayout.name) ?: defaults.controlLayout.name
            )
        }.getOrDefault(defaults.controlLayout)

        val camera = runCatching {
            CameraPresetOption.valueOf(
                prefs.getString(KEY_CAMERA_PRESET, defaults.cameraPreset.name) ?: defaults.cameraPreset.name
            )
        }.getOrDefault(defaults.cameraPreset)

        val language = runCatching {
            LanguageOption.valueOf(
                prefs.getString(KEY_LANGUAGE, defaults.language.name) ?: defaults.language.name
            )
        }.getOrDefault(defaults.language)

        return defaults.copy(
            progress = defaults.progress.copy(
                driverCallsign = callsign,
                selectedTruckId = truckId,
                driverLevel = level,
                totalXp = totalXp,
                credits = credits,
                completedMissions = completedMissions,
                raceVictories = raceVictories,
                achievementsUnlocked = achievements
            ),
            audio = defaults.audio.copy(
                masterVolume = masterVol,
                engineSfxVolume = engineVol,
                crowdAmbienceVolume = crowdVol,
                menuMusicVolume = musicVol,
                hapticsEnabled = haptics
            ),
            controlLayout = control,
            cameraPreset = camera,
            language = language,
            lastSavedLabel = "LOCAL SAVED • DAY 2"
        )
    }

    override fun selectTruck(truckId: String) {
        prefs.edit().putString(KEY_SELECTED_TRUCK, truckId).apply()
        _snapshot.value = _snapshot.value.copy(
            progress = _snapshot.value.progress.copy(selectedTruckId = truckId),
            lastSavedLabel = "LOCAL SAVED • DAY 2"
        )
    }

    override fun updateDriverCallsign(callsign: String) {
        val cleaned = callsign.trim().take(20).ifEmpty { "ROOKIE DRIVER" }.uppercase()
        prefs.edit().putString(KEY_CALLSIGN, cleaned).apply()
        _snapshot.value = _snapshot.value.copy(
            progress = _snapshot.value.progress.copy(driverCallsign = cleaned),
            lastSavedLabel = "LOCAL SAVED • DAY 2"
        )
    }

    override fun updateAudio(transform: (AudioSettingsState) -> AudioSettingsState) {
        val updated = transform(_snapshot.value.audio)
        prefs.edit()
            .putFloat(KEY_MASTER_VOL, updated.masterVolume)
            .putFloat(KEY_ENGINE_VOL, updated.engineSfxVolume)
            .putFloat(KEY_CROWD_VOL, updated.crowdAmbienceVolume)
            .putFloat(KEY_MUSIC_VOL, updated.menuMusicVolume)
            .putBoolean(KEY_HAPTICS, updated.hapticsEnabled)
            .apply()
        _snapshot.value = _snapshot.value.copy(audio = updated)
    }

    override fun updateControlLayout(option: ControlLayoutOption) {
        prefs.edit().putString(KEY_CONTROL_LAYOUT, option.name).apply()
        _snapshot.value = _snapshot.value.copy(controlLayout = option)
    }

    override fun updateCameraPreset(option: CameraPresetOption) {
        prefs.edit().putString(KEY_CAMERA_PRESET, option.name).apply()
        _snapshot.value = _snapshot.value.copy(cameraPreset = option)
    }

    override fun updateLanguage(option: LanguageOption) {
        prefs.edit().putString(KEY_LANGUAGE, option.name).apply()
        _snapshot.value = _snapshot.value.copy(language = option)
    }

    companion object {
        private const val PREFS_NAME = "monster_truck_challenge_save_v1"
        private const val KEY_CALLSIGN = "driver_callsign"
        private const val KEY_SELECTED_TRUCK = "selected_truck_id"
        private const val KEY_LEVEL = "driver_level"
        private const val KEY_TOTAL_XP = "total_xp"
        private const val KEY_CREDITS = "credits"
        private const val KEY_COMPLETED_MISSIONS = "completed_missions"
        private const val KEY_RACE_VICTORIES = "race_victories"
        private const val KEY_ACHIEVEMENTS = "achievements_unlocked"
        private const val KEY_MASTER_VOL = "master_vol"
        private const val KEY_ENGINE_VOL = "engine_vol"
        private const val KEY_CROWD_VOL = "crowd_vol"
        private const val KEY_MUSIC_VOL = "music_vol"
        private const val KEY_HAPTICS = "haptics_enabled"
        private const val KEY_CONTROL_LAYOUT = "control_layout"
        private const val KEY_CAMERA_PRESET = "camera_preset"
        private const val KEY_LANGUAGE = "language"
    }
}
