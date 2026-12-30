package com.example.core

import android.content.Context
import com.example.core.audio.AudioSettingsController
import com.example.core.audio.DefaultAudioSettingsController
import com.example.core.graphics.DefaultGraphicsSettingsController
import com.example.core.graphics.GraphicsSettingsController
import com.example.core.progress.DefaultPlayerProgressRepository
import com.example.core.progress.PlayerProgressRepository
import com.example.core.save.GameSaveSnapshot
import com.example.core.save.InMemorySaveSystem
import com.example.core.save.SaveSystem
import com.example.core.save.SharedPreferencesSaveSystem
import com.example.core.truck.DefaultTruckRepository
import com.example.core.truck.TruckRepository
import com.example.feature.gamemodes.DefaultGameModeCatalog
import com.example.feature.gamemodes.DefaultGameModeContentRepository
import com.example.feature.gamemodes.GameModeCatalog
import com.example.feature.gamemodes.GameModeContentRepository
import com.example.feature.gameplay.Day1GameplayStub
import com.example.feature.gameplay.GameplayEngineContract

/**
 * Manual dependency container providing clean separation across all Day 1 & Day 2 game modules.
 */
class AppContainer(context: Context? = null) {
    val truckRepository: TruckRepository = DefaultTruckRepository()
    val gameModeCatalog: GameModeCatalog = DefaultGameModeCatalog()
    val gameModeContentRepository: GameModeContentRepository = DefaultGameModeContentRepository()
    val graphicsController: GraphicsSettingsController = DefaultGraphicsSettingsController()
    val audioController: AudioSettingsController = DefaultAudioSettingsController()
    val progressRepository: PlayerProgressRepository = DefaultPlayerProgressRepository()
    val gameplayEngine: GameplayEngineContract = Day1GameplayStub()
    val saveSystem: SaveSystem = if (context != null) {
        SharedPreferencesSaveSystem(
            context = context,
            defaults = GameSaveSnapshot(
                progress = progressRepository.getInitialProgress(),
                graphics = graphicsController.getSnapshot(),
                audio = audioController.getDefaults()
            )
        )
    } else {
        InMemorySaveSystem(
            initial = GameSaveSnapshot(
                progress = progressRepository.getInitialProgress(),
                graphics = graphicsController.getSnapshot(),
                audio = audioController.getDefaults()
            )
        )
    }
}
