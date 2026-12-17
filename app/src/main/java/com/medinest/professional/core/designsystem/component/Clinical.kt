package com.medinest.professional.core.designsystem.component


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.medinest.professional.core.designsystem.theme.MediNestTheme

private val Pill = RoundedCornerShape(50)

/** Buttons are rounded rectangles in Clinical Calm, not pills. */
private val ButtonShape = RoundedCornerShape(10.dp)

/** [Ai] is the quiet indigo button reserved for MediNest Assist actions. */
enum class ButtonKind { Primary, Secondary, Critical, Ai }

/** Flat buttons: solid teal primary, outlined secondary, tinted critical, indigo for Assist. */
@Composable
fun MediNestButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    kind: ButtonKind = ButtonKind.Primary,
    enabled: Boolean = true,
    icon: ImageVector? = null,
) {
    val c = MediNestTheme.colors
    val scheme = MediNestTheme.scheme
    val (bg, fg) = when {
        !enabled -> Modifier.background(scheme.surfaceVariant, ButtonShape) to scheme.onSurfaceVariant
        kind == ButtonKind.Primary -> Modifier.background(scheme.primary, ButtonShape) to scheme.onPrimary
        kind == ButtonKind.Ai -> Modifier.background(scheme.tertiary, ButtonShape) to scheme.onTertiary
        kind == ButtonKind.Secondary -> Modifier.border(1.dp, scheme.outline, ButtonShape) to scheme.onSurface
        else -> Modifier.background(c.criticalContainer, ButtonShape) to c.critical
    }
    val interaction = androidx.compose.runtime.remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    Row(
        modifier
            .defaultMinSize(minHeight = MediNestTheme.spacing.minTouchTarget)
            .clip(ButtonShape)
            .then(bg)
            .clickable(interaction, androidx.compose.material3.ripple(), enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) Icon(icon, null, tint = fg, modifier = Modifier.size(18.dp))
        Text(text, style = MediNestTheme.typography.labelLarge, color = fg)
    }
}

enum class ClinicalStatus { Healthy, FollowUp, Critical, Info }

/** Status chip: color is always paired with an icon and text (never color alone). */
@Composable
fun StatusChip(label: String, status: ClinicalStatus, modifier: Modifier = Modifier) {
    val c = MediNestTheme.colors
    val (fg, bg, icon) = when (status) {
        ClinicalStatus.Healthy -> Triple(c.success, c.successContainer, Icons.Filled.CheckCircle)
        ClinicalStatus.FollowUp -> Triple(c.warning, c.warningContainer, Icons.Filled.Info)
        ClinicalStatus.Critical -> Triple(c.critical, c.criticalContainer, Icons.Filled.Warning)
        ClinicalStatus.Info -> Triple(c.info, c.infoContainer, Icons.Filled.Info)
    }
    Row(
        modifier.background(bg, Pill).border(1.dp, fg.copy(alpha = 0.35f), Pill).padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = fg, modifier = Modifier.size(16.dp))
        Text(label, style = MediNestTheme.typography.labelMedium, color = MediNestTheme.scheme.onSurface)
    }
}

/** Small rounded icon tile used on stat cards and quick actions. */
@Composable
fun IconBadge(icon: ImageVector, tint: Color, modifier: Modifier = Modifier, size: Int = 36) {
    Box(
        modifier.size(size.dp).background(tint.copy(alpha = 0.16f), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center,
    ) { Icon(icon, null, tint = tint, modifier = Modifier.size((size * 0.55f).dp)) }
}

/**
 * Statistic card from the reference: icon badge, large value, caption.
 * [value] must come from application calculations on local records; pass null when unavailable.
 */
@Composable
fun StatCard(label: String, value: String?, icon: ImageVector, tint: Color, modifier: Modifier = Modifier) {
    NeuCard(modifier) {
        // Centred: a small tinted icon tile, the counted value, then the caption. No coloured disc or glow.
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            IconBadge(icon, tint, size = 32)
            AnimatedCount(value, MediNestTheme.clinicalType.medicalValue, Modifier.padding(top = 8.dp), MediNestTheme.scheme.onSurface)
            Text(label, style = MediNestTheme.typography.bodySmall, color = MediNestTheme.scheme.onSurfaceVariant, maxLines = 1)
        }
    }
}

/** Solid accent block for the one headline of a screen (e.g. "Today's appointments"). Flat: no shadow or sheen. */
@Composable
fun HeroCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    val c = MediNestTheme.colors
    val shape = MediNestTheme.shapes.large
    Column(
        modifier
            .clip(shape)
            .background(c.heroStart)
            .padding(20.dp),
        content = content,
    )
}

@Composable
fun QuickAction(label: String, icon: ImageVector, tint: Color, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val interaction = androidx.compose.runtime.remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    Column(
        modifier
            .pressScale(interaction)
            .glass(MediNestTheme.shapes.medium)
            .clickable(interaction, androidx.compose.material3.ripple(), role = Role.Button, onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            Modifier.size(40.dp).background(tint.copy(alpha = 0.16f), CircleShape).border(1.dp, tint.copy(alpha = 0.28f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, null, tint = tint, modifier = Modifier.size(22.dp))
        }
        Text(label, style = MediNestTheme.typography.labelSmall, textAlign = TextAlign.Center, color = MediNestTheme.scheme.onSurface)
    }
}
