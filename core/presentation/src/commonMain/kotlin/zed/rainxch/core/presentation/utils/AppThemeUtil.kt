package zed.rainxch.core.presentation.utils

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.stringResource
import zed.rainxch.core.domain.model.AppTheme
import zed.rainxch.core.presentation.theme.brotherhoodDark
import zed.rainxch.core.presentation.theme.brotherhoodLight
import zed.rainxch.githubstore.core.presentation.res.*

val AppTheme.lightScheme: ColorScheme
    get() = brotherhoodLight

val AppTheme.darkScheme: ColorScheme
    get() = brotherhoodDark

val AppTheme.primaryColor: Color
    get() = Color(0xFFC41E1E)

val AppTheme.displayName: String
    @Composable
    get() = stringResource(Res.string.theme_brotherhood)
