package com.example.feature.mainmenu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.progress.PlayerProgressState
import com.example.core.save.SaveSystem
import com.example.core.truck.TruckRepository
import com.example.core.truck.TruckSpec
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MainMenuUiState(
    val progress: PlayerProgressState = PlayerProgressState(),
    val trucks: List<TruckSpec> = emptyList(),
    val activeTruck: TruckSpec? = null
)

class MainMenuViewModel(
    private val truckRepository: TruckRepository,
    private val saveSystem: SaveSystem
) : ViewModel() {
    private val catalog = truckRepository.getCatalog()
    private val _uiState = MutableStateFlow(
        MainMenuUiState(
            progress = saveSystem.snapshot.value.progress,
            trucks = catalog,
            activeTruck = truckRepository.getTruckById(saveSystem.snapshot.value.progress.selectedTruckId)
        )
    )
    val uiState: StateFlow<MainMenuUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            saveSystem.snapshot.collect { snap ->
                _uiState.value = MainMenuUiState(
                    progress = snap.progress,
                    trucks = catalog,
                    activeTruck = truckRepository.getTruckById(snap.progress.selectedTruckId)
                )
            }
        }
    }

    fun previewTruck(truckId: String) {
        saveSystem.selectTruck(truckId)
    }
}
