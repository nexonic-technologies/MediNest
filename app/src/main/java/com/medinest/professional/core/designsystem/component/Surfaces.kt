package com.medinest.professional.core.designsystem.component

import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.medinest.professional.core.designsystem.theme.MediNestTheme

/**
 * MediNest's surface language (Clinical Calm): flat cards. Every card, panel, tile and bar is a solid surface with a
 * 1dp hairline border on a plain ground ([GradientBackground]). No translucency, sheen, gradient edge or shadow:
 * hierarchy comes from spacing, type and the border alone. The name is kept so every call site picks this up.
 */
@Composable
fun Modifier.glass(shape: Shape, elevated: Boolean = false): Modifier {
    val c = MediNestTheme.colors
    // [elevated] sheets (panels, headers) sit on the lowest container so they separate from tiles placed on them.
    val fill = if (elevated) MediNestTheme.scheme.surfaceContainerLowest else c.glassFill
    return this
        .clip(shape)
        .background(fill)
        .border(MediNestTheme.depth.glassBorder, c.glassBorder, shape)
}

/** Large glass sheet for headers, forms and grouped content. */
@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = MediNestTheme.shapes.large,
    contentPadding: Dp = MediNestTheme.spacing.lg,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier.appear().glass(shape, elevated = true).padding(contentPadding), content = content)
}

/**
 * Entrance used by cards and sheets: a short fade with a 6dp rise the first time it is shown. Kept deliberately
 * small so screens settle rather than assemble. Skipped with reduced motion.
 */
@Composable
fun Modifier.appear(): Modifier {
    if (MediNestTheme.reducedMotion) return this
    val p = remember { androidx.compose.animation.core.Animatable(0f) }
    androidx.compose.runtime.LaunchedEffect(Unit) { p.animateTo(1f, androidx.compose.animation.core.tween(180, easing = androidx.compose.animation.core.FastOutSlowInEasing)) }
    return this.graphicsLayer {
        alpha = p.value.coerceIn(0f, 1f)
        translationY = (1f - p.value) * 6.dp.toPx()
    }
}

/**
 * Flat tile for list rows, statistics and tappable cards. (Kept under its original name so every screen
 * picks up the flat style without call-site changes.)
 */
@Composable
fun NeuCard(
    modifier: Modifier = Modifier,
    shape: Shape = MediNestTheme.shapes.medium,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    Column(
        modifier
            .appear()
            .glass(shape, elevated = false)
            .then(if (onClick != null) Modifier.clickable(interaction, androidx.compose.material3.ripple(), role = Role.Button, onClick = onClick) else Modifier)
            .padding(MediNestTheme.spacing.lg),
        content = content,
    )
}

/** Alias that reads better in new code. */
@Composable
fun GlassCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) =
    NeuCard(modifier, onClick = onClick, content = content)

/**
 * The single most important action on a screen: a solid filled button with 10dp corners. No gradient, sheen,
 * border or coloured shadow; the ripple is the only press feedback.
 */
@Composable
fun BrutalButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = MediNestTheme.scheme.primary,
    contentColor: Color = MediNestTheme.scheme.onPrimary,
) {
    val shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
    val interaction = remember { MutableInteractionSource() }
    val body = if (enabled) containerColor else MediNestTheme.scheme.surfaceVariant
    Box(
        modifier
            .defaultMinSize(minHeight = MediNestTheme.spacing.minTouchTarget)
            .clip(shape)
            .background(body)
            .clickable(interaction, androidx.compose.material3.ripple(), enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 13.dp),
        contentAlignment = Alignment.Center,
    ) {
        CompositionLocalProvider(LocalContentColor provides if (enabled) contentColor else MediNestTheme.scheme.onSurfaceVariant) {
            Text(text, style = MediNestTheme.typography.labelLarge)
        }
    }
}

/**
 * The ground every screen sits on: one plain colour from the theme. (Kept under its original name; it no longer
 * draws a gradient or moving light fields.)
 */
@Composable
fun GradientBackground(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(modifier.background(MediNestTheme.colors.gradientStart), content = content)
}
