package com.example.feature.settings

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DisplaySettings
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LockClock
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.core.design.ArenaTopBar
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MetallicMenuButton
import com.example.core.design.MetallicPanel
import com.example.core.design.StatusPill
import com.example.core.save.CameraPresetOption
import com.example.core.save.ControlLayoutOption
import com.example.core.save.LanguageOption
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("settings_screen")
    ) {
        AtmosphericLightOverlay(leftTint = ElectricBlue, rightTint = IgnitionOrange)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            ArenaTopBar(
                title = stringResource(R.string.settings_title),
                subtitle = stringResource(R.string.settings_subtitle),
                accentColor = ElectricBlue,
                onBack = onBack,
                trailing = {
                    StatusPill(
                        text = state.saveSnapshot.lastSavedLabel,
                        color = ChampionshipYellow
                    )
                }
            )

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Left Section Navigation Rail (5 Required Sections)
                Column(
                    modifier = Modifier
                        .weight(0.32f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    SettingsSection.entries.forEach { section ->
                        MetallicMenuButton(
                            label = section.label,
                            icon = sectionIcon(section),
                            accentColor = sectionAccent(section),
                            selected = state.selectedSection == section,
                            badge = if (section == SettingsSection.GRAPHICS) "DAY 7" else null,
                            onClick = { viewModel.selectSection(section) },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = section.testTag
                        )
                    }
                }

                // Right Section Detail Pane
                MetallicPanel(
                    accentBorder = sectionAccent(state.selectedSection),
                    modifier = Modifier
                        .weight(0.68f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        when (state.selectedSection) {
                            SettingsSection.GRAPHICS -> GraphicsSectionPane(state)
                            SettingsSection.AUDIO -> AudioSectionPane(state, viewModel)
                            SettingsSection.CONTROLS -> ControlsSectionPane(state, viewModel)
                            SettingsSection.CAMERA -> CameraSectionPane(state, viewModel)
                            SettingsSection.LANGUAGE -> LanguageSectionPane(state, viewModel)
                        }
                    }
                }
            }
        }
    }
}

private fun sectionIcon(section: SettingsSection): ImageVector = when (section) {
    SettingsSection.GRAPHICS -> Icons.Filled.DisplaySettings
    SettingsSection.AUDIO -> Icons.Filled.VolumeUp
    SettingsSection.CONTROLS -> Icons.Filled.Gamepad
    SettingsSection.CAMERA -> Icons.Filled.Videocam
    SettingsSection.LANGUAGE -> Icons.Filled.Language
}

private fun sectionAccent(section: SettingsSection): Color = when (section) {
    SettingsSection.GRAPHICS -> IgnitionOrange
    SettingsSection.AUDIO -> ElectricBlue
    SettingsSection.CONTROLS -> ChampionshipYellow
    SettingsSection.CAMERA -> ElectricBlue
    SettingsSection.LANGUAGE -> IgnitionOrange
}

@Composable
private fun GraphicsSectionPane(state: SettingsUiState) {
    val g = state.saveSnapshot.graphics
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "GRAPHICS FOUNDATION",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = "Actual graphics controls will be implemented in Day ${g.controlsReadyMilestoneDay}.",
                style = MaterialTheme.typography.bodySmall,
                color = ChampionshipYellow
            )
        }
        StatusPill(text = "LOCKED • DAY ${g.controlsReadyMilestoneDay}", color = IgnitionOrange)
    }

    // Notice banner
    val shape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(IgnitionOrange.copy(alpha = 0.14f))
            .border(1.dp, IgnitionOrange.copy(alpha = 0.55f), shape)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.LockClock,
            contentDescription = null,
            tint = IgnitionOrange,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = "GraphicsSettingsState is wired in core/graphics. Interactive quality sliders, frame-rate locks, and shader toggles activate on Day 7.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextPrimary
        )
    }

    // Read-only architecture preview grid
    ReadOnlySpecRow("Default Preset", g.activePreset.displayName, IgnitionOrange)
    ReadOnlySpecRow("Target Frame Rate", "${g.targetFps} FPS", ElectricBlue)
    ReadOnlySpecRow("Dynamic Shadows", if (g.dynamicShadowsEnabled) "ENABLED" else "OFF", ChampionshipYellow)
    ReadOnlySpecRow("Particle Quality", g.particleQualityLabel, ElectricBlue)
    ReadOnlySpecRow("Anti-Aliasing", g.antiAliasingLabel, IgnitionOrange)
}

@Composable
private fun AudioSectionPane(state: SettingsUiState, viewModel: SettingsViewModel) {
    val audio = state.saveSnapshot.audio
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "AUDIO PIPELINE FOUNDATION",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = "Session preferences ready for Day ${audio.audioEngineMilestoneDay} sound engine.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
        StatusPill(text = "ENGINE DAY ${audio.audioEngineMilestoneDay}", color = ElectricBlue)
    }

    VolumeSliderRow("MASTER VOLUME", audio.masterVolume, viewModel::updateMasterVolume)
    VolumeSliderRow("ENGINE & EXHAUST SFX", audio.engineSfxVolume, viewModel::updateEngineVolume)
    VolumeSliderRow("STADIUM CROWD", audio.crowdAmbienceVolume, viewModel::updateCrowdVolume)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("HAPTIC FEEDBACK", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Text("Impact & jump landing rumble preference", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Switch(
            checked = audio.hapticsEnabled,
            onCheckedChange = viewModel::toggleHaptics,
            colors = SwitchDefaults.colors(
                checkedThumbColor = ObsidianBg,
                checkedTrackColor = ElectricBlue
            ),
            modifier = Modifier.testTag("audio_haptics_switch")
        )
    }
}

@Composable
private fun ControlsSectionPane(state: SettingsUiState, viewModel: SettingsViewModel) {
    Text(
        text = "CONTROLS LAYOUT",
        style = MaterialTheme.typography.titleLarge,
        color = TextPrimary
    )
    Text(
        text = "Preferred steering profile stored in SaveSystem for upcoming gameplay input.",
        style = MaterialTheme.typography.bodySmall,
        color = TextSecondary
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ControlLayoutOption.entries.forEach { option ->
            SelectableOptionCard(
                title = option.displayName,
                subtitle = when (option) {
                    ControlLayoutOption.TOUCH_PEDALS -> "Left/Right steering pads + gas/brake pedals"
                    ControlLayoutOption.STEERING_WHEEL -> "On-screen rotary wheel + boost trigger"
                    ControlLayoutOption.TILT_STEER -> "Accelerometer steering + thumb pedals"
                },
                selected = state.saveSnapshot.controlLayout == option,
                accentColor = ChampionshipYellow,
                onClick = { viewModel.selectControlLayout(option) },
                testTag = "control_option_${option.name.lowercase()}"
            )
        }
    }
}

@Composable
private fun CameraSectionPane(state: SettingsUiState, viewModel: SettingsViewModel) {
    Text(
        text = "CAMERA PRESET",
        style = MaterialTheme.typography.titleLarge,
        color = TextPrimary
    )
    Text(
        text = "Default viewpoint configuration for future 3D chase camera rigs.",
        style = MaterialTheme.typography.bodySmall,
        color = TextSecondary
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        CameraPresetOption.entries.forEach { option ->
            SelectableOptionCard(
                title = option.displayName,
                subtitle = when (option) {
                    CameraPresetOption.CHASE_NEAR -> "Low aggressive behind-truck perspective"
                    CameraPresetOption.CHASE_FAR -> "Wide stadium sightlines for big jumps"
                    CameraPresetOption.HOOD_CAM -> "Direct bumper-mounted speed view"
                    CameraPresetOption.STADIUM_DYNAMIC -> "Adaptive broadcast angles on ramps"
                },
                selected = state.saveSnapshot.cameraPreset == option,
                accentColor = ElectricBlue,
                onClick = { viewModel.selectCameraPreset(option) },
                testTag = "camera_option_${option.name.lowercase()}"
            )
        }
    }
}

@Composable
private fun LanguageSectionPane(state: SettingsUiState, viewModel: SettingsViewModel) {
    Text(
        text = "LANGUAGE PREFERENCE",
        style = MaterialTheme.typography.titleLarge,
        color = TextPrimary
    )
    Text(
        text = "UI locale selection prepared for localization packs in a future milestone.",
        style = MaterialTheme.typography.bodySmall,
        color = TextSecondary
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            LanguageOption.entries.take(2).forEach { option ->
                SelectableOptionCard(
                    title = "${option.displayName} (${option.code})",
                    subtitle = if (option == LanguageOption.ENGLISH) "Active Day 1 strings" else "Pack pending",
                    selected = state.saveSnapshot.language == option,
                    accentColor = IgnitionOrange,
                    onClick = { viewModel.selectLanguage(option) },
                    testTag = "language_option_${option.code.lowercase()}"
                )
            }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            LanguageOption.entries.drop(2).forEach { option ->
                SelectableOptionCard(
                    title = "${option.displayName} (${option.code})",
                    subtitle = "Pack pending",
                    selected = state.saveSnapshot.language == option,
                    accentColor = IgnitionOrange,
                    onClick = { viewModel.selectLanguage(option) },
                    testTag = "language_option_${option.code.lowercase()}"
                )
            }
        }
    }
}

@Composable
private fun ReadOnlySpecRow(label: String, value: String, valueColor: Color) {
    val shape = CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(GunmetalPanel.copy(alpha = 0.65f))
            .border(1.dp, SteelBorder.copy(alpha = 0.7f), shape)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Text(text = value, style = MaterialTheme.typography.labelLarge, color = valueColor)
    }
}

@Composable
private fun VolumeSliderRow(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Text(
                text = "${(value * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium,
                color = ElectricBlue
            )
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            colors = SliderDefaults.colors(
                thumbColor = ChampionshipYellow,
                activeTrackColor = ElectricBlue,
                inactiveTrackColor = SteelBorder
            )
        )
    }
}

@Composable
private fun SelectableOptionCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    val shape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .clip(shape)
            .background(
                if (selected) accentColor.copy(alpha = 0.18f) else GunmetalPanel.copy(alpha = 0.75f)
            )
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) accentColor else SteelBorder,
                shape = shape
            )
            .clickable(role = Role.RadioButton, onClick = onClick)
            .testTag(testTag)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Spacer(modifier = Modifier.height(1.dp))
        StatusPill(
            text = if (selected) "SELECTED" else "SELECT",
            color = if (selected) accentColor else TextSecondary
        )
    }
}
