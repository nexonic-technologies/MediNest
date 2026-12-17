package com.medinest.professional.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** Brand palette (spec Part 4). Screens must never reference these directly; use theme tokens. */
internal object BrandPalette {
    val Navy = Color(0xFF101C2C)
    val Teal = Color(0xFF17A89A)
    val Mint = Color(0xFFD9F4EB)
    val Background = Color(0xFFF7F9FC)
    val MutedGray = Color(0xFF82909F)
    val Coral = Color(0xFFFF806F)

    val NavyDeep = Color(0xFF0B131E)
    val NavySurface = Color(0xFF16263A)
    val NavySurfaceHigh = Color(0xFF1E324A)
    val TealDark = Color(0xFF0F7F74)
    val TealLight = Color(0xFF5FD3C5)
    val White = Color(0xFFFFFFFF)

    // MediNest Professional identity: Ocean Blue x Green Mint x Rose Pink on Deep Navy glass.
    // 2026 redesign: teal and navy, mint highlights, violet reserved for AI. Names kept so call sites don't change.
    val OceanBlue = Color(0xFF2B7FE0)
    val OceanBlueDeep = Color(0xFF1F66C2)
    val GreenMint = Color(0xFF2DD4BF)
    val GreenMintDeep = Color(0xFF0E7C86)
    val RosePink = Color(0xFF8B5CF6)
    val RosePinkDeep = Color(0xFF6D3FE0)
    val DeepNavy = Color(0xFF14315A)
    val DeepNavy2 = Color(0xFF0B1B2F)
    val Ink = Color(0xFF07111F)
    val SoftGlass = Color(0xFF16263A)
    val CloudWhite = Color(0xFFF8FAFC)
    val MutedText = Color(0xFF94A3B8)
    val WarningAmber = Color(0xFFF59E0B)
    val DangerRed = Color(0xFFEF4444)
    val BorderGlass = Color(0x24FFFFFF)

    // Clinical Calm (Dec 2026): flat neutral surfaces, one deep teal accent, a quiet indigo for AI.
    val CalmTeal = Color(0xFF0B6B63)
    val CalmTealContainer = Color(0xFFE6F2F0)
    val CalmTealNight = Color(0xFF0F4F49)
    val CalmIndigo = Color(0xFF4C5BA8)
    val CalmInk = Color(0xFF14181F)
    val CalmInk2 = Color(0xFF5B6472)
    val CalmGround = Color(0xFFF5F6F8)
    val CalmBorder = Color(0xFFE3E6EA)
    val NightGround = Color(0xFF0F1216)
    val NightSurface = Color(0xFF161A20)
    val NightBorder = Color(0xFF2A3139)
}

/**
 * Semantic and style tokens that Material 3's ColorScheme does not cover.
 * Clinical status colors are always paired with an icon or text, never color alone.
 */
@Immutable
data class MediNestExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val critical: Color,
    val onCritical: Color,
    val criticalContainer: Color,
    val aiGenerated: Color,
    val aiGeneratedContainer: Color,
    val heroStart: Color,
    val heroEnd: Color,
    val iconChipBlue: Color,
    val iconChipOrange: Color,
    val iconChipGreen: Color,
    val iconChipPurple: Color,
    val glassFill: Color,
    val glassBorder: Color,
    val neuShadowDark: Color,
    val neuShadowLight: Color,
    val brutalBorder: Color,
    val brutalShadow: Color,
    val gradientStart: Color,
    val gradientEnd: Color,
    /** Soft ambient shadow under glass sheets. */
    val glassShadow: Color,
)

internal val LightExtendedColors = MediNestExtendedColors(
    // Clinical Calm: status colours are deep enough to read as text on white and on their own container.
    success = Color(0xFF067647),
    onSuccess = BrandPalette.White,
    successContainer = Color(0xFFECFDF3),
    warning = Color(0xFFB54708),
    onWarning = BrandPalette.White,
    warningContainer = Color(0xFFFFFAEB),
    info = Color(0xFF175CD3),
    onInfo = BrandPalette.White,
    infoContainer = Color(0xFFEFF8FF),
    critical = Color(0xFFB42318),
    onCritical = BrandPalette.White,
    criticalContainer = Color(0xFFFEF3F2),
    aiGenerated = BrandPalette.CalmIndigo,
    aiGeneratedContainer = Color(0xFFEEF0F8),
    heroStart = BrandPalette.CalmTeal,
    heroEnd = BrandPalette.CalmTeal,
    // Category tints for stat cards and chart series: muted, so no single card shouts.
    iconChipBlue = Color(0xFF3E5C8A),
    iconChipOrange = Color(0xFF9A5B13),
    iconChipGreen = BrandPalette.CalmTeal,
    iconChipPurple = BrandPalette.CalmIndigo,
    // The old glass, neumorphic and brutalist tokens now resolve to one flat surface with a hairline border.
    glassFill = BrandPalette.White,
    glassBorder = BrandPalette.CalmBorder,
    neuShadowDark = Color.Transparent,
    neuShadowLight = Color.Transparent,
    brutalBorder = BrandPalette.CalmBorder,
    brutalShadow = Color.Transparent,
    gradientStart = BrandPalette.CalmGround,
    gradientEnd = BrandPalette.CalmGround,
    glassShadow = BrandPalette.CalmInk.copy(alpha = 0.06f),
)

internal val DarkExtendedColors = MediNestExtendedColors(
    success = Color(0xFF47CD89),
    onSuccess = Color(0xFF052E1C),
    successContainer = Color(0xFF0E2A1F),
    warning = Color(0xFFFDB022),
    onWarning = Color(0xFF3A2204),
    warningContainer = Color(0xFF33240A),
    info = Color(0xFF84ADFF),
    onInfo = Color(0xFF0B2150),
    infoContainer = Color(0xFF14243F),
    critical = Color(0xFFF97066),
    onCritical = Color(0xFF3A0B07),
    criticalContainer = Color(0xFF3A1715),
    aiGenerated = Color(0xFFA9B3F0),
    aiGeneratedContainer = Color(0xFF262B4A),
    heroStart = BrandPalette.CalmTealNight,
    heroEnd = BrandPalette.CalmTealNight,
    iconChipBlue = Color(0xFF8FA9D6),
    iconChipOrange = Color(0xFFE0A45C),
    iconChipGreen = Color(0xFF5CC2B5),
    iconChipPurple = Color(0xFFA9B3F0),
    glassFill = BrandPalette.NightSurface,
    glassBorder = BrandPalette.NightBorder,
    neuShadowDark = Color.Transparent,
    neuShadowLight = Color.Transparent,
    brutalBorder = BrandPalette.NightBorder,
    brutalShadow = Color.Transparent,
    gradientStart = BrandPalette.NightGround,
    gradientEnd = BrandPalette.NightGround,
    glassShadow = Color(0xFF000000).copy(alpha = 0.30f),
)

val LocalMediNestColors = staticCompositionLocalOf { LightExtendedColors }

/** One accent palette: primary for light and dark schemes plus the hero gradient. */
internal data class AccentPalette(
    val primaryLight: Color, val containerLight: Color, val primaryDark: Color, val containerDark: Color,
    val heroStart: Color, val heroEnd: Color, val heroStartDark: Color, val heroEndDark: Color,
)

/**
 * Clinical Calm uses one accent. The stored [com.medinest.professional.core.model.AccentTheme] setting is kept so
 * saved preferences still load, but every value now resolves to the same deep teal.
 */
@Suppress("UNUSED_PARAMETER")
internal fun accentPalette(a: com.medinest.professional.core.model.AccentTheme): AccentPalette = CalmAccent

private val CalmAccent = AccentPalette(
    primaryLight = BrandPalette.CalmTeal, containerLight = BrandPalette.CalmTealContainer,
    primaryDark = Color(0xFF5CC2B5), containerDark = Color(0xFF12403B),
    heroStart = BrandPalette.CalmTeal, heroEnd = BrandPalette.CalmTeal,
    heroStartDark = BrandPalette.CalmTealNight, heroEndDark = BrandPalette.CalmTealNight,
)


/**
 * Former brand gradients. Clinical Calm draws flat colour, so each list now holds one colour twice: every existing
 * `Brush.linearGradient(BrandGradients.X)` call paints a solid fill without changing its call site.
 */
object BrandGradients {
    /** Primary actions: solid deep teal. */
    val Primary = listOf(BrandPalette.CalmTeal, BrandPalette.CalmTeal)
    /** Hero cards: solid deep teal. */
    val Hero = listOf(BrandPalette.CalmTeal, BrandPalette.CalmTeal)
    val Accent = listOf(BrandPalette.CalmTeal, BrandPalette.CalmTeal)
    val Background = listOf(BrandPalette.CalmInk, BrandPalette.CalmInk)
    /** The AI assistant: quiet indigo, not a glow. */
    val AiGlow = listOf(BrandPalette.CalmIndigo, BrandPalette.CalmIndigo)
    /** Logo mark. */
    val Mark = listOf(BrandPalette.CalmTeal, BrandPalette.CalmTeal)
}
