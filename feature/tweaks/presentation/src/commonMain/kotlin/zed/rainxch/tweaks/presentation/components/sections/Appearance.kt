package zed.rainxch.tweaks.presentation.components.sections

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import zed.rainxch.core.domain.getPlatform
import zed.rainxch.core.domain.model.FontTheme
import zed.rainxch.core.domain.model.Platform
import zed.rainxch.core.presentation.components.ExpressiveCard
import zed.rainxch.githubstore.core.presentation.res.*
import zed.rainxch.tweaks.presentation.TweaksAction
import zed.rainxch.tweaks.presentation.TweaksState
import zed.rainxch.tweaks.presentation.components.SectionHeader
import zed.rainxch.tweaks.presentation.components.ToggleSettingCard

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun LazyListScope.appearanceSection(
    state: TweaksState,
    onAction: (TweaksAction) -> Unit,
) {
    item {
        SectionHeader(
            text = stringResource(Res.string.section_appearance),
        )

        Spacer(Modifier.height(8.dp))

        ThemeSelectionCard(
            isDarkTheme = state.isDarkTheme,
            onDarkThemeChange = { isDarkTheme ->
                onAction(TweaksAction.OnDarkThemeChange(isDarkTheme))
            },
        )

        Spacer(Modifier.height(16.dp))

        if (state.isDarkTheme == true) {
            ToggleSettingCard(
                title = stringResource(Res.string.amoled_black_theme),
                description = stringResource(Res.string.amoled_black_description),
                checked = state.isAmoledThemeEnabled,
                onCheckedChange = { enabled ->
                    onAction(TweaksAction.OnAmoledThemeToggled(enabled))
                },
            )

            Spacer(Modifier.height(8.dp))
        }

        ToggleSettingCard(
            title = stringResource(Res.string.system_font),
            description = stringResource(Res.string.system_font_description),
            checked = state.selectedFontTheme == FontTheme.SYSTEM,
            onCheckedChange = { enabled ->
                onAction(
                    TweaksAction.OnFontThemeSelected(
                        if (enabled) {
                            FontTheme.SYSTEM
                        } else {
                            FontTheme.CUSTOM
                        },
                    ),
                )
            },
        )

        Spacer(Modifier.height(8.dp))

        if (getPlatform() != Platform.ANDROID) {
            ToggleSettingCard(
                title = stringResource(Res.string.scrollbar_option_title),
                description = stringResource(Res.string.scrollbar_option_description),
                checked = state.isScrollbarEnabled,
                onCheckedChange = { enabled ->
                    onAction(TweaksAction.OnScrollbarToggled(enabled))
                },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ThemeSelectionCard(
    isDarkTheme: Boolean?,
    onDarkThemeChange: (Boolean?) -> Unit,
) {
    ExpressiveCard {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ThemeModeOption(
                icon = Icons.Default.LightMode,
                label = stringResource(Res.string.theme_light),
                isSelected = isDarkTheme == false,
                onClick = { onDarkThemeChange(false) },
                modifier = Modifier.weight(1f),
            )

            ThemeModeOption(
                icon = Icons.Default.DarkMode,
                label = stringResource(Res.string.theme_dark),
                isSelected = isDarkTheme != false,
                onClick = { onDarkThemeChange(true) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ThemeModeOption(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.05f else 1f,
        animationSpec =
            spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMedium,
            ),
    )

    Column(
        modifier =
            modifier
                .scale(scale)
                .clip(RoundedCornerShape(24.dp))
                .background(
                    if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                ).clickable(onClick = onClick)
                .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint =
                if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
        )

        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color =
                if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
        )
    }
}

