package com.example.feature.gamemodes.multiplayer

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
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.VpnLock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicMenuButton
import com.example.core.design.MetallicPanel
import com.example.core.design.MetallicPrimaryButton
import com.example.core.design.MilestoneNoticeDialog
import com.example.core.design.StatusPill
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private enum class LobbyTab(val label: String) {
    PUBLIC("PUBLIC MATCHMAKING"),
    PRIVATE("PRIVATE ROOM")
}

@Composable
fun MultiplayerScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableStateOf(LobbyTab.PUBLIC) }
    var roomCode by remember { mutableStateOf("") }
    var statusDialog by remember { mutableStateOf<Pair<String, String>?>(null) }

    val previewBg = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_menu_arena_bg_1798620609869)
    } else null

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("multiplayer_screen")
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
                        listOf(ObsidianBg.copy(alpha = 0.90f), ObsidianBg.copy(alpha = 0.88f), ObsidianBg.copy(alpha = 0.95f))
                    )
                )
        )
        AtmosphericLightOverlay(leftTint = ElectricBlue, rightTint = IgnitionOrange)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            ArenaTopBar(
                title = "MULTIPLAYER LOBBY",
                subtitle = "MATCHMAKING & ROOM INTERFACE • NETWORKING PENDING",
                accentColor = ElectricBlue,
                onBack = onBack,
                trailing = {
                    StatusPill(text = "BACKEND OFFLINE • DAY 12", color = ElectricBlue)
                }
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Left Pane: Public Matchmaking / Private Room Controls
                MetallicPanel(
                    accentBorder = ElectricBlue,
                    modifier = Modifier
                        .weight(0.56f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Mode Tabs
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MetallicMenuButton(
                                label = "PUBLIC MATCHMAKING",
                                icon = Icons.Filled.Public,
                                accentColor = ElectricBlue,
                                selected = activeTab == LobbyTab.PUBLIC,
                                onClick = { activeTab = LobbyTab.PUBLIC },
                                modifier = Modifier.weight(1f),
                                testTag = "mp_tab_public"
                            )
                            MetallicMenuButton(
                                label = "PRIVATE ROOM",
                                icon = Icons.Filled.VpnLock,
                                accentColor = IgnitionOrange,
                                selected = activeTab == LobbyTab.PRIVATE,
                                onClick = { activeTab = LobbyTab.PRIVATE },
                                modifier = Modifier.weight(1f),
                                testTag = "mp_tab_private"
                            )
                        }

                        if (activeTab == LobbyTab.PUBLIC) {
                            val bannerShape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(bannerShape)
                                    .background(ObsidianBg.copy(alpha = 0.72f))
                                    .border(1.dp, ElectricBlue.copy(alpha = 0.5f), bannerShape)
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "PUBLIC ARENA QUEUE",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ElectricBlue
                                )
                                Text(
                                    text = "Online matchmaking requires a live game server backend, scheduled for Day 12. No simulated players or fake queues are displayed.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }

                            MetallicPrimaryButton(
                                label = "START PUBLIC MATCHMAKING",
                                subtitle = "REQUIRES ONLINE BACKEND • DAY 12",
                                icon = Icons.Filled.Public,
                                onClick = {
                                    statusDialog = "PUBLIC MATCHMAKING UNAVAILABLE" to
                                        "No live multiplayer backend is connected on Day 2. Real matchmaking queues will be integrated on Day 12."
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "mp_public_start_button"
                            )
                        } else {
                            // Room Code Input
                            OutlinedTextField(
                                value = roomCode,
                                onValueChange = { input ->
                                    roomCode = input.filter { it.isLetterOrDigit() }.uppercase().take(6)
                                },
                                label = { Text("ROOM CODE (UP TO 6 CHARS)") },
                                placeholder = { Text("e.g. MT2026") },
                                singleLine = true,
                                leadingIcon = {
                                    Icon(Icons.Filled.Key, contentDescription = null, tint = ChampionshipYellow)
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = ElectricBlue,
                                    unfocusedBorderColor = SteelBorder,
                                    focusedLabelColor = ElectricBlue,
                                    unfocusedLabelColor = TextSecondary,
                                    focusedTextColor = TextPrimary,
                                    unfocusedTextColor = TextPrimary
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("mp_room_code_input")
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MetallicMenuButton(
                                    label = "CREATE ROOM",
                                    icon = Icons.Filled.AddCircleOutline,
                                    accentColor = IgnitionOrange,
                                    onClick = {
                                        statusDialog = "CREATE ROOM UNAVAILABLE" to
                                            "Private lobby creation requires real networking services scheduled for Day 12. No placeholder room code is generated."
                                    },
                                    modifier = Modifier.weight(1f),
                                    testTag = "mp_create_room_button"
                                )
                                MetallicMenuButton(
                                    label = "JOIN ROOM",
                                    icon = Icons.Filled.MeetingRoom,
                                    accentColor = ChampionshipYellow,
                                    onClick = {
                                        val detail = if (roomCode.length < 4) {
                                            "Enter a valid 4–6 character room code. Note: live room joining requires the Day 12 online backend."
                                        } else {
                                            "Room code '$roomCode' captured. Live multiplayer servers are not connected yet — joining activates on Day 12."
                                        }
                                        statusDialog = "JOIN ROOM UNAVAILABLE" to detail
                                    },
                                    modifier = Modifier.weight(1f),
                                    testTag = "mp_join_room_button"
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(2.dp))
                        // Honest Backend Status Chip
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 36.dp)
                                .clip(CutCornerShape(6.dp))
                                .background(GunmetalPanel.copy(alpha = 0.7f))
                                .border(1.dp, SteelBorder, CutCornerShape(6.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("NETWORK STATUS", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            StatusPill(text = "DISCONNECTED", color = IgnitionOrange)
                        }
                    }
                }

                // Right Pane: Honest Empty Online Player List
                MetallicPanel(
                    accentBorder = SteelBorder,
                    modifier = Modifier
                        .weight(0.44f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ONLINE PLAYER LIST",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            StatusPill(text = "0 ONLINE", color = TextSecondary)
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(vertical = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CloudOff,
                                contentDescription = null,
                                tint = ElectricBlue.copy(alpha = 0.8f),
                                modifier = Modifier.size(40.dp)
                            )
                            Text(
                                text = "NO LIVE PLAYERS CONNECTED",
                                style = MaterialTheme.typography.labelLarge,
                                color = TextPrimary,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Fake players and mock lobbies are intentionally disabled. Real players will appear once networking is connected.",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                        }

                        StatusPill(text = "REAL-TIME SYNC • DAY 12", color = ElectricBlue)
                    }
                }
            }
        }

        statusDialog?.let { (title, message) ->
            MilestoneNoticeDialog(
                title = title,
                milestoneBadge = "MULTIPLAYER • DAY 12",
                message = message,
                accentColor = ElectricBlue,
                onDismiss = { statusDialog = null }
            )
        }
    }
}
