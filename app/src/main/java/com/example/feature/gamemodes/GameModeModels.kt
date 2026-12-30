package com.example.feature.gamemodes

import androidx.annotation.DrawableRes
import com.example.R

/**
 * Structured data models for Day 2 game mode interfaces:
 * Career (100 planned missions), Stunt Mode, Free Drive, and Time Trial.
 * Gameplay-dependent items remain honestly marked as pending/locked until implemented.
 */
enum class ChallengeDifficulty(val label: String) {
    EASY("EASY"),
    MEDIUM("MEDIUM"),
    HARD("HARD"),
    EXTREME("EXTREME")
}

// --- A. CAREER MODE (100 PLANNED MISSIONS) ---
enum class CareerTier(val label: String, val startMission: Int, val endMission: Int) {
    ROOKIE("ROOKIE CIRCUIT", 1, 20),
    CHALLENGER("ARENA CHALLENGERS", 21, 40),
    MASTERS("DIRT MASTERS", 41, 60),
    THUNDER("WORLD THUNDER", 61, 80),
    FINALS("APEX FINALS", 81, 100)
}

enum class MissionLockStatus {
    PLANNED_PREVIEW,
    LOCKED,
    COMPLETED
}

data class CareerMission(
    val number: Int,
    val title: String,
    val description: String,
    val tier: CareerTier,
    val coinReward: Int,
    val xpReward: Int,
    val status: MissionLockStatus
)

// --- C. STUNT MODE ---
enum class StuntCategory(val label: String) {
    ALL("ALL"),
    BACKFLIPS("BACKFLIPS"),
    WHEELIES("WHEELIES"),
    CRUSH("CRUSH ZONES"),
    BIG_AIR("BIG AIR")
}

data class StuntChallenge(
    val id: String,
    val title: String,
    val category: StuntCategory,
    val description: String,
    val difficulty: ChallengeDifficulty,
    val coinReward: Int,
    val xpReward: Int,
    val completed: Boolean = false
)

// --- D. FREE DRIVE ---
data class FreeDriveEnvironment(
    val id: String,
    val name: String,
    val subtitle: String,
    val surfaceType: String,
    val rampCount: Int,
    val lighting: String,
    val areaSizeLabel: String,
    val description: String,
    @param:DrawableRes val previewRes: Int
)

// --- E. TIME TRIAL ---
data class TimeTrialTrack(
    val id: String,
    val name: String,
    val environment: String,
    val difficulty: ChallengeDifficulty,
    val lengthLabel: String,
    val targetGoldTime: String,
    val targetSilverTime: String,
    val bestTime: String? = null, // Honest null when no race has been played yet
    @param:DrawableRes val previewRes: Int
)

interface GameModeContentRepository {
    fun getCareerMissions(): List<CareerMission>
    fun getStuntChallenges(): List<StuntChallenge>
    fun getFreeDriveEnvironments(): List<FreeDriveEnvironment>
    fun getTimeTrialTracks(): List<TimeTrialTrack>
}

class DefaultGameModeContentRepository : GameModeContentRepository {

    private val allCareerMissions: List<CareerMission> by lazy {
        val objectiveTemplates = listOf(
            "Stadium Sprint" to "Complete a timed dirt-oval heat inside the main arena.",
            "Mega Ramp Qualifier" to "Land clean approaches across dual steel launch ramps.",
            "Mud Bowl Elimination" to "Stay ahead of rival heats through deep sculpted mud lanes.",
            "Rhythm Section Run" to "Maintain momentum across consecutive stadium whoops.",
            "Freestyle Heat Check" to "Chain controlled airs and safe four-wheel landings.",
            "Night Lights Cup" to "Race under arena floodlights along slick wet asphalt turns.",
            "Canyon Gate Rush" to "Thread banked red-rock checkpoints before the target clock.",
            "Twin Jump Duel" to "Match rival launch speed over the center stadium bridge.",
            "Heavy Chassis Trial" to "Balance suspension travel over stacked obstacle decks.",
            "Tier Showcase Final" to "Beat the division benchmark to unlock the next championship tier."
        )

        (1..100).map { num ->
            val tier = CareerTier.entries.first { num in it.startMission..it.endMission }
            val (baseTitle, desc) = objectiveTemplates[(num - 1) % objectiveTemplates.size]
            val tierOffset = CareerTier.entries.indexOf(tier)
            val coinReward = 1500 + (num * 120) + (tierOffset * 400)
            val xpReward = 250 + (num * 25)
            // Never mark as playable or completed before actual gameplay exists.
            val status = if (num == 1) MissionLockStatus.PLANNED_PREVIEW else MissionLockStatus.LOCKED
            CareerMission(
                number = num,
                title = "M%02d • %s".format(num, baseTitle.uppercase()),
                description = desc,
                tier = tier,
                coinReward = coinReward,
                xpReward = xpReward,
                status = status
            )
        }
    }

    private val stuntChallenges = listOf(
        StuntChallenge(
            id = "bf_1",
            title = "FIRST ROTATION",
            category = StuntCategory.BACKFLIPS,
            description = "Target a single clean backflip off the main steel kicker ramp.",
            difficulty = ChallengeDifficulty.EASY,
            coinReward = 1800,
            xpReward = 300
        ),
        StuntChallenge(
            id = "bf_2",
            title = "DOUBLE APEX FLIP",
            category = StuntCategory.BACKFLIPS,
            description = "Build boost into the canyon mega-ramp for two consecutive flips.",
            difficulty = ChallengeDifficulty.EXTREME,
            coinReward = 6500,
            xpReward = 950
        ),
        StuntChallenge(
            id = "wh_1",
            title = "SKY WHEELIE 40M",
            category = StuntCategory.WHEELIES,
            description = "Hold front wheels airborne across the main straight stretch.",
            difficulty = ChallengeDifficulty.MEDIUM,
            coinReward = 2400,
            xpReward = 400
        ),
        StuntChallenge(
            id = "wh_2",
            title = "BALANCE MASTER",
            category = StuntCategory.WHEELIES,
            description = "Transition from a crest jump directly into a controlled nose wheelie.",
            difficulty = ChallengeDifficulty.HARD,
            coinReward = 4200,
            xpReward = 650
        ),
        StuntChallenge(
            id = "cr_1",
            title = "STEEL ROW SWEEP",
            category = StuntCategory.CRUSH,
            description = "Clear the full row of arena crush obstacles without tipping.",
            difficulty = ChallengeDifficulty.EASY,
            coinReward = 2000,
            xpReward = 320
        ),
        StuntChallenge(
            id = "cr_2",
            title = "OVERDRIVE CRUSH COMBO",
            category = StuntCategory.CRUSH,
            description = "Chain three crush zones with under 4 seconds between hits.",
            difficulty = ChallengeDifficulty.HARD,
            coinReward = 4800,
            xpReward = 720
        ),
        StuntChallenge(
            id = "ba_1",
            title = "FLOODLIGHT SOAR",
            category = StuntCategory.BIG_AIR,
            description = "Reach maximum launch height from the stadium center ramp.",
            difficulty = ChallengeDifficulty.MEDIUM,
            coinReward = 3000,
            xpReward = 480
        ),
        StuntChallenge(
            id = "ba_2",
            title = "CANYON HORIZON GAP",
            category = StuntCategory.BIG_AIR,
            description = "Clear the wide desert chasm jump and stick a four-wheel landing.",
            difficulty = ChallengeDifficulty.EXTREME,
            coinReward = 7200,
            xpReward = 1100
        )
    )

    private val freeDriveEnvironments = listOf(
        FreeDriveEnvironment(
            id = "night_arena",
            name = "MIDNIGHT STADIUM ARENA",
            subtitle = "PACKED DIRT & STEEL RAMPS",
            surfaceType = "Wet Dirt & Steel",
            rampCount = 8,
            lighting = "Night Floodlights",
            areaSizeLabel = "1.2 km²",
            description = "Closed-bowl stadium with oversized steel kickers, dirt landings, and twin rhythm lanes.",
            previewRes = R.drawable.img_menu_arena_bg_1798620609869
        ),
        FreeDriveEnvironment(
            id = "red_rock_canyon",
            name = "RED ROCK CANYON PARK",
            subtitle = "OPEN DESERT & BANKED CIRCUIT",
            surfaceType = "Hardpack Gravel & Sand",
            rampCount = 12,
            lighting = "Dusk Sunset",
            areaSizeLabel = "3.4 km²",
            description = "Expansive desert valley featuring banked sweeping turns, mesa drop-offs, and long straights.",
            previewRes = R.drawable.img_canyon_track_preview_1798622831457
        ),
        FreeDriveEnvironment(
            id = "thunder_pit",
            name = "THUNDER DOME PROVING GROUND",
            subtitle = "FREESTYLE TEST COMPLEX",
            surfaceType = "Asphalt & Mud Zones",
            rampCount = 10,
            lighting = "High-Contrast Spotlights",
            areaSizeLabel = "1.8 km²",
            description = "Purpose-built test ground for tuning suspension damping, nitro bursts, and big-air approaches.",
            previewRes = R.drawable.img_loading_banner_1798620609869
        )
    )

    private val timeTrialTracks = listOf(
        TimeTrialTrack(
            id = "tt_arena_oval",
            name = "ARENA SPRINT OVAL",
            environment = "Midnight Stadium Arena",
            difficulty = ChallengeDifficulty.EASY,
            lengthLabel = "1.4 KM • 3 LAPS",
            targetGoldTime = "01:12.50",
            targetSilverTime = "01:20.00",
            bestTime = null,
            previewRes = R.drawable.img_menu_arena_bg_1798620609869
        ),
        TimeTrialTrack(
            id = "tt_canyon_ridge",
            name = "CANYON RIDGE CIRCUIT",
            environment = "Red Rock Canyon Park",
            difficulty = ChallengeDifficulty.MEDIUM,
            lengthLabel = "2.6 KM • 3 LAPS",
            targetGoldTime = "01:48.00",
            targetSilverTime = "01:58.50",
            bestTime = null,
            previewRes = R.drawable.img_canyon_track_preview_1798622831457
        ),
        TimeTrialTrack(
            id = "tt_twin_ramp",
            name = "TWIN RAMP SWITCHBACK",
            environment = "Thunder Dome",
            difficulty = ChallengeDifficulty.HARD,
            lengthLabel = "2.1 KM • 3 LAPS",
            targetGoldTime = "01:36.20",
            targetSilverTime = "01:45.00",
            bestTime = null,
            previewRes = R.drawable.img_loading_banner_1798620609869
        ),
        TimeTrialTrack(
            id = "tt_steel_gp",
            name = "MIDNIGHT STEEL GP",
            environment = "Midnight Stadium Arena",
            difficulty = ChallengeDifficulty.EXTREME,
            lengthLabel = "3.0 KM • 4 LAPS",
            targetGoldTime = "02:14.00",
            targetSilverTime = "02:26.00",
            bestTime = null,
            previewRes = R.drawable.img_canyon_track_preview_1798622831457
        )
    )

    override fun getCareerMissions(): List<CareerMission> = allCareerMissions
    override fun getStuntChallenges(): List<StuntChallenge> = stuntChallenges
    override fun getFreeDriveEnvironments(): List<FreeDriveEnvironment> = freeDriveEnvironments
    override fun getTimeTrialTracks(): List<TimeTrialTrack> = timeTrialTracks
}
