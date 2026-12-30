package com.example.feature.gamemodes

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IgnitionOrange

/**
 * Game Modes module catalog.
 * Drives both the Main Menu buttons and honest Day-milestone placeholder screens.
 */
enum class GameModeId(val routeKey: String) {
    PLAY("play"),
    CAREER("career"),
    MULTIPLAYER("multiplayer"),
    STUNT("stunt"),
    FREE_DRIVE("free_drive"),
    TIME_TRIAL("time_trial"),
    EVENTS("events"),
    LEADERBOARD("leaderboard"),
    ACHIEVEMENTS("achievements")
}

data class GameModeSpec(
    val id: GameModeId,
    val title: String,
    val subtitle: String,
    val scheduledDay: Int,
    val owningModule: String,
    val accentColor: Color,
    val summary: String,
    val plannedFeatures: List<String>,
    val showGarageShortcut: Boolean = true
)

interface GameModeCatalog {
    fun getAll(): List<GameModeSpec>
    fun getById(id: GameModeId): GameModeSpec
    fun getByRouteKey(routeKey: String?): GameModeSpec
}

class DefaultGameModeCatalog : GameModeCatalog {
    private val modes = listOf(
        GameModeSpec(
            id = GameModeId.PLAY,
            title = "PLAY",
            subtitle = "QUICK ARENA RACE • PLACEHOLDER",
            scheduledDay = 2,
            owningModule = "feature/gameplay",
            accentColor = IgnitionOrange,
            summary = "Day 1 establishes the navigation shell and GameplayEngineContract only. Real-time 3D truck physics, track geometry, and race HUD start in upcoming milestones — no fake gameplay is simulated here.",
            plannedFeatures = listOf(
                "3D stadium arena rendering & lighting pipeline",
                "Real monster truck suspension & torque physics",
                "Race countdown, lap timing & live HUD telemetry",
                "AI rival trucks with competitive lane selection"
            )
        ),
        GameModeSpec(
            id = GameModeId.CAREER,
            title = "CAREER MODE",
            subtitle = "CHAMPIONSHIP PROGRESSION",
            scheduledDay = 9,
            owningModule = "core/progress + feature/gamemodes",
            accentColor = ChampionshipYellow,
            summary = "Progress from Rookie Arena qualifiers to World Monster Finals across tiered stadium events, unlocking upgrades, liveries, and heavyweight chassis.",
            plannedFeatures = listOf(
                "Multi-season tournament bracket & points table",
                "Credits rewards linked to PlayerProgress state",
                "Progressive truck & arena unlock milestones",
                "Persistent career save slot integration"
            )
        ),
        GameModeSpec(
            id = GameModeId.MULTIPLAYER,
            title = "MULTIPLAYER",
            subtitle = "ONLINE HEAD-TO-HEAD",
            scheduledDay = 12,
            owningModule = "feature/gamemodes + network",
            accentColor = ElectricBlue,
            summary = "Head-to-head online arena lobbies and synchronized stunt showdowns will connect here once backend matchmaking is implemented.",
            plannedFeatures = listOf(
                "Authenticated player profiles & matchmaking lobbies",
                "Low-latency ghost & real-time position sync",
                "Seasonal competitive rank tiers",
                "Private stadium rooms for friends"
            )
        ),
        GameModeSpec(
            id = GameModeId.STUNT,
            title = "STUNT MODE",
            subtitle = "FREESTYLE AIR & COMBOS",
            scheduledDay = 6,
            owningModule = "feature/gameplay + feature/gamemodes",
            accentColor = IgnitionOrange,
            summary = "Dedicated freestyle arena designed for massive backflips, wheelies, crush zones, and timed combo multipliers.",
            plannedFeatures = listOf(
                "Air-rotation & landing stability scoring engine",
                "Combo chains for flips, sky-wheelies & crush combos",
                "90-second freestyle stadium heat timer",
                "High-score medal thresholds"
            )
        ),
        GameModeSpec(
            id = GameModeId.FREE_DRIVE,
            title = "FREE DRIVE",
            subtitle = "OPEN STADIUM SANDBOX",
            scheduledDay = 5,
            owningModule = "feature/gameplay",
            accentColor = ElectricBlue,
            summary = "Untimed open practice arena for testing suspension tuning, experimenting with ramp lines, and mastering weight transfer.",
            plannedFeatures = listOf(
                "No timer, no race pressure open-arena driving",
                "Instant truck reset & quick ramp teleport",
                "Live camera angle switching",
                "Practice telemetry overlay"
            )
        ),
        GameModeSpec(
            id = GameModeId.TIME_TRIAL,
            title = "TIME TRIAL",
            subtitle = "PRECISION LAP ATTACK",
            scheduledDay = 10,
            owningModule = "feature/gamemodes + core/save",
            accentColor = ChampionshipYellow,
            summary = "Beat gold, silver, and bronze split times on technical stadium circuits and save personal best ghost laps.",
            plannedFeatures = listOf(
                "Sector split deltas & millisecond lap timer",
                "Personal best ghost replay comparison",
                "Bronze / Silver / Gold target medals",
                "Per-track best time persistence"
            )
        ),
        GameModeSpec(
            id = GameModeId.EVENTS,
            title = "EVENTS",
            subtitle = "ROTATING CHALLENGES",
            scheduledDay = 11,
            owningModule = "feature/gamemodes + core/progress",
            accentColor = IgnitionOrange,
            summary = "Featured weekly stadium cups, special weather night races, and limited-time livery challenges will appear in this hub.",
            plannedFeatures = listOf(
                "Weekly rotating arena challenge cards",
                "Special ruleset cups (Mega Air, Mud Sprint)",
                "Bonus credit & decal reward tracks",
                "Event expiration countdown timers"
            )
        ),
        GameModeSpec(
            id = GameModeId.LEADERBOARD,
            title = "LEADERBOARD",
            subtitle = "GLOBAL & FRIENDS RANKINGS",
            scheduledDay = 13,
            owningModule = "core/progress + network",
            accentColor = ElectricBlue,
            summary = "Ranked fastest laps, stunt high scores, and career championship standings will populate here once live data sync is wired.",
            plannedFeatures = listOf(
                "Filter by Race Track, Stunt Score & Time Trial",
                "Global, Regional & Personal Best tabs",
                "Truck class & chassis badges per entry",
                "Verified anti-cheat run metadata"
            ),
            showGarageShortcut = false
        ),
        GameModeSpec(
            id = GameModeId.ACHIEVEMENTS,
            title = "ACHIEVEMENTS",
            subtitle = "MILESTONES & TROPHIES",
            scheduledDay = 14,
            owningModule = "core/progress + core/save",
            accentColor = ChampionshipYellow,
            summary = "Track 24 planned driver milestones spanning career victories, monster stunts, garage builds, and flawless time trials.",
            plannedFeatures = listOf(
                "Tiered Bronze, Silver, Gold & Platinum trophies",
                "Progress bars synced from PlayerProgress state",
                "Credit & title unlock rewards",
                "Unlock toast notifications during gameplay"
            ),
            showGarageShortcut = false
        )
    )

    override fun getAll(): List<GameModeSpec> = modes

    override fun getById(id: GameModeId): GameModeSpec =
        modes.first { it.id == id }

    override fun getByRouteKey(routeKey: String?): GameModeSpec =
        modes.firstOrNull { it.id.routeKey == routeKey } ?: modes.first()
}
