package zed.rainxch.core.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.painter.Painter
import org.jetbrains.compose.resources.painterResource
import zed.rainxch.githubstore.core.presentation.res.Res
import zed.rainxch.githubstore.core.presentation.res.app_icon_dark
import zed.rainxch.githubstore.core.presentation.res.app_icon_light

@Composable
fun rememberBrotherhoodAppIconPainter(): Painter {
    val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.45f
    return if (isDarkTheme) {
        painterResource(Res.drawable.app_icon_dark)
    } else {
        painterResource(Res.drawable.app_icon_light)
    }
}
