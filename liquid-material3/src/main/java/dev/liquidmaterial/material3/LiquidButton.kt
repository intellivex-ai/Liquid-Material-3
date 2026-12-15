package dev.liquidmaterial.material3

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LocalLiquidGlassConfig
import dev.liquidmaterial.glass.LiquidBackdropState
import dev.liquidmaterial.glass.LiquidGlassSurface
import dev.liquidmaterial.glass.LocalLiquidBackdropState

/**
 * Migration-friendly Material 3 button wrapper backed by [LiquidGlassSurface]
 * while preserving Material 3 click, enabled, focus, and accessibility semantics.
 */
@Composable
fun LiquidButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    config: LiquidGlassConfig = LocalLiquidGlassConfig.current,
    backdropState: LiquidBackdropState? = LocalLiquidBackdropState.current,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable RowScope.() -> Unit,
) {
    val shape = remember(config.cornerRadius) { RoundedCornerShape(config.cornerRadius) }
    LiquidGlassSurface(
        modifier = modifier,
        config = config,
        backdropState = backdropState,
        interactionSource = interactionSource,
    ) {
        Button(
            onClick = onClick,
            enabled = enabled,
            shape = shape,
            interactionSource = interactionSource,
            contentPadding = contentPadding,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.onSurface,
                disabledContainerColor = Color.Transparent,
                disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 0.dp,
                pressedElevation = 0.dp,
                focusedElevation = 0.dp,
                hoveredElevation = 0.dp,
                disabledElevation = 0.dp,
            ),
            content = content,
        )
    }
}
