package com.example.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.save.CameraPresetOption
import com.example.core.save.ControlLayoutOption
import com.example.core.save.GameSaveSnapshot
import com.example.core.save.LanguageOption
import com.example.core.save.SaveSystem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class SettingsSection(val label: String, val testTag: String) {
    GRAPHICS("GRAPHICS", "settings_tab_graphics"),
    AUDIO("AUDIO", "settings_tab_audio"),
    CONTROLS("CONTROLS", "settings_tab_controls"),
    CAMERA("CAMERA", "settings_tab_camera"),
    LANGUAGE("LANGUAGE", "settings_tab_language")
}

data class SettingsUiState(
    val selectedSection: SettingsSection = SettingsSection.GRAPHICS,
    val saveSnapshot: GameSaveSnapshot = GameSaveSnapshot()
)

class SettingsViewModel(
    private val saveSystem: SaveSystem
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        SettingsUiState(
            selectedSection = SettingsSection.GRAPHICS,
            saveSnapshot = saveSystem.snapshot.value
        )
    )
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            saveSystem.snapshot.collect { snap ->
                _uiState.value = _uiState.value.copy(saveSnapshot = snap)
            }
        }
    }

    fun selectSection(section: SettingsSection) {
        _uiState.value = _uiState.value.copy(selectedSection = section)
    }

    fun updateMasterVolume(value: Float) {
        saveSystem.updateAudio { it.copy(masterVolume = value.coerceIn(0f, 1f)) }
    }

    fun updateEngineVolume(value: Float) {
        saveSystem.updateAudio { it.copy(engineSfxVolume = value.coerceIn(0f, 1f)) }
    }

    fun updateCrowdVolume(value: Float) {
        saveSystem.updateAudio { it.copy(crowdAmbienceVolume = value.coerceIn(0f, 1f)) }
    }

    fun toggleHaptics(enabled: Boolean) {
        saveSystem.updateAudio { it.copy(hapticsEnabled = enabled) }
    }

    fun selectControlLayout(option: ControlLayoutOption) {
        saveSystem.updateControlLayout(option)
    }

    fun selectCameraPreset(option: CameraPresetOption) {
        saveSystem.updateCameraPreset(option)
    }

    fun selectLanguage(option: LanguageOption) {
        saveSystem.updateLanguage(option)
    }
}
