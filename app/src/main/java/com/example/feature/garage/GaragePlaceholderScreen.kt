package com.example.feature.garage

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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicPanel
import com.example.core.design.SpecMeterBar
import com.example.core.design.StatusPill
import com.example.core.save.SaveSystem
import com.example.core.truck.TruckRepository
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun GaragePlaceholderScreen(
    truckRepository: TruckRepository,
    saveSystem: SaveSystem,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val snapshot by saveSystem.snapshot.collectAsStateWithLifecycle()
    val trucks = truckRepository.getCatalog()
    val activeTruck = truckRepository.getTruckById(snapshot.progress.selectedTruckId)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("garage_screen")
    ) {
        AtmosphericLightOverlay(leftTint = IgnitionOrange, rightTint = ElectricBlue)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            ArenaTopBar(
                title = "GARAGE",
                subtitle = "TRUCK SYSTEM CATALOG • 3D CUSTOMIZATION PENDING",
                accentColor = IgnitionOrange,
                onBack = onBack,
                trailing = {
                    StatusPill(text = "DAY 1 SHOWCASE", color = ChampionshipYellow)
                }
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Left: Selectable Truck List
                Column(
                    modifier = Modifier
                        .weight(0.36f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    trucks.forEach { truck ->
                        val selected = truck.id == activeTruck.id
                        val shape = CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 64.dp)
                                .clip(shape)
                                .background(
                                    if (selected) IgnitionOrange.copy(alpha = 0.2f)
                                    else GunmetalPanel.copy(alpha = 0.85f)
                                )
                                .border(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) IgnitionOrange else SteelBorder,
                                    shape = shape
                                )
                                .clickable(role = Role.Button) { saveSystem.selectTruck(truck.id) }
                                .testTag("garage_truck_item_${truck.id}")
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = truck.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary
                                    )
                                    StatusPill(
                                        text = if (truck.unlocked) "ACTIVE" else "LOCKED",
                                        color = if (truck.unlocked) ElectricBlue else ChampionshipYellow
                                    )
                                }
                                Text(
                                    text = "${truck.classLabel} • ${truck.horsepower} HP",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                        }
                    }

                    MetallicPanel(accentBorder = SteelBorder) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "DAY 1 NOTE",
                                style = MaterialTheme.typography.labelMedium,
                                color = ChampionshipYellow
                            )
                            Text(
                                text = "Paint, tires, suspension tuning, and 3D turntable controls are scheduled for future Garage milestones.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }

                // Right: Hero Truck Preview & Spec Meters
                MetallicPanel(
                    accentBorder = ElectricBlue,
                    modifier = Modifier
                        .weight(0.64f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Visual Preview Frame
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .clip(CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp))
                        ) {
                            AnimatedContent(
                                targetState = activeTruck,
                                transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                                label = "garage_preview"
                            ) { shown ->
                                val previewPainter = if (LocalInspectionMode.current) {
                                    painterResource(shown.previewRes)
                                } else null

                                AsyncImage(
                                    model = shown.previewRes,
                                    contentDescription = stringResource(R.string.cd_hero_truck),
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
                                            listOf(Color.Transparent, ObsidianBg.copy(alpha = 0.85f))
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = activeTruck.name,
                                    style = MaterialTheme.typography.displaySmall,
                                    color = TextPrimary
                                )
                                Text(
                                    text = activeTruck.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 2
                                )
                            }
                        }

                        // Preview Spec Meters (2x2)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SpecMeterBar(
                                label = "POWER",
                                value = activeTruck.powerRating,
                                color = IgnitionOrange,
                                modifier = Modifier.weight(1f)
                            )
                            SpecMeterBar(
                                label = "SUSPENSION",
                                value = activeTruck.suspensionRating,
                                color = ElectricBlue,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SpecMeterBar(
                                label = "GRIP",
                                value = activeTruck.gripRating,
                                color = ChampionshipYellow,
                                modifier = Modifier.weight(1f)
                            )
                            SpecMeterBar(
                                label = "NITRO",
                                value = activeTruck.nitroRating,
                                color = ElectricBlue,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }
            }
        }
    }
}
