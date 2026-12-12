
package com.example.tikeo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// fonction permettant de definir les couleurs utilisees par les composant de notre application
private val TukeoColorScheme = lightColorScheme(
    primary = Primary,
    secondary = PrimaryDark,
    background = AppBackground,
    surface = SurfaceWhite,
    error = Error
)

@Composable
fun TikeoTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TukeoColorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
