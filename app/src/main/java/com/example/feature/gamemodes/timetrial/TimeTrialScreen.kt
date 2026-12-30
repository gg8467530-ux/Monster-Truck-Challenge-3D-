package com.example.feature.gamemodes.timetrial

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicPanel
import com.example.core.design.MetallicPrimaryButton
import com.example.core.design.MilestoneNoticeDialog
import com.example.core.design.StatusPill
import com.example.feature.gamemodes.GameModeContentRepository
import com.example.feature.gamemodes.stunt.difficultyColor
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun TimeTrialScreen(
    contentRepository: GameModeContentRepository,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tracks = remember(contentRepository) { contentRepository.getTimeTrialTracks() }
    var selectedTrack by remember { mutableStateOf(tracks.first()) }
    var showStartDialog by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("time_trial_screen")
    ) {
        AtmosphericLightOverlay(leftTint = ChampionshipYellow, rightTint = ElectricBlue)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            ArenaTopBar(
                title = "TIME TRIAL",
                subtitle = "PRECISION TRACK ATTACK • TIMING ENGINE DAY 10",
                accentColor = ChampionshipYellow,
                onBack = onBack,
                trailing = {
                    StatusPill(text = "${tracks.size} TRACKS LISTED", color = ChampionshipYellow)
                }
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Left: Track Selector List
                Column(
                    modifier = Modifier
                        .weight(0.40f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "AVAILABLE TRACKS",
                        style = MaterialTheme.typography.labelMedium,
                        color = ChampionshipYellow
                    )

                    tracks.forEach { track ->
                        val selected = track.id == selectedTrack.id
                        val diffColor = difficultyColor(track.difficulty)
                        val shape = CutCornerShape(topStart = 9.dp, bottomEnd = 9.dp)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 64.dp)
                                .clip(shape)
                                .background(
                                    if (selected) ChampionshipYellow.copy(alpha = 0.18f)
                                    else GunmetalPanel.copy(alpha = 0.88f)
                                )
                                .border(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) ChampionshipYellow else SteelBorder,
                                    shape = shape
                                )
                                .clickable(role = Role.RadioButton) { selectedTrack = track }
                                .testTag("timetrial_track_${track.id}")
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = track.name,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = track.lengthLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                            }
                            StatusPill(text = track.difficulty.label, color = diffColor)
                        }
                    }
                }

                // Right: Selected Track Preview + Best/Target Time + Start Button
                MetallicPanel(
                    accentBorder = ChampionshipYellow,
                    modifier = Modifier
                        .weight(0.60f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .clip(CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp))
                        ) {
                            AnimatedContent(
                                targetState = selectedTrack,
                                transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                label = "track_preview"
                            ) { shown ->
                                val previewPainter = if (LocalInspectionMode.current) {
                                    painterResource(shown.previewRes)
                                } else null
                                AsyncImage(
                                    model = shown.previewRes,
                                    contentDescription = shown.name,
                                    placeholder = previewPainter,
                                    error = previewPainter,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(Color.Transparent, ObsidianBg.copy(alpha = 0.88f))
                                        )
                                    )
                            )

                            StatusPill(
                                text = selectedTrack.difficulty.label,
                                color = difficultyColor(selectedTrack.difficulty),
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(10.dp)
                            )

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = selectedTrack.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "${selectedTrack.environment} • ${selectedTrack.lengthLabel}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                        }

                        // Best Time / Target Time Cards (honest --:--.-- when unplayed)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TimeStatCard(
                                label = "BEST TIME",
                                value = selectedTrack.bestTime ?: "--:--.--",
                                subtitle = if (selectedTrack.bestTime == null) "NO RECORD YET" else "PERSONAL BEST",
                                accent = ElectricBlue,
                                modifier = Modifier.weight(1f)
                            )
                            TimeStatCard(
                                label = "GOLD TARGET",
                                value = selectedTrack.targetGoldTime,
                                subtitle = "SILVER: ${selectedTrack.targetSilverTime}",
                                accent = ChampionshipYellow,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        MetallicPrimaryButton(
                            label = "START TIME TRIAL",
                            subtitle = "${selectedTrack.name} • DAY 10 PLACEHOLDER",
                            icon = Icons.Filled.Timer,
                            onClick = { showStartDialog = true },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "timetrial_start_button"
                        )
                    }
                }
            }
        }

        if (showStartDialog) {
            MilestoneNoticeDialog(
                title = "TIME TRIAL PENDING",
                milestoneBadge = "SCHEDULED • DAY 10",
                message = "Track: ${selectedTrack.name}\nGold Target: ${selectedTrack.targetGoldTime}\n\nMillisecond lap timing, sector splits, and ghost replays will activate on Day 10.",
                accentColor = ChampionshipYellow,
                onDismiss = { showStartDialog = false }
            )
        }
    }
}

@Composable
private fun TimeStatCard(
    label: String,
    value: String,
    subtitle: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val shape = CutCornerShape(topStart = 7.dp, bottomEnd = 7.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.88f))
            .border(1.dp, accent.copy(alpha = 0.6f), shape)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        Text(text = value, style = MaterialTheme.typography.titleLarge, color = accent)
        Text(text = subtitle, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}
