package zed.rainxch.core.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class BrotherhoodGlowColors(
    val core: Color,
    val mid: Color,
    val halo: Color,
)

@Composable
fun rememberBrotherhoodGlowColors(): BrotherhoodGlowColors {
    val scheme = MaterialTheme.colorScheme
    val isDark = scheme.background.luminance() < 0.45f
    return remember(scheme.primary, scheme.tertiary, isDark) {
        val primary = scheme.primary
        if (isDark) {
            BrotherhoodGlowColors(
                core = primary.copy(alpha = 0.5f),
                mid = primary.copy(alpha = 0.2f),
                halo = primary.copy(alpha = 0.07f),
            )
        } else {
            BrotherhoodGlowColors(
                core = scheme.tertiary.copy(alpha = 0.4f),
                mid = primary.copy(alpha = 0.16f),
                halo = primary.copy(alpha = 0.06f),
            )
        }
    }
}

fun Modifier.brotherhoodIconGlow(
    colors: BrotherhoodGlowColors,
    radiusMultiplier: Float = 1f,
    intensity: Float = 1f,
): Modifier =
    drawBehind {
        val center = Offset(size.width / 2f, size.height / 2f)
        val baseRadius = size.minDimension * 0.52f * radiusMultiplier
        drawCircle(
            brush =
                Brush.radialGradient(
                    colors =
                        listOf(
                            colors.core.copy(alpha = colors.core.alpha * intensity),
                            colors.mid.copy(alpha = colors.mid.alpha * intensity),
                            colors.halo.copy(alpha = colors.halo.alpha * intensity),
                            Color.Transparent,
                        ),
                    center = center,
                    radius = baseRadius,
                ),
            radius = baseRadius,
            center = center,
        )
        drawCircle(
            brush =
                Brush.radialGradient(
                    colors =
                        listOf(
                            colors.mid.copy(alpha = colors.mid.alpha * 0.45f * intensity),
                            Color.Transparent,
                        ),
                    center = center,
                    radius = baseRadius * 1.4f,
                ),
            radius = baseRadius * 1.4f,
            center = center,
        )
    }

@Composable
fun BrotherhoodGlowingIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = Color.Unspecified,
    iconSize: Dp = 22.dp,
    glowPadding: Dp = 8.dp,
    emphasized: Boolean = false,
) {
    val colors = rememberBrotherhoodGlowColors()
    val transition = rememberInfiniteTransition(label = "brotherhood_icon_glow")
    val pulse by transition.animateFloat(
        initialValue = 0.82f,
        targetValue = 1f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse,
            ),
        label = "glow_pulse",
    )
    val intensity = if (emphasized) pulse else 0.75f
    val radiusMultiplier = if (emphasized) 1.2f else 0.95f

    Box(
        modifier =
            modifier
                .size(iconSize + glowPadding * 2)
                .brotherhoodIconGlow(
                    colors = colors,
                    radiusMultiplier = radiusMultiplier,
                    intensity = intensity,
                ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = contentDescription,
            modifier = Modifier.size(iconSize),
            tint = tint,
        )
    }
}
