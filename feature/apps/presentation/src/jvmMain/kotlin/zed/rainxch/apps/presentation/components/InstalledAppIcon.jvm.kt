package zed.rainxch.apps.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import zed.rainxch.core.presentation.components.BrotherhoodAppLogo

@Composable
actual fun InstalledAppIcon(
    packageName: String,
    appName: String,
    modifier: Modifier,
    apkFilePath: String?,
) {
    BrotherhoodAppLogo(
        modifier = modifier,
        contentDescription = appName,
    )
}
