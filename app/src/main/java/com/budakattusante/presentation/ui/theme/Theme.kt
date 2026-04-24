package com.budakattusante.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Tribal Earthy Palette ──────────────────────────────────────────────────
val ForestGreen       = Color(0xFF2D6A4F)
val ForestGreenLight  = Color(0xFF40916C)
val ForestGreenDark   = Color(0xFF1B4332)
val BambooGold        = Color(0xFFD4A017)
val HoneyAmber        = Color(0xFFE07B39)
val EarthBrown        = Color(0xFF6B3A2A)
val EarthBrownLight   = Color(0xFF9C6B4A)
val CreamWhite        = Color(0xFFF5F0E8)
val DryLeaf           = Color(0xFFB7A99A)
val NightSoil         = Color(0xFF1A120B)
val MossGreen         = Color(0xFF74C69D)
val TerracottaRed     = Color(0xFFC1440E)
val SunsetOrange      = Color(0xFFF4A261)
val ParchmentBg       = Color(0xFFFDF6EC)
val ShadowBrown       = Color(0xFF3D1F10)

private val LightColorScheme = lightColorScheme(
    primary          = ForestGreen,
    onPrimary        = CreamWhite,
    primaryContainer = ForestGreenLight,
    onPrimaryContainer = NightSoil,
    secondary        = BambooGold,
    onSecondary      = NightSoil,
    secondaryContainer = Color(0xFFFFF3C4),
    onSecondaryContainer = ShadowBrown,
    tertiary         = HoneyAmber,
    onTertiary       = CreamWhite,
    background       = ParchmentBg,
    onBackground     = NightSoil,
    surface          = CreamWhite,
    onSurface        = NightSoil,
    surfaceVariant   = Color(0xFFEDE0D4),
    onSurfaceVariant = EarthBrown,
    error            = TerracottaRed,
    onError          = CreamWhite,
    outline          = DryLeaf,
)

private val DarkColorScheme = darkColorScheme(
    primary          = MossGreen,
    onPrimary        = ForestGreenDark,
    primaryContainer = ForestGreenDark,
    onPrimaryContainer = MossGreen,
    secondary        = BambooGold,
    onSecondary      = NightSoil,
    secondaryContainer = Color(0xFF3D2E00),
    onSecondaryContainer = BambooGold,
    tertiary         = SunsetOrange,
    onTertiary       = NightSoil,
    background       = NightSoil,
    onBackground     = CreamWhite,
    surface          = Color(0xFF2A1A0E),
    onSurface        = CreamWhite,
    surfaceVariant   = Color(0xFF3D2B1F),
    onSurfaceVariant = DryLeaf,
    error            = SunsetOrange,
    onError          = NightSoil,
    outline          = EarthBrownLight,
)

@Composable
fun BudakattuSanteTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = BudakattuTypography,
        content     = content
    )
}
