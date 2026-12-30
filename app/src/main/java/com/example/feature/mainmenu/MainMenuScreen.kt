package com.example.feature.mainmenu

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsScore
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicMenuButton
import com.example.core.design.MetallicPrimaryButton
import com.example.core.design.MonsterTruckLogo
import com.example.core.design.PlayerHudStrip
import com.example.core.design.StatusPill
import com.example.core.truck.TruckSpec
import com.example.feature.gamemodes.GameModeId
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.MidnightSteel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PanelGlassStrong
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import java.text.NumberFormat
import java.util.Locale

@Composable
fun MainMenuScreen(
    viewModel: MainMenuViewModel,
    onNavigateMode: (GameModeId) -> Unit,
    onNavigateProfile: () -> Unit,
    onNavigateGarage: () -> Unit,
    onNavigateSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val previewBg = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_menu_arena_bg_1798620609869)
    } else null

    val infiniteTransition = rememberInfiniteTransition(label = "ambient_pulse")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.22f,
        targetValue = 0.44f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_alpha"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("main_menu_screen")
    ) {
        // Cinematic night stadium arena background
        AsyncImage(
            model = R.drawable.img_menu_arena_bg_1798620609869,
            contentDescription = stringResource(R.string.cd_arena_background),
            placeholder = previewBg,
            error = previewBg,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Left-to-right scrim keeping left menu ultra-crisp and letting right arena breathe
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0.0f to ObsidianBg.copy(alpha = 0.94f),
                            0.42f to ObsidianBg.copy(alpha = 0.80f),
                            0.72f to ObsidianBg.copy(alpha = 0.34f),
                            1.0f to ObsidianBg.copy(alpha = 0.62f)
                        )
                    )
                )
        )

        AtmosphericLightOverlay()

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            val isWide = maxWidth >= 680.dp
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // LEFT COMMAND COLUMN: Title + PLAY + 5 Racing Modes
                Column(
                    modifier = Modifier
                        .weight(if (isWide) 0.42f else 0.50f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Original Racing Logo & Large Title
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(top = 2.dp)
                    ) {
                        MonsterTruckLogo(size = 54.dp)
                        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            Text(
                                text = stringResource(R.string.game_title_top),
                                style = MaterialTheme.typography.displaySmall.copy(
                                    fontSize = 19.sp,
                                    letterSpacing = 1.6.sp
                                ),
                                color = TextPrimary,
                                maxLines = 1
                            )
                            Text(
                                text = stringResource(R.string.game_title_bottom),
                                style = MaterialTheme.typography.displayMedium.copy(
                                    fontSize = 22.sp,
                                    letterSpacing = 1.8.sp
                                ),
                                color = ChampionshipYellow,
                                maxLines = 1
                            )
                            Text(
                                text = stringResource(R.string.game_tagline),
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricBlue,
                                maxLines = 1
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // 1. PLAY (Primary Hero Action)
                    MetallicPrimaryButton(
                        label = stringResource(R.string.menu_play),
                        subtitle = "QUICK RACE • DAY 2 PLACEHOLDER",
                        icon = Icons.Filled.PlayArrow,
                        onClick = { onNavigateMode(GameModeId.PLAY) },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "menu_play_button"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // 2–6. Core Game Mode Buttons (Compact 2-Column Grid, all >=48dp height)
                    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            MetallicMenuButton(
                                label = stringResource(R.string.menu_career),
                                icon = Icons.Filled.SportsScore,
                                accentColor = ChampionshipYellow,
                                onClick = { onNavigateMode(GameModeId.CAREER) },
                                modifier = Modifier.weight(1f),
                                testTag = "menu_career_button"
                            )
                            MetallicMenuButton(
                                label = stringResource(R.string.menu_multiplayer),
                                icon = Icons.Filled.Groups,
                                accentColor = ElectricBlue,
                                onClick = { onNavigateMode(GameModeId.MULTIPLAYER) },
                                modifier = Modifier.weight(1f),
                                testTag = "menu_multiplayer_button"
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            MetallicMenuButton(
                                label = stringResource(R.string.menu_stunt),
                                icon = Icons.Filled.Whatshot,
                                accentColor = IgnitionOrange,
                                onClick = { onNavigateMode(GameModeId.STUNT) },
                                modifier = Modifier.weight(1f),
                                testTag = "menu_stunt_button"
                            )
                            MetallicMenuButton(
                                label = stringResource(R.string.menu_free_drive),
                                icon = Icons.Filled.Explore,
                                accentColor = ElectricBlue,
                                onClick = { onNavigateMode(GameModeId.FREE_DRIVE) },
                                modifier = Modifier.weight(1f),
                                testTag = "menu_free_drive_button"
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            MetallicMenuButton(
                                label = stringResource(R.string.menu_time_trial),
                                icon = Icons.Filled.Timer,
                                accentColor = ChampionshipYellow,
                                onClick = { onNavigateMode(GameModeId.TIME_TRIAL) },
                                modifier = Modifier.weight(1f),
                                testTag = "menu_time_trial_button"
                            )
                            MetallicMenuButton(
                                label = stringResource(R.string.menu_garage),
                                icon = Icons.Filled.Build,
                                accentColor = IgnitionOrange,
                                badge = "SHOW",
                                onClick = onNavigateGarage,
                                modifier = Modifier.weight(1f),
                                testTag = "menu_garage_button"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Subtle status line at bottom-left
                    Text(
                        text = "PREVIEW BUILD • 11 MODULES LINKED",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary.copy(alpha = 0.72f),
                        maxLines = 1
                    )
                }

                // RIGHT SHOWCASE STAGE: Player HUD + Hero Truck + 5 Bottom Dock Buttons
                Column(
                    modifier = Modifier
                        .weight(if (isWide) 0.58f else 0.50f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Top-Right Clickable Player Profile, Level, XP & Coins HUD
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PlayerHudStrip(
                            progress = state.progress,
                            onProfileClick = onNavigateProfile,
                            testTag = "menu_profile_hud_button"
                        )
                    }

                    // Center Hero Monster Truck Showcase
                    val activeTruck = state.activeTruck ?: state.trucks.firstOrNull()
                    if (activeTruck != null) {
                        HeroTruckShowcase(
                            truck = activeTruck,
                            allTrucks = state.trucks,
                            glowAlpha = glowAlpha,
                            onSelectTruck = viewModel::previewTruck,
                            onOpenGarage = onNavigateGarage,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }

                    // Bottom Utility Dock: 8. EVENTS, 9. LEADERBOARD, 10. ACHIEVEMENTS, 11. SETTINGS
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        DockUtilityButton(
                            label = stringResource(R.string.menu_events),
                            icon = Icons.Filled.CalendarMonth,
                            accentColor = IgnitionOrange,
                            onClick = { onNavigateMode(GameModeId.EVENTS) },
                            modifier = Modifier.weight(1f),
                            testTag = "menu_events_button"
                        )
                        DockUtilityButton(
                            label = stringResource(R.string.menu_leaderboard),
                            icon = Icons.Filled.Leaderboard,
                            accentColor = ElectricBlue,
                            onClick = { onNavigateMode(GameModeId.LEADERBOARD) },
                            modifier = Modifier.weight(1f),
                            testTag = "menu_leaderboard_button"
                        )
                        DockUtilityButton(
                            label = stringResource(R.string.menu_achievements),
                            icon = Icons.Filled.EmojiEvents,
                            accentColor = ChampionshipYellow,
                            onClick = { onNavigateMode(GameModeId.ACHIEVEMENTS) },
                            modifier = Modifier.weight(1f),
                            testTag = "menu_achievements_button"
                        )
                        DockUtilityButton(
                            label = stringResource(R.string.menu_settings),
                            icon = Icons.Filled.Settings,
                            accentColor = ElectricBlue,
                            onClick = onNavigateSettings,
                            modifier = Modifier.weight(1f),
                            testTag = "menu_settings_button"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroTruckShowcase(
    truck: TruckSpec,
    allTrucks: List<TruckSpec>,
    glowAlpha: Float,
    onSelectTruck: (String) -> Unit,
    onOpenGarage: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardShape = CutCornerShape(topStart = 14.dp, bottomEnd = 14.dp)

    Box(
        modifier = modifier
            .clip(cardShape)
            .background(MidnightSteel.copy(alpha = 0.55f))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    listOf(ElectricBlue.copy(alpha = 0.65f), SteelBorder, IgnitionOrange.copy(alpha = 0.65f))
                ),
                shape = cardShape
            )
            .clickable(role = Role.Button, onClick = onOpenGarage)
            .testTag("hero_truck_showcase")
    ) {
        // Animated ground spotlight beneath truck
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(ElectricBlue.copy(alpha = glowAlpha), Color.Transparent),
                    center = Offset(size.width * 0.72f, size.height * 0.25f),
                    radius = size.width * 0.5f
                )
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(IgnitionOrange.copy(alpha = glowAlpha * 0.9f), Color.Transparent),
                    center = Offset(size.width * 0.28f, size.height * 0.85f),
                    radius = size.width * 0.45f
                )
            )
        }

        // Crossfading Truck Artwork
        AnimatedContent(
            targetState = truck,
            transitionSpec = { fadeIn(tween(260)) togetherWith fadeOut(tween(200)) },
            label = "truck_preview"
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

        // Bottom gradient overlay for truck specs
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to ObsidianBg.copy(alpha = 0.35f),
                            0.55f to Color.Transparent,
                            1.0f to ObsidianBg.copy(alpha = 0.92f)
                        )
                    )
                )
        )

        // Top-left preview badge
        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatusPill(
                text = "VISUAL PREVIEW",
                color = ElectricBlue
            )
            if (!truck.unlocked) {
                StatusPill(
                    text = "CONCEPT",
                    color = ChampionshipYellow
                )
            }
        }

        // Top-right horsepower badge
        StatusPill(
            text = "${truck.horsepower} HP",
            color = IgnitionOrange,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
        )

        // Bottom truck name + selector chips
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = truck.name,
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontSize = 20.sp,
                        letterSpacing = 1.6.sp
                    ),
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${truck.classLabel} • ${truck.accentHexLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ChampionshipYellow,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Interactive showcase switcher buttons (>= 48dp touch height)
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                allTrucks.forEachIndexed { idx, spec ->
                    val isSelected = spec.id == truck.id
                    val chipShape = CutCornerShape(topStart = 5.dp, bottomEnd = 5.dp)
                    Box(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .width(48.dp)
                            .clip(chipShape)
                            .clickable(role = Role.RadioButton) { onSelectTruck(spec.id) }
                            .testTag("showcase_truck_${idx}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 36.dp, height = 24.dp)
                                .clip(chipShape)
                                .background(
                                    if (isSelected) IgnitionOrange else GunmetalPanel.copy(alpha = 0.85f)
                                )
                                .border(
                                    1.dp,
                                    if (isSelected) ChampionshipYellow else SteelBorder,
                                    chipShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "0${idx + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) ObsidianBg else TextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DockUtilityButton(
    label: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String
) {
    val shape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
    Column(
        modifier = modifier
            .heightIn(min = 50.dp)
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.90f))
            .border(1.dp, SteelBorder, shape)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag(testTag)
            .padding(horizontal = 6.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = accentColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
