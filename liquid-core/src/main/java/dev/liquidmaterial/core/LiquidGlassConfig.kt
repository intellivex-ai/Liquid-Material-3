package dev.liquidmaterial.core

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Curated glass material presets for Liquid Material 3 surfaces.
 */
enum class LiquidMaterial {
    /** Balanced blur, tint, and edge refraction suitable for cards, toolbars, and text surfaces. */
    Regular,

    /** Shallow blur and crisp edge refraction that keeps underlying imagery highly visible. */
    Clear,

    /** Heavy diffusion and higher opacity tint for strong foreground legibility. */
    Frosted,

    /** Theme-adaptive surface tint derived from the active Material 3 color scheme. */
    Adaptive,

    /** Accent-tinted glass infused with the active Material 3 primary color. */
    Tinted,

    /** Subtle, ultra-light glass veil for minimal overlays and floating chrome. */
    UltraThin,
}

/**
 * Rendering quality/performance trade-off mapped to the underlying Haze engine.
 */
enum class LiquidPerformance {
    Performance,
    Balanced,
    Quality,
}

/**
 * Immutable configuration controlling glass material appearance, performance, and accessibility.
 */
@Immutable
data class LiquidGlassConfig(
    val material: LiquidMaterial = LiquidMaterial.Regular,
    val performance: LiquidPerformance = LiquidPerformance.Balanced,
    val refractionEnabled: Boolean = true,
    val adaptiveTint: Boolean = true,
    val interactionEffects: Boolean = true,
    val reducedTransparency: Boolean = false,
    val increasedContrast: Boolean = false,
    val reducedMotion: Boolean = false,
    val cornerRadius: Dp = 20.dp,
    val tintColor: Color = Color.Unspecified,
    val blurRadius: Dp = Dp.Unspecified,
    val refractionStrength: Float? = null,
) {
    init {
        require(cornerRadius >= 0.dp) { "cornerRadius must be non-negative" }
        require(blurRadius == Dp.Unspecified || blurRadius >= 0.dp) {
            "blurRadius must be unspecified or non-negative"
        }
        require(refractionStrength == null || refractionStrength in 0f..1f) {
            "refractionStrength must be null or in 0f..1f"
        }
    }
}
