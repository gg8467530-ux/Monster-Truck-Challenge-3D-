package com.example.feature.gamemodes.career

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicPanel
import com.example.core.design.MilestoneNoticeDialog
import com.example.core.design.StatusPill
import com.example.core.save.SaveSystem
import com.example.feature.gamemodes.CareerMission
import com.example.feature.gamemodes.CareerTier
import com.example.feature.gamemodes.GameModeContentRepository
import com.example.feature.gamemodes.MissionLockStatus
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CareerModeScreen(
    contentRepository: GameModeContentRepository,
    saveSystem: SaveSystem,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val snapshot by saveSystem.snapshot.collectAsStateWithLifecycle()
    val allMissions = remember(contentRepository) { contentRepository.getCareerMissions() }
    var selectedTier by remember { mutableStateOf(CareerTier.ROOKIE) }
    var dialogMission by remember { mutableStateOf<CareerMission?>(null) }

    val visibleMissions = remember(allMissions, selectedTier) {
        allMissions.filter { it.tier == selectedTier }
    }

    val previewBg = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_menu_arena_bg_1798620609869)
    } else null

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("career_mode_screen")
    ) {
        AsyncImage(
            model = R.drawable.img_menu_arena_bg_1798620609869,
            contentDescription = stringResource(R.string.cd_arena_background),
            placeholder = previewBg,
            error = previewBg,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            ObsidianBg.copy(alpha = 0.90f),
                            ObsidianBg.copy(alpha = 0.85f),
                            ObsidianBg.copy(alpha = 0.95f)
                        )
                    )
                )
        )
        AtmosphericLightOverlay(leftTint = ChampionshipYellow, rightTint = ElectricBlue)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            ArenaTopBar(
                title = "CAREER MODE",
                subtitle = "100 PLANNED CHAMPIONSHIP MISSIONS • GAMEPLAY PENDING",
                accentColor = ChampionshipYellow,
                onBack = onBack,
                trailing = {
                    StatusPill(
                        text = "${snapshot.progress.completedMissions} / ${allMissions.size} COMPLETE",
                        color = ChampionshipYellow
                    )
                }
            )

            // Career Progress Bar + Tier Selector Row
            MetallicPanel(
                accentBorder = ChampionshipYellow.copy(alpha = 0.65f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CAREER PROGRESSION (${snapshot.progress.completedMissions} / ${allMissions.size})",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "${(snapshot.progress.careerCompletionRatio * 100).toInt()}% • MISSIONS NOT PLAYABLE YET",
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricBlue
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(CutCornerShape(2.dp))
                            .background(ObsidianBg)
                            .border(0.5.dp, SteelBorder, CutCornerShape(2.dp))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(snapshot.progress.careerCompletionRatio.coerceIn(0f, 1f))
                                .height(7.dp)
                                .background(Brush.horizontalGradient(listOf(IgnitionOrange, ChampionshipYellow)))
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CareerTier.entries.forEach { tier ->
                            val selected = tier == selectedTier
                            val chipShape = CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp)
                            Box(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .clip(chipShape)
                                    .background(
                                        if (selected) ChampionshipYellow.copy(alpha = 0.22f)
                                        else GunmetalPanel.copy(alpha = 0.8f)
                                    )
                                    .border(
                                        width = if (selected) 1.5.dp else 1.dp,
                                        color = if (selected) ChampionshipYellow else SteelBorder,
                                        shape = chipShape
                                    )
                                    .clickable(role = Role.Tab) { selectedTier = tier }
                                    .testTag("career_tier_${tier.name.lowercase()}")
                                    .padding(horizontal = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${tier.label} (${tier.startMission}-${tier.endMission})",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selected) ChampionshipYellow else TextSecondary,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            // Mission List (LazyColumn for silky 60fps across all 100 planned missions)
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .testTag("career_mission_list"),
                verticalArrangement = Arrangement.spacedBy(7.dp),
                contentPadding = PaddingValues(bottom = 8.dp)
            ) {
                items(visibleMissions, key = { it.number }) { mission ->
                    CareerMissionCard(
                        mission = mission,
                        onClick = { dialogMission = mission }
                    )
                }
            }
        }

        dialogMission?.let { mission ->
            MilestoneNoticeDialog(
                title = mission.title,
                milestoneBadge = if (mission.status == MissionLockStatus.PLANNED_PREVIEW) {
                    "PREVIEW • GAMEPLAY PENDING"
                } else {
                    "LOCKED • SCHEDULED DAY 9"
                },
                message = "${mission.description}\n\nPlanned Rewards: ${
                    NumberFormat.getNumberInstance(Locale.US).format(mission.coinReward)
                } Coins & ${mission.xpReward} XP.\n\nMissions cannot be launched until racing gameplay and progression rules are implemented.",
                accentColor = ChampionshipYellow,
                onDismiss = { dialogMission = null }
            )
        }
    }
}

@Composable
private fun CareerMissionCard(
    mission: CareerMission,
    onClick: () -> Unit
) {
    val shape = CutCornerShape(topStart = 9.dp, bottomEnd = 9.dp)
    val accent = when (mission.status) {
        MissionLockStatus.COMPLETED -> SuccessGreen
        MissionLockStatus.PLANNED_PREVIEW -> ElectricBlue
        MissionLockStatus.LOCKED -> SteelBorder
    }
    val coinsText = NumberFormat.getNumberInstance(Locale.US).format(mission.coinReward)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 60.dp)
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.88f))
            .border(1.dp, accent, shape)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("career_mission_${mission.number}")
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Mission number badge
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp))
                .background(ObsidianBg.copy(alpha = 0.9f))
                .border(1.dp, accent, CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "%02d".format(mission.number),
                style = MaterialTheme.typography.titleMedium,
                color = if (mission.status == MissionLockStatus.LOCKED) TextSecondary else accent
            )
        }

        // Title + Description
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = mission.title,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = mission.description,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Rewards & Status
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Icon(Icons.Filled.MonetizationOn, contentDescription = null, tint = ChampionshipYellow, modifier = Modifier.size(14.dp))
                    Text(coinsText, style = MaterialTheme.typography.labelMedium, color = ChampionshipYellow)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Icon(Icons.Filled.Bolt, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(14.dp))
                    Text("${mission.xpReward} XP", style = MaterialTheme.typography.labelSmall, color = ElectricBlue)
                }
            }

            StatusPill(
                text = when (mission.status) {
                    MissionLockStatus.COMPLETED -> "DONE"
                    MissionLockStatus.PLANNED_PREVIEW -> "PLANNED"
                    MissionLockStatus.LOCKED -> "LOCKED"
                },
                color = when (mission.status) {
                    MissionLockStatus.COMPLETED -> SuccessGreen
                    MissionLockStatus.PLANNED_PREVIEW -> ElectricBlue
                    MissionLockStatus.LOCKED -> TextSecondary
                }
            )

            Icon(
                imageVector = when (mission.status) {
                    MissionLockStatus.COMPLETED -> Icons.Filled.CheckCircle
                    MissionLockStatus.PLANNED_PREVIEW -> Icons.Filled.Schedule
                    MissionLockStatus.LOCKED -> Icons.Filled.Lock
                },
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
