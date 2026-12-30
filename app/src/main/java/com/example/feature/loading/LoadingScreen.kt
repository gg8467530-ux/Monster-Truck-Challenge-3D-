package com.example.feature.loading

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.R
import com.example.core.design.AtmosphericLightOverlay
import com.example.core.design.MonsterTruckLogo
import com.example.core.design.StatusPill
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmberDark
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LoadingScreen(
    viewModel: LoadingViewModel,
    onLoadingFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val animatedProgress by animateFloatAsState(
        targetValue = state.progress,
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "loading_progress"
    )

    LaunchedEffect(state.isComplete) {
        if (state.isComplete) {
            onLoadingFinished()
        }
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_loading_banner_1798620609869)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .testTag("loading_screen")
    ) {
        // Full-bleed action key art background
        AsyncImage(
            model = R.drawable.img_loading_banner_1798620609869,
            contentDescription = stringResource(R.string.cd_loading_keyart),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Cinematic dark gradient scrim for crisp legibility
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ObsidianBg.copy(alpha = 0.72f),
                            ObsidianBg.copy(alpha = 0.36f),
                            ObsidianBg.copy(alpha = 0.88f),
                            ObsidianBg.copy(alpha = 0.96f)
                        )
                    )
                )
        )

        AtmosphericLightOverlay()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 28.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top bar: Milestone badge + Skip button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusPill(
                    text = "DAY 1 BUILD • v0.1.0",
                    color = ElectricBlue
                )

                val skipShape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
                Box(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(skipShape)
                        .background(GunmetalPanel.copy(alpha = 0.75f))
                        .border(1.dp, SteelBorder, skipShape)
                        .clickable(role = Role.Button, onClick = viewModel::skipLoading)
                        .testTag("loading_skip_button")
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.loading_skip),
                        style = MaterialTheme.typography.labelLarge,
                        color = TextSecondary
                    )
                }
            }

            // Center-bottom logo & title block
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                MonsterTruckLogo(size = 82.dp)
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(R.string.game_title_top),
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontSize = 30.sp,
                            letterSpacing = 2.4.sp
                        ),
                        color = TextPrimary
                    )
                    Text(
                        text = stringResource(R.string.game_title_bottom),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 36.sp,
                            letterSpacing = 2.8.sp,
                            fontWeight = FontWeight.Normal
                        ),
                        color = ChampionshipYellow
                    )
                }
            }

            // Bottom loading progress meter + status text
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(8.dp)
                                .height(8.dp)
                                .background(IgnitionOrange)
                        )
                        Text(
                            text = state.statusText.uppercase(),
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary,
                            modifier = Modifier.testTag("loading_status_text")
                        )
                    }
                    Text(
                        text = "${(animatedProgress * 100).toInt()}%",
                        style = MaterialTheme.typography.titleMedium,
                        color = ElectricBlue
                    )
                }

                // Metallic angled loading bar
                val barShape = CutCornerShape(topStart = 4.dp, bottomEnd = 4.dp)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(barShape)
                        .background(GunmetalPanel.copy(alpha = 0.85f))
                        .border(1.dp, SteelBorder, barShape)
                        .padding(2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedProgress.coerceIn(0.03f, 1f))
                            .fillMaxHeight()
                            .clip(barShape)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(EmberDark, IgnitionOrange, BlazeOrange, ChampionshipYellow, ElectricBlue)
                                )
                            )
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "LANDSCAPE ARENA INTERFACE • KOTLIN & JETPACK COMPOSE",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary.copy(alpha = 0.85f)
                )
            }
        }
    }
}
