package com.medinest.professional.core.designsystem.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.medinest.professional.core.designsystem.theme.BrandGradients
import com.medinest.professional.core.designsystem.theme.MediNestTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

/**
 * Hero colour presets. Clinical Calm uses one accent across the app, so every tone resolves to the same solid deep
 * teal; the names are kept so call sites do not change.
 */
object HeroTones {
    val Teal = BrandGradients.Hero
    val Ocean = BrandGradients.Hero
    val Violet = BrandGradients.Hero
    val Sunrise = BrandGradients.Hero
    val Rose = BrandGradients.Hero
}

/**
 * Header for a screen on a solid accent surface: title, optional subtitle, an icon badge and an optional trailing
 * action. No gradient, moving shapes or sheen.
 */
@Composable
fun PageHero(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    tone: List<Color> = HeroTones.Teal,
    trailing: (@Composable RowScope.() -> Unit)? = null,
    content: (@Composable ColumnScope.() -> Unit)? = null,
) {
    Column(
        modifier.heroSurface(tone)
            .padding(20.dp),
    ) {
        CompositionLocalProvider(LocalContentColor provides Color.White) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Box(
                    Modifier.size(44.dp).background(Color.White.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center,
                ) { Icon(icon, null, tint = Color.White, modifier = Modifier.size(26.dp)) }
                Column(Modifier.weight(1f)) {
                    Text(title, style = MediNestTheme.clinicalType.pageTitle, color = Color.White, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.semantics { heading() })
                    subtitle?.let { Text(it, style = MediNestTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.85f), maxLines = 2, overflow = TextOverflow.Ellipsis) }
                }
                trailing?.invoke(this)
            }
            content?.let { Column(Modifier.padding(top = 14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { it() } }
        }
    }
}

/**
 * The hero surface used by [PageHero] and custom headers: one solid colour (the first of [tone]) with 16dp corners.
 * No shadow, drifting discs, sheen, lit edge or entrance animation.
 */
@Composable
fun Modifier.heroSurface(tone: List<Color> = HeroTones.Teal, shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(16.dp)): Modifier =
    this
        .fillMaxWidth()
        .clip(shape)
        .background(tone.first())

/** Small frosted button for use on a [PageHero] (white text on translucent glass). */
@Composable
fun HeroButton(text: String, onClick: () -> Unit, icon: ImageVector? = null) {
    val interaction = remember { MutableInteractionSource() }
    Row(
        Modifier.pressScale(interaction).clip(CircleShape)
            .background(Color.White.copy(alpha = 0.22f)).border(1.dp, Color.White.copy(alpha = 0.5f), CircleShape)
            .clickable(interaction, androidx.compose.material3.ripple(), role = Role.Button, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        icon?.let { Icon(it, null, tint = Color.White, modifier = Modifier.size(18.dp)) }
        Text(text, style = MediNestTheme.typography.labelLarge, color = Color.White)
    }
}

/** Frosted stat on a hero: value over label. */
@Composable
fun HeroStat(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier.clip(RoundedCornerShape(16.dp)).background(Color.White.copy(alpha = 0.16f))
            .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(16.dp)).padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        AnimatedCount(value, MediNestTheme.typography.titleMedium, color = Color.White)
        Text(label, style = MediNestTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.85f), maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

/**
 * Horizontal strip of days (two weeks either side of [selected]). The selected day sits on a gradient pill that
 * pops in with a spring; today is marked with a dot. The strip keeps the selected day in view.
 */
@Composable
fun DateStrip(selected: LocalDate, today: LocalDate, onSelect: (LocalDate) -> Unit, modifier: Modifier = Modifier) {
    val reduced = MediNestTheme.reducedMotion
    val days = remember(selected) { (-14..14).map { selected.plusDays(it.toLong()) } }
    val state = rememberLazyListState(initialFirstVisibleItemIndex = 11)
    LaunchedEffect(selected) { state.scrollToItem(11) }
    LazyRow(modifier.fillMaxWidth(), state = state, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        itemsIndexed(days, key = { _, d -> d.toEpochDay() }) { _, d ->
            val on = d == selected
            val pop by animateFloatAsState(if (on && !reduced) 1.06f else 1f, if (reduced) tween(0) else spring(0.45f, Spring.StiffnessMediumLow), label = "dayPop")
            val interaction = remember { MutableInteractionSource() }
            val shape = RoundedCornerShape(12.dp)
            Column(
                Modifier.width(54.dp).graphicsLayer { scaleX = pop; scaleY = pop }.pressScale(interaction)
                    .then(
                        if (on) Modifier.clip(shape).background(MediNestTheme.scheme.primary)
                        else Modifier.glass(shape),
                    )
                    .clickable(interaction, androidx.compose.material3.ripple(), role = Role.Tab) { onSelect(d) }
                    .semantics { this.selected = on }
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                val fg = if (on) Color.White else MediNestTheme.scheme.onSurface
                Text(d.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()), style = MediNestTheme.typography.labelSmall, color = if (on) Color.White.copy(alpha = 0.85f) else MediNestTheme.scheme.onSurfaceVariant)
                Text(d.dayOfMonth.toString(), style = MediNestTheme.typography.titleMedium, color = fg)
                Box(Modifier.size(5.dp).background(if (d == today) (if (on) Color.White else MediNestTheme.scheme.primary) else Color.Transparent, CircleShape))
            }
        }
    }
}
