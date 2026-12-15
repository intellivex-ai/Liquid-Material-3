package dev.liquidmaterial.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.luminance
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LocalLiquidGlassConfig

/**
 * Haze-backed Liquid Glass surface.
 *
 * Haze 1.x provides shared-backdrop blur and tint on API 26+ with a
 * translucent fallback on older Android versions. Refraction and the
 * Haze 2 optical lighting pipeline are not enabled in this compatibility build.
 */
@Composable
fun LiquidGlassSurface(
    modifier: Modifier = Modifier,
    config: LiquidGlassConfig = LocalLiquidGlassConfig.current,
    backdropState: LiquidBackdropState? = LocalLiquidBackdropState.current,
    interactionSource: InteractionSource? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val surfaceColor = colorScheme.surface
    val primaryColor = colorScheme.primary
    val isDarkTheme = surfaceColor.luminance() < 0.5f

    val spec = remember(config, isDarkTheme, surfaceColor, primaryColor) {
        resolveLiquidGlassStyleSpec(
            config = config,
            isDarkTheme = isDarkTheme,
            surfaceColor = surfaceColor,
            primaryColor = primaryColor,
        )
    }

    val shape = remember(config.cornerRadius) {
        androidx.compose.foundation.shape.RoundedCornerShape(config.cornerRadius)
    }

    if (backdropState != null) {
        Box(
            modifier = modifier
                .hazeEffect(state = backdropState.hazeState) {
                    blurRadius = spec.blurRadius
                    backgroundColor = spec.fallbackScrim
                    tints = listOf(HazeTint(spec.tint))
                }
                .border(spec.borderWidth, spec.borderColor, shape),
            content = content,
        )
    } else {
        val standaloneFill = if (config.reducedTransparency) {
            surfaceColor.copy(alpha = 0.96f)
        } else {
            spec.fallbackScrim
        }
        Box(
            modifier = modifier
                .clip(shape)
                .background(standaloneFill)
                .border(spec.borderWidth, spec.borderColor, shape),
            content = content,
        )
    }
}
