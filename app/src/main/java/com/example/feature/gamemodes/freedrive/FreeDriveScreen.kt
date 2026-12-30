package com.example.feature.gamemodes.freedrive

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
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Explore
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicMenuButton
import com.example.core.design.MetallicPanel
import com.example.core.design.MetallicPrimaryButton
import com.example.core.design.MilestoneNoticeDialog
import com.example.core.design.StatusPill
import com.example.core.save.SaveSystem
import com.example.core.truck.TruckRepository
import com.example.feature.gamemodes.GameModeContentRepository
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun FreeDriveScreen(
    contentRepository: GameModeContentRepository,
    truckRepository: TruckRepository,
    saveSystem: SaveSystem,
    onBack: () -> Unit,
    onOpenGarage: () -> Unit,
    modifier: Modifier = Modifier
) {
    val environments = remember(contentRepository) { contentRepository.getFreeDriveEnvironments() }
    var selectedEnv by remember { mutableStateOf(environments.first()) }
    var showStartDialog by remember { mutableStateOf(false) }

    val snapshot by saveSystem.snapshot.collectAsStateWithLifecycle()
    val activeTruck = truckRepository.getTruckById(snapshot.progress.selectedTruckId)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("free_drive_screen")
    ) {
        AtmosphericLightOverlay(leftTint = ElectricBlue, rightTint = IgnitionOrange)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            ArenaTopBar(
                title = "FREE DRIVE",
                subtitle = "OPEN SANDBOX ENVIRONMENTS • DRIVING ENGINE DAY 5",
                accentColor = ElectricBlue,
                onBack = onBack,
                trailing = {
                    StatusPill(text = "TRUCK: ${activeTruck.name}", color = ChampionshipYellow)
                }
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Left: Environments List + Truck Selection Shortcut
                Column(
                    modifier = Modifier
                        .weight(0.38f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "AVAILABLE ENVIRONMENTS",
                        style = MaterialTheme.typography.labelMedium,
                        color = ElectricBlue
                    )

                    environments.forEach { env ->
                        val selected = env.id == selectedEnv.id
                        val shape = CutCornerShape(topStart = 9.dp, bottomEnd = 9.dp)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 60.dp)
                                .clip(shape)
                                .background(
                                    if (selected) ElectricBlue.copy(alpha = 0.20f)
                                    else GunmetalPanel.copy(alpha = 0.88f)
                                )
                                .border(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) ElectricBlue else SteelBorder,
                                    shape = shape
                                )
                                .clickable(role = Role.RadioButton) { selectedEnv = env }
                                .testTag("freedrive_env_${env.id}")
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = env.name,
                                style = MaterialTheme.typography.labelLarge,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = env.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) ElectricBlue else TextSecondary
                            )
                        }
                    }

                    // Truck Selection Shortcut -> Garage
                    MetallicMenuButton(
                        label = "CHANGE TRUCK (${activeTruck.name})",
                        icon = Icons.Filled.Build,
                        accentColor = IgnitionOrange,
                        onClick = onOpenGarage,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "freedrive_truck_shortcut"
                    )
                }

                // Right: Environment Preview + Driving Info + Start Driving Button
                MetallicPanel(
                    accentBorder = ElectricBlue,
                    modifier = Modifier
                        .weight(0.62f)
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
                                targetState = selectedEnv,
                                transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                label = "env_preview"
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
                                text = "ENVIRONMENT PREVIEW",
                                color = ElectricBlue,
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(10.dp)
                            )

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = selectedEnv.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TextPrimary
                                )
                                Text(
                                    text = selectedEnv.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 2
                                )
                            }
                        }

                        // Driving Information Tiles
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            InfoChipTile("SURFACE", selectedEnv.surfaceType, ElectricBlue, Modifier.weight(1f))
                            InfoChipTile("RAMPS", "${selectedEnv.rampCount} STEEL/DIRT", ChampionshipYellow, Modifier.weight(1f))
                            InfoChipTile("AREA", selectedEnv.areaSizeLabel, IgnitionOrange, Modifier.weight(1f))
                            InfoChipTile("LIGHTING", selectedEnv.lighting, ElectricBlue, Modifier.weight(1f))
                        }

                        MetallicPrimaryButton(
                            label = "START DRIVING",
                            subtitle = "${selectedEnv.name} • ${activeTruck.name}",
                            icon = Icons.Filled.Explore,
                            onClick = { showStartDialog = true },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "freedrive_start_button"
                        )
                    }
                }
            }
        }

        if (showStartDialog) {
            MilestoneNoticeDialog(
                title = "FREE DRIVE PENDING",
                milestoneBadge = "SCHEDULED • DAY 5",
                message = "Selected environment: ${selectedEnv.name}\nSelected truck: ${activeTruck.name}\n\nReal-time 3D driving physics and sandbox controls will be implemented in an upcoming milestone.",
                accentColor = ElectricBlue,
                onDismiss = { showStartDialog = false }
            )
        }
    }
}

@Composable
private fun InfoChipTile(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val shape = CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.85f))
            .border(1.dp, accent.copy(alpha = 0.45f), shape)
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextSecondary, maxLines = 1)
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = accent,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
