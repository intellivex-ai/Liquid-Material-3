package dev.liquidmaterial.material3

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.glass.LiquidGlassSurface

/** Migration-friendly Material 3 button wrapper preserving Material 3 semantics. */
@Composable
fun LiquidButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    config: LiquidGlassConfig = LiquidGlassConfig(),
    content: @Composable () -> Unit,
) {
    LiquidGlassSurface(modifier = modifier, config = config) {
        Button(
            onClick = onClick,
            enabled = enabled,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.88f)
            ),
            content = content,
        )
    }
}
