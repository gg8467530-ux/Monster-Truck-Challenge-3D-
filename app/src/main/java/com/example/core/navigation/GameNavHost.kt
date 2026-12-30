package com.example.core.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.core.AppContainer
import com.example.feature.gamemodes.GameModeId
import com.example.feature.gamemodes.ModePlaceholderScreen
import com.example.feature.gamemodes.career.CareerModeScreen
import com.example.feature.gamemodes.freedrive.FreeDriveScreen
import com.example.feature.gamemodes.multiplayer.MultiplayerScreen
import com.example.feature.gamemodes.stunt.StuntModeScreen
import com.example.feature.gamemodes.timetrial.TimeTrialScreen
import com.example.feature.garage.GaragePlaceholderScreen
import com.example.feature.loading.LoadingScreen
import com.example.feature.loading.LoadingViewModel
import com.example.feature.mainmenu.MainMenuScreen
import com.example.feature.mainmenu.MainMenuViewModel
import com.example.feature.profile.PlayerProfileScreen
import com.example.feature.settings.SettingsScreen
import com.example.feature.settings.SettingsViewModel

@Composable
fun GameNavHost(
    container: AppContainer,
    startDestination: String = AppRoute.LOADING
) {
    val navController = rememberNavController()
    val loadingViewModel = remember { LoadingViewModel() }
    val mainMenuViewModel = remember(container) {
        MainMenuViewModel(
            truckRepository = container.truckRepository,
            saveSystem = container.saveSystem
        )
    }
    val settingsViewModel = remember(container) {
        SettingsViewModel(saveSystem = container.saveSystem)
    }

    val safePopBack: () -> Unit = {
        if (!navController.popBackStack()) {
            navController.navigate(AppRoute.MAIN_MENU) {
                popUpTo(0) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    val navigateToMode: (GameModeId) -> Unit = { modeId ->
        val route = when (modeId) {
            GameModeId.CAREER -> AppRoute.CAREER
            GameModeId.MULTIPLAYER -> AppRoute.MULTIPLAYER
            GameModeId.STUNT -> AppRoute.STUNT
            GameModeId.FREE_DRIVE -> AppRoute.FREE_DRIVE
            GameModeId.TIME_TRIAL -> AppRoute.TIME_TRIAL
            GameModeId.PLAY,
            GameModeId.EVENTS,
            GameModeId.LEADERBOARD,
            GameModeId.ACHIEVEMENTS -> AppRoute.modePlaceholder(modeId.routeKey)
        }
        navController.navigate(route) {
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = {
            fadeIn(animationSpec = tween(220)) + slideInHorizontally(tween(220)) { it / 14 }
        },
        exitTransition = {
            fadeOut(animationSpec = tween(180)) + slideOutHorizontally(tween(180)) { -it / 18 }
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(220)) + slideInHorizontally(tween(220)) { -it / 14 }
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(180)) + slideOutHorizontally(tween(180)) { it / 18 }
        }
    ) {
        composable(AppRoute.LOADING) {
            LoadingScreen(
                viewModel = loadingViewModel,
                onLoadingFinished = {
                    navController.navigate(AppRoute.MAIN_MENU) {
                        popUpTo(AppRoute.LOADING) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(AppRoute.MAIN_MENU) {
            MainMenuScreen(
                viewModel = mainMenuViewModel,
                onNavigateMode = navigateToMode,
                onNavigateProfile = {
                    navController.navigate(AppRoute.PROFILE) { launchSingleTop = true }
                },
                onNavigateGarage = {
                    navController.navigate(AppRoute.GARAGE) { launchSingleTop = true }
                },
                onNavigateSettings = {
                    navController.navigate(AppRoute.SETTINGS) { launchSingleTop = true }
                }
            )
        }

        composable(AppRoute.CAREER) {
            CareerModeScreen(
                contentRepository = container.gameModeContentRepository,
                saveSystem = container.saveSystem,
                onBack = safePopBack
            )
        }

        composable(AppRoute.MULTIPLAYER) {
            MultiplayerScreen(onBack = safePopBack)
        }

        composable(AppRoute.STUNT) {
            StuntModeScreen(
                contentRepository = container.gameModeContentRepository,
                onBack = safePopBack
            )
        }

        composable(AppRoute.FREE_DRIVE) {
            FreeDriveScreen(
                contentRepository = container.gameModeContentRepository,
                truckRepository = container.truckRepository,
                saveSystem = container.saveSystem,
                onBack = safePopBack,
                onOpenGarage = {
                    navController.navigate(AppRoute.GARAGE) { launchSingleTop = true }
                }
            )
        }

        composable(AppRoute.TIME_TRIAL) {
            TimeTrialScreen(
                contentRepository = container.gameModeContentRepository,
                onBack = safePopBack
            )
        }

        composable(AppRoute.PROFILE) {
            PlayerProfileScreen(
                truckRepository = container.truckRepository,
                saveSystem = container.saveSystem,
                onBack = safePopBack,
                onOpenGarage = {
                    navController.navigate(AppRoute.GARAGE) { launchSingleTop = true }
                },
                onOpenAchievements = {
                    navController.navigate(AppRoute.modePlaceholder(GameModeId.ACHIEVEMENTS.routeKey)) {
                        launchSingleTop = true
                    }
                },
                onOpenCareer = {
                    navController.navigate(AppRoute.CAREER) { launchSingleTop = true }
                }
            )
        }

        composable(AppRoute.GARAGE) {
            GaragePlaceholderScreen(
                truckRepository = container.truckRepository,
                saveSystem = container.saveSystem,
                onBack = safePopBack
            )
        }

        composable(AppRoute.SETTINGS) {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBack = safePopBack
            )
        }

        composable(
            route = AppRoute.MODE_PLACEHOLDER,
            arguments = listOf(navArgument("modeKey") { type = NavType.StringType })
        ) { backStackEntry ->
            val modeKey = backStackEntry.arguments?.getString("modeKey")
            val spec = container.gameModeCatalog.getByRouteKey(modeKey)
            ModePlaceholderScreen(
                spec = spec,
                onBack = safePopBack,
                onOpenGarage = {
                    navController.navigate(AppRoute.GARAGE) { launchSingleTop = true }
                }
            )
        }
    }
}
