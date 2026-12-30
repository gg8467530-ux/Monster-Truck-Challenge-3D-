package com.example.feature.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.SportsScore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicMenuButton
import com.example.core.design.MetallicPanel
import com.example.core.design.StatusPill
import com.example.core.save.SaveSystem
import com.example.core.truck.TruckRepository
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.DeepCobalt
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun PlayerProfileScreen(
    truckRepository: TruckRepository,
    saveSystem: SaveSystem,
    onBack: () -> Unit,
    onOpenGarage: () -> Unit,
    onOpenAchievements: () -> Unit,
    onOpenCareer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val snapshot by saveSystem.snapshot.collectAsStateWithLifecycle()
    val progress = snapshot.progress
    val catalog = remember(truckRepository) { truckRepository.getCatalog() }
    val unlockedTrucks = remember(catalog) { catalog.filter { it.unlocked } }
    val coinsText = NumberFormat.getNumberInstance(Locale.US).format(progress.coins)

    var showEditDialog by remember { mutableStateOf(false) }
    var draftName by remember(progress.driverCallsign) { mutableStateOf(progress.driverCallsign) }

    val previewBg = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_menu_arena_bg_1798620609869)
    } else null

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("player_profile_screen")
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
                        listOf(ObsidianBg.copy(alpha = 0.90f), ObsidianBg.copy(alpha = 0.88f), ObsidianBg.copy(alpha = 0.96f))
                    )
                )
        )
        AtmosphericLightOverlay(leftTint = ElectricBlue, rightTint = ChampionshipYellow)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            ArenaTopBar(
                title = "PLAYER PROFILE",
                subtitle = "LOCAL DRIVER RECORD • NO INVENTED STATS",
                accentColor = ElectricBlue,
                onBack = onBack,
                trailing = {
                    StatusPill(text = snapshot.lastSavedLabel, color = ChampionshipYellow)
                }
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Left Card: Identity, Level, XP Bar & Total Coins
                MetallicPanel(
                    accentBorder = ElectricBlue,
                    modifier = Modifier
                        .weight(0.42f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AccountCircle,
                                    contentDescription = null,
                                    tint = ElectricBlue,
                                    modifier = Modifier.size(54.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = progress.driverCallsign,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f, fill = false)
                                        )
                                        IconButton(
                                            onClick = {
                                                draftName = progress.driverCallsign
                                                showEditDialog = true
                                            },
                                            modifier = Modifier.testTag("profile_edit_name_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Edit,
                                                contentDescription = stringResource(R.string.cd_edit_callsign),
                                                tint = ChampionshipYellow,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                    StatusPill(
                                        text = "LEVEL ${progress.driverLevel}",
                                        color = ElectricBlue
                                    )
                                }
                            }

                            // XP Progress Section
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp))
                                    .background(ObsidianBg.copy(alpha = 0.72f))
                                    .border(1.dp, SteelBorder, CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp))
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Icon(Icons.Filled.Bolt, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(16.dp))
                                        Text("TOTAL XP", style = MaterialTheme.typography.labelMedium, color = TextPrimary)
                                    }
                                    Text(
                                        text = "${progress.totalXp} XP",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = ElectricBlue
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(CutCornerShape(2.dp))
                                        .background(GunmetalPanel)
                                        .border(0.5.dp, SteelBorder, CutCornerShape(2.dp))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(progress.xpProgress.coerceIn(0f, 1f))
                                            .height(8.dp)
                                            .background(Brush.horizontalGradient(listOf(DeepCobalt, ElectricBlue)))
                                    )
                                }
                                Text(
                                    text = "${progress.xpIntoCurrentLevel} / ${progress.xpPerLevel} XP TO LEVEL ${progress.driverLevel + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                            }

                            // Coins Section
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp))
                                    .background(ChampionshipYellow.copy(alpha = 0.12f))
                                    .border(1.dp, ChampionshipYellow.copy(alpha = 0.6f), CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp))
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Filled.MonetizationOn, contentDescription = null, tint = ChampionshipYellow, modifier = Modifier.size(22.dp))
                                    Column {
                                        Text("TOTAL COINS", style = MaterialTheme.typography.labelMedium, color = TextPrimary)
                                        Text("Starter local balance", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                    }
                                }
                                Text(
                                    text = coinsText,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = ChampionshipYellow,
                                    modifier = Modifier.testTag("profile_coins_value")
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "No fake purchases or reward transactions are enabled.",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }

                // Right Card: Driver Statistics Grid & Shortcuts
                MetallicPanel(
                    accentBorder = ChampionshipYellow.copy(alpha = 0.65f),
                    modifier = Modifier
                        .weight(0.58f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "LOCAL STATISTICS",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ProfileStatCard(
                                    label = "COMPLETED MISSIONS",
                                    value = "${progress.completedMissions} / ${progress.totalPlannedMissions}",
                                    icon = Icons.Filled.SportsScore,
                                    accent = ChampionshipYellow,
                                    modifier = Modifier.weight(1f)
                                )
                                ProfileStatCard(
                                    label = "RACE VICTORIES",
                                    value = "${progress.raceVictories}",
                                    icon = Icons.Filled.Flag,
                                    accent = IgnitionOrange,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ProfileStatCard(
                                    label = "ACHIEVEMENTS",
                                    value = "${progress.achievementsUnlocked} / ${progress.achievementsTotal}",
                                    icon = Icons.Filled.EmojiEvents,
                                    accent = ElectricBlue,
                                    modifier = Modifier.weight(1f)
                                )
                                ProfileStatCard(
                                    label = "UNLOCKED TRUCKS",
                                    value = "${unlockedTrucks.size} / ${catalog.size}",
                                    icon = Icons.Filled.DirectionsCar,
                                    accent = IgnitionOrange,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            // Unlocked Trucks Chips
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "OWNED CHASSIS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    unlockedTrucks.forEach { truck ->
                                        StatusPill(text = truck.name, color = ElectricBlue)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Navigation Shortcuts
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MetallicMenuButton(
                                label = "CAREER",
                                icon = Icons.Filled.SportsScore,
                                accentColor = ChampionshipYellow,
                                onClick = onOpenCareer,
                                modifier = Modifier.weight(1f),
                                testTag = "profile_career_button"
                            )
                            MetallicMenuButton(
                                label = "GARAGE",
                                icon = Icons.Filled.Build,
                                accentColor = IgnitionOrange,
                                onClick = onOpenGarage,
                                modifier = Modifier.weight(1f),
                                testTag = "profile_garage_button"
                            )
                            MetallicMenuButton(
                                label = "ACHIEVEMENTS",
                                icon = Icons.Filled.EmojiEvents,
                                accentColor = ElectricBlue,
                                onClick = onOpenAchievements,
                                modifier = Modifier.weight(1f),
                                testTag = "profile_achievements_button"
                            )
                        }
                    }
                }
            }
        }

        if (showEditDialog) {
            AlertDialog(
                onDismissRequest = { showEditDialog = false },
                containerColor = GunmetalPanel,
                title = {
                    Text(
                        text = "EDIT DRIVER NAME",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                },
                text = {
                    OutlinedTextField(
                        value = draftName,
                        onValueChange = { draftName = it.take(20) },
                        label = { Text("CALLSIGN (MAX 20 CHARS)") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricBlue,
                            unfocusedBorderColor = SteelBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("profile_name_input")
                    )
                },
                dismissButton = {
                    TextButton(onClick = { showEditDialog = false }) {
                        Text("CANCEL", color = TextSecondary)
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            saveSystem.updateDriverCallsign(draftName)
                            showEditDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ElectricBlue,
                            contentColor = ObsidianBg
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("profile_name_save_button")
                    ) {
                        Text("SAVE", style = MaterialTheme.typography.labelLarge)
                    }
                }
            )
        }
    }
}

@Composable
private fun ProfileStatCard(
    label: String,
    value: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val shape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
    Row(
        modifier = modifier
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.85f))
            .border(1.dp, accent.copy(alpha = 0.55f), shape)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
        Column {
            Text(text = value, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = TextSecondary, maxLines = 1)
        }
    }
}
