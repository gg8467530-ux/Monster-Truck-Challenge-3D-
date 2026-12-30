package com.example.ui.theme

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val MonsterTruckDarkColorScheme = darkColorScheme(
    primary = IgnitionOrange,
    onPrimary = ObsidianBg,
    primaryContainer = EmberDark,
    onPrimaryContainer = TextPrimary,
    secondary = ChampionshipYellow,
    onSecondary = ObsidianBg,
    secondaryContainer = ColorTokens.YellowContainer,
    onSecondaryContainer = TextPrimary,
    tertiary = ElectricBlue,
    onTertiary = ObsidianBg,
    tertiaryContainer = DeepCobalt,
    onTertiaryContainer = TextPrimary,
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = MidnightSteel,
    onSurface = TextPrimary,
    surfaceVariant = GunmetalPanel,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = MidnightSteel,
    surfaceContainer = BrushedSlate,
    surfaceContainerHigh = GunmetalPanel,
    surfaceContainerHighest = ElevatedChrome,
    outline = SteelBorder,
    outlineVariant = ColorTokens.SubtleSteel,
    error = ErrorRed,
    onError = ObsidianBg
)

private object ColorTokens {
    val YellowContainer = androidx.compose.ui.graphics.Color(0xFF423200)
    val SubtleSteel = androidx.compose.ui.graphics.Color(0xFF232E3E)
}

val MonsterTruckShapes = Shapes(
    small = CutCornerShape(topStart = 6.dp, bottomEnd = 6.dp),
    medium = CutCornerShape(topStart = 10.dp, bottomEnd = 10.dp),
    large = CutCornerShape(topStart = 14.dp, bottomEnd = 14.dp)
)

@Composable
fun MonsterTruckTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MonsterTruckDarkColorScheme,
        typography = MonsterTruckTypography,
        shapes = MonsterTruckShapes,
        content = content
    )
}
