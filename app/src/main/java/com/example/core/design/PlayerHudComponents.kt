package com.example.core.design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.progress.PlayerProgressState
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.DeepCobalt
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PanelGlassStrong
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import java.text.NumberFormat
import java.util.Locale

/**
 * Shared compact Player Profile, Level, XP Progress Bar, and Coins HUD strip.
 * Used prominently on the Main Menu and sub-screens so currency & progression remain readable.
 */
@Composable
fun PlayerHudStrip(
    progress: PlayerProgressState,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "player_profile_hud_button"
) {
    val coinsText = NumberFormat.getNumberInstance(Locale.US).format(progress.coins)
    val shape = CutCornerShape(topStart = 9.dp, bottomEnd = 9.dp)
    val profileCd = stringResource(R.string.cd_player_profile)

    Row(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(shape)
            .background(PanelGlassStrong)
            .border(
                width = 1.dp,
                brush = Brush.horizontalGradient(
                    listOf(ElectricBlue.copy(alpha = 0.7f), SteelBorder, ChampionshipYellow.copy(alpha = 0.65f))
                ),
                shape = shape
            )
            .clickable(role = Role.Button, onClick = onProfileClick)
            .semantics { contentDescription = profileCd }
            .testTag(testTag)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.AccountCircle,
            contentDescription = null,
            tint = ElectricBlue,
            modifier = Modifier.size(26.dp)
        )

        // Name + Level + XP Bar
        Column(
            modifier = Modifier.width(126.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = progress.driverCallsign,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "LV ${progress.driverLevel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ElectricBlue
                )
            }
            // XP Progress Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CutCornerShape(2.dp))
                    .background(ObsidianBg)
                    .border(0.5.dp, SteelBorder, CutCornerShape(2.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress.xpProgress.coerceIn(0f, 1f))
                        .height(5.dp)
                        .background(Brush.horizontalGradient(listOf(DeepCobalt, ElectricBlue)))
                )
            }
            Text(
                text = "${progress.xpIntoCurrentLevel} / ${progress.xpPerLevel} XP",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                maxLines = 1
            )
        }

        // Divider line
        Box(
            modifier = Modifier
                .width(1.dp)
                .height(28.dp)
                .background(SteelBorder.copy(alpha = 0.7f))
        )

        // Coins Balance
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.MonetizationOn,
                contentDescription = stringResource(R.string.cd_coins_balance),
                tint = ChampionshipYellow,
                modifier = Modifier.size(18.dp)
            )
            Column {
                Text(
                    text = coinsText,
                    style = MaterialTheme.typography.labelLarge,
                    color = ChampionshipYellow,
                    maxLines = 1
                )
                Text(
                    text = "COINS",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Clean honest modal shown when a user taps a scheduled gameplay trigger (Start Driving,
 * Start Time Trial, Create/Join Room, Locked Mission) before the gameplay milestone is built.
 */
@Composable
fun MilestoneNoticeDialog(
    title: String,
    milestoneBadge: String,
    message: String,
    accentColor: Color = IgnitionOrange,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = GunmetalPanel,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        icon = {
            Icon(
                imageVector = Icons.Filled.Info,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(28.dp)
            )
        },
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
                StatusPill(text = milestoneBadge, color = accentColor)
            }
        },
        text = {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = accentColor,
                    contentColor = ObsidianBg
                ),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("milestone_dialog_ok_button")
            ) {
                Text("GOT IT", style = MaterialTheme.typography.labelLarge)
            }
        }
    )
}
