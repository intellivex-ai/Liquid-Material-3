package dev.liquidmaterial.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.luminance
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.glass.ContinuousRoundedCornerShape
import dev.chrisbanes.haze.glass.GlassAccessibilitySettings
import dev.chrisbanes.haze.glass.GlassReducedMotionPolicy
import dev.chrisbanes.haze.glass.LocalGlassAccessibilitySettings
import dev.chrisbanes.haze.glass.hazeGlass
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LocalLiquidGlassConfig

/**
 * Haze-backed Liquid Glass surface with automatic API 26–37+ capability fallback.
 *
 * When a [LiquidBackdropState] is supplied explicitly or via [LocalLiquidBackdropState]
 * (for example, inside [LiquidBackdropHost]), this surface renders real backdrop-sampled
 * glass via Haze 2.2.0 (`haze-glass`):
 * - API 33+: Full AGSL refraction, depth blur, rim highlights, and specular optics.
 * - API 31–32: Hardware RenderEffect blur and tone approximation.
 * - API 26–30: Deliberate translucent tint, scrim, and edge outline fallback.
 *
 * When no [LiquidBackdropState] is present in scope, renders a clean API-26-safe surface
 * fallback respecting [LiquidGlassConfig.reducedTransparency] and
 * [LiquidGlassConfig.increasedContrast].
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
        ContinuousRoundedCornerShape(config.cornerRadius)
    }

    if (backdropState != null) {
        val glassStyle = remember(spec, config) {
            spec.toHazeGlassStyle(config)
        }
        val accessibilitySettings = remember(
            config.reducedTransparency,
            config.increasedContrast,
            surfaceColor,
        ) {
            GlassAccessibilitySettings(
                reduceTransparency = config.reducedTransparency,
                increaseContrast = config.increasedContrast,
                showBorders = config.increasedContrast,
                reducedTransparencyFallbackColor = surfaceColor.copy(alpha = 1f),
            )
        }
        val reducedMotionPolicy = if (config.reducedMotion) {
            GlassReducedMotionPolicy.Reduced
        } else {
            GlassReducedMotionPolicy.System
        }

        CompositionLocalProvider(LocalGlassAccessibilitySettings provides accessibilitySettings) {
            Box(
                modifier = modifier
                    .hazeGlass(
                        input = HazeInput.Sources(backdropState.hazeState),
                        style = glassStyle,
                        performanceMode = config.performance.toHazePerformanceMode(),
                        interactionSource = interactionSource,
                        interactionReducedMotionPolicy = reducedMotionPolicy,
                    )
                    .border(spec.borderWidth, spec.borderColor, shape),
                content = content,
            )
        }
    } else {
        // Standalone fallback when no backdrop host is attached.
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
