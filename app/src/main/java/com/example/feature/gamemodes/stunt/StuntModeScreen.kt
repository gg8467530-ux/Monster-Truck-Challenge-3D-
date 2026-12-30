package com.example.feature.gamemodes.stunt

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Whatshot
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicPanel
import com.example.core.design.MilestoneNoticeDialog
import com.example.core.design.StatusPill
import com.example.feature.gamemodes.ChallengeDifficulty
import com.example.feature.gamemodes.GameModeContentRepository
import com.example.feature.gamemodes.StuntCategory
import com.example.feature.gamemodes.StuntChallenge
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ErrorRed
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
fun StuntModeScreen(
    contentRepository: GameModeContentRepository,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allChallenges = remember(contentRepository) { contentRepository.getStuntChallenges() }
    var selectedCategory by remember { mutableStateOf(StuntCategory.ALL) }
    var selectedChallenge by remember { mutableStateOf<StuntChallenge?>(null) }

    val filtered = remember(allChallenges, selectedCategory) {
        if (selectedCategory == StuntCategory.ALL) allChallenges
        else allChallenges.filter { it.category == selectedCategory }
    }
    val completedCount = remember(allChallenges) { allChallenges.count { it.completed } }

    val previewBg = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_loading_banner_1798620609869)
    } else null

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("stunt_mode_screen")
    ) {
        AsyncImage(
            model = R.drawable.img_loading_banner_1798620609869,
            contentDescription = stringResource(R.string.cd_loading_keyart),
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
                        listOf(ObsidianBg.copy(alpha = 0.88f), ObsidianBg.copy(alpha = 0.84f), ObsidianBg.copy(alpha = 0.96f))
                    )
                )
        )
        AtmosphericLightOverlay(leftTint = IgnitionOrange, rightTint = ChampionshipYellow)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            ArenaTopBar(
                title = "STUNT MODE",
                subtitle = "FREESTYLE CHALLENGES & COMBOS • GAMEPLAY DAY 6",
                accentColor = IgnitionOrange,
                onBack = onBack,
                trailing = {
                    StatusPill(
                        text = "$completedCount / ${allChallenges.size} CLEARED",
                        color = IgnitionOrange
                    )
                }
            )

            // Progress & Category Filter Bar
            MetallicPanel(
                accentBorder = IgnitionOrange.copy(alpha = 0.65f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        StuntCategory.entries.forEach { category ->
                            val selected = category == selectedCategory
                            val chipShape = CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp)
                            Box(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .clip(chipShape)
                                    .background(
                                        if (selected) IgnitionOrange.copy(alpha = 0.24f)
                                        else GunmetalPanel.copy(alpha = 0.85f)
                                    )
                                    .border(
                                        width = if (selected) 1.5.dp else 1.dp,
                                        color = if (selected) IgnitionOrange else SteelBorder,
                                        shape = chipShape
                                    )
                                    .clickable(role = Role.Tab) { selectedCategory = category }
                                    .testTag("stunt_cat_${category.name.lowercase()}")
                                    .padding(horizontal = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = category.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selected) ChampionshipYellow else TextSecondary
                                )
                            }
                        }
                    }

                    Column(horizontalAlignment = Alignment.End, modifier = Modifier.padding(end = 4.dp)) {
                        Text(
                            text = "STUNT PROGRESS",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        Box(
                            modifier = Modifier
                                .size(width = 96.dp, height = 6.dp)
                                .clip(CutCornerShape(2.dp))
                                .background(ObsidianBg)
                                .border(0.5.dp, SteelBorder, CutCornerShape(2.dp))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(
                                        if (allChallenges.isEmpty()) 0f
                                        else completedCount.toFloat() / allChallenges.size.toFloat()
                                    )
                                    .height(6.dp)
                                    .background(IgnitionOrange)
                            )
                        }
                    }
                }
            }

            // 2-Column Challenge Cards Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filtered, key = { it.id }) { challenge ->
                    StuntChallengeCard(
                        challenge = challenge,
                        onClick = { selectedChallenge = challenge }
                    )
                }
            }
        }

        selectedChallenge?.let { ch ->
            MilestoneNoticeDialog(
                title = ch.title,
                milestoneBadge = "${ch.category.label} • SCHEDULED DAY 6",
                message = "${ch.description}\n\nPlanned Reward: ${
                    NumberFormat.getNumberInstance(Locale.US).format(ch.coinReward)
                } Coins & ${ch.xpReward} XP.\n\nStunt physics and combo scoring will be activated on Day 6.",
                accentColor = IgnitionOrange,
                onDismiss = { selectedChallenge = null }
            )
        }
    }
}

@Composable
private fun StuntChallengeCard(
    challenge: StuntChallenge,
    onClick: () -> Unit
) {
    val diffColor = difficultyColor(challenge.difficulty)
    val shape = CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp)
    val coinsText = NumberFormat.getNumberInstance(Locale.US).format(challenge.coinReward)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 108.dp)
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.88f))
            .border(1.dp, diffColor.copy(alpha = 0.7f), shape)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("stunt_challenge_${challenge.id}")
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Filled.Whatshot, contentDescription = null, tint = IgnitionOrange, modifier = Modifier.size(16.dp))
                Text(
                    text = challenge.category.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = ElectricBlue
                )
            }
            StatusPill(text = challenge.difficulty.label, color = diffColor)
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = challenge.title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = challenge.description,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Icon(Icons.Filled.MonetizationOn, contentDescription = null, tint = ChampionshipYellow, modifier = Modifier.size(14.dp))
                    Text(coinsText, style = MaterialTheme.typography.labelMedium, color = ChampionshipYellow)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Icon(Icons.Filled.Bolt, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(14.dp))
                    Text("${challenge.xpReward} XP", style = MaterialTheme.typography.labelSmall, color = ElectricBlue)
                }
            }
            StatusPill(text = "DAY 6", color = TextSecondary)
        }
    }
}

internal fun difficultyColor(difficulty: ChallengeDifficulty): Color = when (difficulty) {
    ChallengeDifficulty.EASY -> SuccessGreen
    ChallengeDifficulty.MEDIUM -> ElectricBlue
    ChallengeDifficulty.HARD -> ChampionshipYellow
    ChallengeDifficulty.EXTREME -> ErrorRed
}
