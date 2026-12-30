package com.example.feature.loading

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoadingUiState(
    val progress: Float = 0f,
    val statusText: String = "Initializing Engine Modules",
    val isComplete: Boolean = false
)

class LoadingViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoadingUiState())
    val uiState: StateFlow<LoadingUiState> = _uiState.asStateFlow()

    private val steps = listOf(
        0.18f to "Initializing Engine Modules",
        0.38f to "Loading Arena Assets",
        0.58f to "Preparing Truck Catalog",
        0.76f to "Configuring Audio Pipeline",
        0.92f to "Syncing Player Profile",
        1.00f to "Ready for Ignition"
    )

    init {
        startBootSequence()
    }

    private fun startBootSequence() {
        viewModelScope.launch {
            for ((targetProgress, status) in steps) {
                if (_uiState.value.isComplete) return@launch
                _uiState.value = _uiState.value.copy(
                    progress = targetProgress,
                    statusText = status
                )
                delay(if (targetProgress >= 1f) 320L else 380L)
            }
            _uiState.value = _uiState.value.copy(isComplete = true, progress = 1f)
        }
    }

    fun skipLoading() {
        _uiState.value = LoadingUiState(
            progress = 1f,
            statusText = "Ready for Ignition",
            isComplete = true
        )
    }
}
