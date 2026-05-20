package zed.rainxch.core.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import zed.rainxch.githubstore.core.presentation.res.Res
import zed.rainxch.githubstore.core.presentation.res.app_icon_dark
import zed.rainxch.githubstore.core.presentation.res.app_icon_dark_shimmer
import zed.rainxch.githubstore.core.presentation.res.app_icon_light
import zed.rainxch.githubstore.core.presentation.res.app_icon_light_shimmer

@Composable
fun BrotherhoodAppLogo(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.45f
    val baseRes = if (isDarkTheme) Res.drawable.app_icon_dark else Res.drawable.app_icon_light
    val shimmerRes =
        if (isDarkTheme) Res.drawable.app_icon_dark_shimmer else Res.drawable.app_icon_light_shimmer
    val glowColors = rememberBrotherhoodGlowColors()

    val transition = rememberInfiniteTransition(label = "brotherhood_logo_shimmer")
    val shimmerAlpha by transition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.75f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse,
            ),
        label = "shimmer_alpha",
    )
    val glowIntensity = 0.65f + shimmerAlpha * 0.35f

    Box(
        modifier =
            modifier
                .padding(6.dp)
                .brotherhoodIconGlow(
                    colors = glowColors,
                    radiusMultiplier = 1.35f,
                    intensity = glowIntensity,
                ),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(baseRes),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit,
        )
        Image(
            painter = painterResource(shimmerRes),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit,
            alpha = shimmerAlpha,
        )
    }
}
