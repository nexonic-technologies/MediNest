package com.medinest.professional.core.designsystem.theme

import androidx.compose.ui.graphics.luminance
import android.provider.Settings
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import com.medinest.professional.core.model.ThemeMode

// Clinical Calm: a near-white ground, white cards with hairline borders, ink text and one deep teal accent.
private val LightScheme = lightColorScheme(
    primary = BrandPalette.CalmTeal,
    onPrimary = BrandPalette.White,
    primaryContainer = BrandPalette.CalmTealContainer,
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFF063F3A),
    secondary = androidx.compose.ui.graphics.Color(0xFF3D4654),
    onSecondary = BrandPalette.White,
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFFEDEFF2),
    onSecondaryContainer = BrandPalette.CalmInk,
    tertiary = BrandPalette.CalmIndigo,
    onTertiary = BrandPalette.White,
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFFEEF0F8),
    onTertiaryContainer = androidx.compose.ui.graphics.Color(0xFF252E66),
    background = BrandPalette.CalmGround,
    onBackground = BrandPalette.CalmInk,
    surface = BrandPalette.White,
    onSurface = BrandPalette.CalmInk,
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFFF0F2F4),
    onSurfaceVariant = BrandPalette.CalmInk2,
    surfaceContainerLowest = BrandPalette.White,
    surfaceContainerLow = androidx.compose.ui.graphics.Color(0xFFFAFBFC),
    surfaceContainer = androidx.compose.ui.graphics.Color(0xFFF2F4F6),
    surfaceContainerHigh = androidx.compose.ui.graphics.Color(0xFFECEEF1),
    surfaceContainerHighest = BrandPalette.CalmBorder,
    outline = androidx.compose.ui.graphics.Color(0xFF8A939F),
    outlineVariant = BrandPalette.CalmBorder,
    error = androidx.compose.ui.graphics.Color(0xFFB42318),
    onError = BrandPalette.White,
    errorContainer = androidx.compose.ui.graphics.Color(0xFFFEF3F2),
    onErrorContainer = androidx.compose.ui.graphics.Color(0xFF7A271A),
)

private val DarkScheme = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF5CC2B5),
    onPrimary = androidx.compose.ui.graphics.Color(0xFF00332E),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFF12403B),
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFFBFE9E2),
    secondary = androidx.compose.ui.graphics.Color(0xFFB4BDC8),
    onSecondary = androidx.compose.ui.graphics.Color(0xFF1C222A),
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFF262D35),
    onSecondaryContainer = androidx.compose.ui.graphics.Color(0xFFDDE2E8),
    tertiary = androidx.compose.ui.graphics.Color(0xFFA9B3F0),
    onTertiary = androidx.compose.ui.graphics.Color(0xFF1B2152),
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFF2C3260),
    onTertiaryContainer = androidx.compose.ui.graphics.Color(0xFFDDE1FA),
    background = BrandPalette.NightGround,
    onBackground = androidx.compose.ui.graphics.Color(0xFFE6E9ED),
    surface = BrandPalette.NightSurface,
    onSurface = androidx.compose.ui.graphics.Color(0xFFE6E9ED),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFF1E242B),
    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF9AA4B0),
    surfaceContainerLowest = androidx.compose.ui.graphics.Color(0xFF0B0E11),
    surfaceContainerLow = androidx.compose.ui.graphics.Color(0xFF13171C),
    surfaceContainer = androidx.compose.ui.graphics.Color(0xFF181D23),
    surfaceContainerHigh = androidx.compose.ui.graphics.Color(0xFF1E242B),
    surfaceContainerHighest = androidx.compose.ui.graphics.Color(0xFF252C34),
    outline = androidx.compose.ui.graphics.Color(0xFF5B6672),
    outlineVariant = BrandPalette.NightBorder,
    error = androidx.compose.ui.graphics.Color(0xFFF97066),
    onError = androidx.compose.ui.graphics.Color(0xFF3A0B07),
    errorContainer = androidx.compose.ui.graphics.Color(0xFF3A1715),
    onErrorContainer = androidx.compose.ui.graphics.Color(0xFFFECDCA),
)

/** True when the user disabled animations system-wide; motion must then be skipped (spec Part 21). */
val LocalReducedMotion = staticCompositionLocalOf { false }

@Composable
fun MediNestTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    accent: com.medinest.professional.core.model.AccentTheme = com.medinest.professional.core.model.AccentTheme.OCEAN,
    content: @Composable () -> Unit,
) {
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val context = LocalContext.current
    val reducedMotion = remember(context) {
        Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
    }
    CompositionLocalProvider(
        LocalMediNestColors provides accentPalette(accent).let { a ->
            if (dark) DarkExtendedColors.copy(heroStart = a.heroStartDark, heroEnd = a.heroEndDark)
            else LightExtendedColors.copy(heroStart = a.heroStart, heroEnd = a.heroEnd)
        },
        LocalClinicalTypography provides ClinicalTypography,
        LocalSpacing provides MediNestSpacing(),
        LocalDepth provides MediNestDepth(),
        LocalReducedMotion provides reducedMotion,
    ) {
        val a = accentPalette(accent)
        val scheme = if (dark) DarkScheme.copy(primary = a.primaryDark, primaryContainer = a.containerDark)
            else LightScheme.copy(primary = a.primaryLight, primaryContainer = a.containerLight)
        MaterialTheme(colorScheme = scheme, typography = MediNestTypography, shapes = MediNestShapes) {
            // Screens draw on the gradient background, not inside a Surface, so set the default text colour here.
            // Without this Text falls back to black, which made titles unreadable in the dark theme.
            CompositionLocalProvider(androidx.compose.material3.LocalContentColor provides scheme.onBackground, content = content)
        }
    }
}

/** Single access point for all design tokens: `MediNestTheme.colors.success`, etc. */
object MediNestTheme {
    val colors: MediNestExtendedColors
        @Composable @ReadOnlyComposable get() = LocalMediNestColors.current
    val scheme: ColorScheme
        @Composable @ReadOnlyComposable get() = MaterialTheme.colorScheme
    val typography: Typography
        @Composable @ReadOnlyComposable get() = MaterialTheme.typography
    val clinicalType: MediNestClinicalTypography
        @Composable @ReadOnlyComposable get() = LocalClinicalTypography.current
    val shapes: Shapes
        @Composable @ReadOnlyComposable get() = MaterialTheme.shapes
    val spacing: MediNestSpacing
        @Composable @ReadOnlyComposable get() = LocalSpacing.current
    val depth: MediNestDepth
        @Composable @ReadOnlyComposable get() = LocalDepth.current
    val reducedMotion: Boolean
        @Composable @ReadOnlyComposable get() = LocalReducedMotion.current
    val isDark: Boolean
        @Composable @ReadOnlyComposable get() = MaterialTheme.colorScheme.background.luminance() < 0.5f
}
