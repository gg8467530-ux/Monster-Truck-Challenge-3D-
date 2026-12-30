package com.example.core.design

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BlazeOrange
import com.example.ui.theme.BrushedSlate
import com.example.ui.theme.ChampionshipYellow
import com.example.ui.theme.DeepCobalt
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElevatedChrome
import com.example.ui.theme.EmberDark
import com.example.ui.theme.GunmetalPanel
import com.example.ui.theme.IgnitionOrange
import com.example.ui.theme.MetallicHighlight
import com.example.ui.theme.MidnightSteel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PanelGlass
import com.example.ui.theme.SteelBorder
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

/**
 * Original vector racing crest emblem for MONSTER TRUCK CHALLENGE 3D.
 * Built with clean geometric steel shield, speed chevrons, and twin lightning accents.
 */
@Composable
fun MonsterTruckLogo(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp
) {
    val logoDescription = stringResource(R.string.cd_game_logo)
    Box(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = logoDescription },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height

            // Outer steel hex-shield path
            val outerShield = Path().apply {
                moveTo(w * 0.50f, h * 0.04f)
                lineTo(w * 0.92f, h * 0.22f)
                lineTo(w * 0.84f, h * 0.72f)
                lineTo(w * 0.50f, h * 0.96f)
                lineTo(w * 0.16f, h * 0.72f)
                lineTo(w * 0.08f, h * 0.22f)
                close()
            }

            // Shield metallic gradient fill
            drawPath(
                path = outerShield,
                brush = Brush.linearGradient(
                    colors = listOf(ElevatedChrome, MidnightSteel, ObsidianBg),
                    start = Offset(0f, 0f),
                    end = Offset(w, h)
                )
            )
            drawPath(
                path = outerShield,
                brush = Brush.linearGradient(
                    colors = listOf(ElectricBlue, MetallicHighlight, IgnitionOrange),
                    start = Offset(0f, 0f),
                    end = Offset(w, h)
                ),
                style = Stroke(width = w * 0.055f, join = StrokeJoin.Miter)
            )

            // Inner glowing trim
            val innerShield = Path().apply {
                moveTo(w * 0.50f, h * 0.13f)
                lineTo(w * 0.83f, h * 0.27f)
                lineTo(w * 0.76f, h * 0.67f)
                lineTo(w * 0.50f, h * 0.86f)
                lineTo(w * 0.24f, h * 0.67f)
                lineTo(w * 0.17f, h * 0.27f)
                close()
            }
            drawPath(
                path = innerShield,
                color = ObsidianBg
            )
            drawPath(
                path = innerShield,
                color = ElectricBlue.copy(alpha = 0.55f),
                style = Stroke(width = w * 0.02f)
            )

            // Oversized stylized left/right monster tire arcs
            val leftTire = Path().apply {
                moveTo(w * 0.25f, h * 0.58f)
                lineTo(w * 0.36f, h * 0.45f)
                lineTo(w * 0.43f, h * 0.58f)
                lineTo(w * 0.33f, h * 0.68f)
                close()
            }
            val rightTire = Path().apply {
                moveTo(w * 0.75f, h * 0.58f)
                lineTo(w * 0.64f, h * 0.45f)
                lineTo(w * 0.57f, h * 0.58f)
                lineTo(w * 0.67f, h * 0.68f)
                close()
            }
            drawPath(leftTire, color = GunmetalPanel)
            drawPath(leftTire, color = MetallicHighlight, style = Stroke(width = w * 0.022f))
            drawPath(rightTire, color = GunmetalPanel)
            drawPath(rightTire, color = MetallicHighlight, style = Stroke(width = w * 0.022f))

            // Central speed chevron (M / flame silhouette)
            val chevron = Path().apply {
                moveTo(w * 0.26f, h * 0.42f)
                lineTo(w * 0.38f, h * 0.28f)
                lineTo(w * 0.50f, h * 0.46f)
                lineTo(w * 0.62f, h * 0.28f)
                lineTo(w * 0.74f, h * 0.42f)
                lineTo(w * 0.62f, h * 0.56f)
                lineTo(w * 0.50f, h * 0.38f)
                lineTo(w * 0.38f, h * 0.56f)
                close()
            }
            drawPath(
                path = chevron,
                brush = Brush.verticalGradient(
                    colors = listOf(ChampionshipYellow, IgnitionOrange, EmberDark)
                )
            )

            // Bottom electric blue speed stripe
            drawLine(
                color = ElectricBlue,
                start = Offset(w * 0.34f, h * 0.74f),
                end = Offset(w * 0.66f, h * 0.74f),
                strokeWidth = w * 0.045f,
                cap = StrokeCap.Butt
            )
            // Center ignition dot
            drawCircle(
                color = ChampionshipYellow,
                radius = w * 0.045f,
                center = Offset(w * 0.50f, h * 0.63f)
            )
        }
    }
}

/**
 * Primary high-impact metallic action button (e.g., PLAY).
 */
@Composable
fun MetallicPrimaryButton(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    testTag: String = "primary_button"
) {
    val shape = CutCornerShape(topStart = 12.dp, bottomEnd = 12.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val bgBrush = if (pressed) {
        Brush.horizontalGradient(listOf(EmberDark, IgnitionOrange, EmberDark))
    } else {
        Brush.horizontalGradient(listOf(IgnitionOrange, BlazeOrange, ChampionshipYellow))
    }

    Box(
        modifier = modifier
            .heightIn(min = 52.dp)
            .clip(shape)
            .background(bgBrush)
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(
                    listOf(Color.White.copy(alpha = 0.85f), ChampionshipYellow, EmberDark)
                ),
                shape = shape
            )
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = Color.White),
                role = Role.Button,
                onClick = onClick
            )
            .testTag(testTag)
            .padding(horizontal = 18.dp, vertical = 10.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ObsidianBg,
                modifier = Modifier.size(22.dp)
            )
            Column(verticalArrangement = Arrangement.Center) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.8.sp
                    ),
                    color = ObsidianBg,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = ObsidianBg.copy(alpha = 0.78f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Secondary brushed-steel menu button with colored accent bar.
 */
@Composable
fun MetallicMenuButton(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    accentColor: Color = ElectricBlue,
    badge: String? = null,
    selected: Boolean = false,
    testTag: String = "menu_button"
) {
    val shape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val surfaceBrush = when {
        selected -> Brush.horizontalGradient(
            listOf(accentColor.copy(alpha = 0.28f), GunmetalPanel.copy(alpha = 0.94f))
        )
        pressed -> Brush.horizontalGradient(
            listOf(ElevatedChrome, BrushedSlate)
        )
        else -> Brush.horizontalGradient(
            listOf(GunmetalPanel.copy(alpha = 0.88f), MidnightSteel.copy(alpha = 0.82f))
        )
    }

    val borderColor = when {
        selected -> accentColor
        pressed -> accentColor.copy(alpha = 0.85f)
        else -> SteelBorder.copy(alpha = 0.85f)
    }

    Box(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(shape)
            .background(surfaceBrush)
            .border(width = if (selected) 1.5.dp else 1.dp, color = borderColor, shape = shape)
            .drawBehind {
                // Crisp vertical racing stripe on left edge
                drawRect(
                    color = accentColor,
                    topLeft = Offset.Zero,
                    size = androidx.compose.ui.geometry.Size(4.dp.toPx(), size.height)
                )
            }
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = accentColor),
                role = Role.Button,
                onClick = onClick
            )
            .testTag(testTag)
            .padding(start = 14.dp, end = 10.dp, top = 8.dp, bottom = 8.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) accentColor else TextPrimary.copy(alpha = 0.92f),
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )
            if (badge != null) {
                Spacer(modifier = Modifier.weight(1f, fill = true))
                StatusPill(text = badge, color = accentColor)
            }
        }
    }
}

/**
 * Compact metallic pill badge for milestone days, status indicators, and telemetry tags.
 */
@Composable
fun StatusPill(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    val shape = CutCornerShape(topStart = 4.dp, bottomEnd = 4.dp)
    Box(
        modifier = modifier
            .clip(shape)
            .background(color.copy(alpha = 0.16f))
            .border(1.dp, color.copy(alpha = 0.65f), shape)
            .padding(horizontal = 6.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            maxLines = 1,
            softWrap = false
        )
    }
}

/**
 * Brushed steel translucent container panel.
 */
@Composable
fun MetallicPanel(
    modifier: Modifier = Modifier,
    accentBorder: Color = SteelBorder,
    content: @Composable () -> Unit
) {
    val shape = CutCornerShape(topStart = 12.dp, bottomEnd = 12.dp)
    Surface(
        modifier = modifier,
        shape = shape,
        color = PanelGlass,
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                listOf(accentBorder, SteelBorder.copy(alpha = 0.45f), accentBorder.copy(alpha = 0.55f))
            )
        )
    ) {
        content()
    }
}

/**
 * Shared top navigation bar for secondary landscape screens.
 */
@Composable
fun ArenaTopBar(
    title: String,
    subtitle: String,
    accentColor: Color,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null
) {
    val backShape = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .heightIn(min = 48.dp)
                .clip(backShape)
                .background(GunmetalPanel.copy(alpha = 0.9f))
                .border(1.dp, accentColor.copy(alpha = 0.65f), backShape)
                .clickable(role = Role.Button, onClick = onBack)
                .testTag("back_button")
                .padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.back_to_menu),
                    tint = accentColor,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.back_to_menu),
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.displaySmall,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = accentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (trailing != null) {
            trailing()
        } else {
            MonsterTruckLogo(size = 40.dp)
        }
    }
}

/**
 * Ambient diagonal racing grid and lighting overlay drawn with Canvas (no flat solid boxes).
 */
@Composable
fun AtmosphericLightOverlay(
    modifier: Modifier = Modifier,
    leftTint: Color = IgnitionOrange,
    rightTint: Color = ElectricBlue
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        // Subtle radial glow left (orange)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(leftTint.copy(alpha = 0.16f), Color.Transparent),
                center = Offset(size.width * 0.15f, size.height * 0.85f),
                radius = size.width * 0.45f
            )
        )
        // Subtle radial glow right (electric blue)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(rightTint.copy(alpha = 0.16f), Color.Transparent),
                center = Offset(size.width * 0.88f, size.height * 0.25f),
                radius = size.width * 0.42f
            )
        )
        // Very subtle diagonal speed lines near top-right corner
        val lineColor = MetallicHighlight.copy(alpha = 0.08f)
        for (i in 0..5) {
            val startX = size.width * (0.65f + i * 0.07f)
            drawLine(
                color = lineColor,
                start = Offset(startX, 0f),
                end = Offset(startX - size.height * 0.45f, size.height),
                strokeWidth = 1.5.dp.toPx()
            )
        }
        // Fine bottom metallic trim bar
        drawRect(
            brush = Brush.horizontalGradient(
                colors = listOf(leftTint.copy(alpha = 0.7f), ChampionshipYellow.copy(alpha = 0.5f), rightTint.copy(alpha = 0.7f))
            ),
            topLeft = Offset(0f, size.height - 2.dp.toPx()),
            size = androidx.compose.ui.geometry.Size(size.width, 2.dp.toPx())
        )
    }
}

/**
 * Clean key-value metric row used in Garage and placeholder architecture cards.
 */
@Composable
fun SpecMeterBar(
    label: String,
    value: Float,
    color: Color,
    modifier: Modifier = Modifier
) {
    val clamped = value.coerceIn(0f, 1f)
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
            Text(
                text = "${(clamped * 100).toInt()}",
                style = MaterialTheme.typography.labelMedium,
                color = color
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CutCornerShape(2.dp))
                .background(ObsidianBg.copy(alpha = 0.8f))
                .border(0.5.dp, SteelBorder, CutCornerShape(2.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clamped)
                    .height(6.dp)
                    .background(
                        Brush.horizontalGradient(listOf(DeepCobalt.takeIf { color == ElectricBlue } ?: EmberDark, color))
                    )
            )
        }
    }
}
