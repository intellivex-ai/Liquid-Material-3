package dev.liquidmaterial.glass

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazePerformanceMode
import dev.chrisbanes.haze.glass.ContinuousRoundedCornerShape
import dev.chrisbanes.haze.glass.GlassOptics
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.OpticalSizeValue
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LiquidMaterial
import dev.liquidmaterial.core.LiquidPerformance

/**
 * Resolved, pure optical and surface specification derived from [LiquidGlassConfig] and theme colors.
 */
@Immutable
data class LiquidGlassStyleSpec(
    val useClearBase: Boolean,
    val tint: Color,
    val fallbackScrim: Color,
    val borderColor: Color,
    val borderWidth: Dp,
    val blurRadius: Dp,
    val refractionStrength: Float,
    val depth: Float,
    val specularIntensity: Float,
    val rimHighlightIntensity: Float,
    val chromaMultiplier: Float,
)

/**
 * Resolves a [LiquidGlassStyleSpec] for the requested [config] and theme palette.
 *
 * Pure function so material presets, light/dark adaptation, refraction toggles, and
 * accessibility overrides can be verified deterministically in JVM unit tests.
 */
fun resolveLiquidGlassStyleSpec(
    config: LiquidGlassConfig,
    isDarkTheme: Boolean,
    surfaceColor: Color,
    primaryColor: Color,
): LiquidGlassStyleSpec {
    val neutralTintBase = if (isDarkTheme) Color(0xFF141820) else Color.White
    val borderBase = if (isDarkTheme) Color.White else Color(0xFF1C2026)

    val defaultSpec = when (config.material) {
        LiquidMaterial.Regular -> LiquidGlassStyleSpec(
            useClearBase = false,
            tint = neutralTintBase.copy(alpha = if (isDarkTheme) 0.28f else 0.24f),
            fallbackScrim = surfaceColor.copy(alpha = if (isDarkTheme) 0.72f else 0.76f),
            borderColor = borderBase.copy(alpha = if (isDarkTheme) 0.24f else 0.16f),
            borderWidth = 1.dp,
            blurRadius = 20.dp,
            refractionStrength = 0.70f,
            depth = 0.45f,
            specularIntensity = 0.48f,
            rimHighlightIntensity = if (isDarkTheme) 0.32f else 0.70f,
            chromaMultiplier = 1.05f,
        )

        LiquidMaterial.Clear -> LiquidGlassStyleSpec(
            useClearBase = true,
            tint = neutralTintBase.copy(alpha = if (isDarkTheme) 0.12f else 0.10f),
            fallbackScrim = surfaceColor.copy(alpha = if (isDarkTheme) 0.44f else 0.42f),
            borderColor = borderBase.copy(alpha = if (isDarkTheme) 0.34f else 0.24f),
            borderWidth = 1.dp,
            blurRadius = 8.dp,
            refractionStrength = 0.85f,
            depth = 0.25f,
            specularIntensity = 0.62f,
            rimHighlightIntensity = 0.90f,
            chromaMultiplier = 1.00f,
        )

        LiquidMaterial.Frosted -> LiquidGlassStyleSpec(
            useClearBase = false,
            tint = neutralTintBase.copy(alpha = if (isDarkTheme) 0.46f else 0.42f),
            fallbackScrim = surfaceColor.copy(alpha = if (isDarkTheme) 0.86f else 0.88f),
            borderColor = borderBase.copy(alpha = if (isDarkTheme) 0.28f else 0.18f),
            borderWidth = 1.dp,
            blurRadius = 32.dp,
            refractionStrength = 0.45f,
            depth = 0.70f,
            specularIntensity = 0.35f,
            rimHighlightIntensity = if (isDarkTheme) 0.28f else 0.55f,
            chromaMultiplier = 1.12f,
        )

        LiquidMaterial.Adaptive -> LiquidGlassStyleSpec(
            useClearBase = false,
            tint = surfaceColor.copy(alpha = if (isDarkTheme) 0.34f else 0.30f),
            fallbackScrim = surfaceColor.copy(alpha = if (isDarkTheme) 0.78f else 0.80f),
            borderColor = primaryColor.copy(alpha = if (isDarkTheme) 0.32f else 0.22f),
            borderWidth = 1.dp,
            blurRadius = 22.dp,
            refractionStrength = 0.65f,
            depth = 0.50f,
            specularIntensity = 0.46f,
            rimHighlightIntensity = if (isDarkTheme) 0.35f else 0.65f,
            chromaMultiplier = 1.08f,
        )

        LiquidMaterial.Tinted -> LiquidGlassStyleSpec(
            useClearBase = false,
            tint = primaryColor.copy(alpha = if (isDarkTheme) 0.28f else 0.22f),
            fallbackScrim = primaryColor.copy(alpha = if (isDarkTheme) 0.54f else 0.48f),
            borderColor = primaryColor.copy(alpha = if (isDarkTheme) 0.48f else 0.36f),
            borderWidth = 1.dp,
            blurRadius = 20.dp,
            refractionStrength = 0.68f,
            depth = 0.45f,
            specularIntensity = 0.50f,
            rimHighlightIntensity = if (isDarkTheme) 0.40f else 0.68f,
            chromaMultiplier = 1.15f,
        )

        LiquidMaterial.UltraThin -> LiquidGlassStyleSpec(
            useClearBase = true,
            tint = neutralTintBase.copy(alpha = if (isDarkTheme) 0.08f else 0.06f),
            fallbackScrim = surfaceColor.copy(alpha = if (isDarkTheme) 0.34f else 0.32f),
            borderColor = borderBase.copy(alpha = if (isDarkTheme) 0.26f else 0.18f),
            borderWidth = 0.75.dp,
            blurRadius = 6.dp,
            refractionStrength = 0.55f,
            depth = 0.18f,
            specularIntensity = 0.55f,
            rimHighlightIntensity = 0.75f,
            chromaMultiplier = 1.00f,
        )
    }

    val resolvedTint = when {
        config.tintColor != Color.Unspecified -> config.tintColor
        !config.adaptiveTint && config.material == LiquidMaterial.Adaptive ->
            neutralTintBase.copy(alpha = defaultSpec.tint.alpha)
        else -> defaultSpec.tint
    }

    val resolvedBlur = if (config.blurRadius != Dp.Unspecified) {
        config.blurRadius
    } else {
        defaultSpec.blurRadius
    }

    val explicitRefraction = config.refractionStrength
    val resolvedRefraction = when {
        !config.refractionEnabled || config.reducedTransparency -> 0f
        explicitRefraction != null -> explicitRefraction
        else -> defaultSpec.refractionStrength
    }

    val resolvedFallbackScrim = if (config.reducedTransparency) {
        surfaceColor.copy(alpha = 0.96f)
    } else {
        defaultSpec.fallbackScrim
    }

    val resolvedBorderColor = if (config.increasedContrast) {
        borderBase.copy(alpha = 0.68f)
    } else {
        defaultSpec.borderColor
    }

    val resolvedBorderWidth = if (config.increasedContrast) {
        1.5.dp
    } else {
        defaultSpec.borderWidth
    }

    return defaultSpec.copy(
        tint = resolvedTint,
        fallbackScrim = resolvedFallbackScrim,
        borderColor = resolvedBorderColor,
        borderWidth = resolvedBorderWidth,
        blurRadius = resolvedBlur,
        refractionStrength = resolvedRefraction,
    )
}

/**
 * Maps [LiquidPerformance] to Haze's [HazePerformanceMode].
 */
fun LiquidPerformance.toHazePerformanceMode(): HazePerformanceMode = when (this) {
    LiquidPerformance.Performance -> HazePerformanceMode.Performance
    LiquidPerformance.Balanced -> HazePerformanceMode.Default
    LiquidPerformance.Quality -> HazePerformanceMode.Quality
}

/**
 * Builds a Haze 2.2.0 [GlassStyle] from this [LiquidGlassStyleSpec] and [config].
 */
fun LiquidGlassStyleSpec.toHazeGlassStyle(config: LiquidGlassConfig): GlassStyle {
    val baseStyle = if (useClearBase) GlassStyle.clear else GlassStyle.regular
    val baseOptics = if (useClearBase) GlassOptics.clear else GlassOptics.regular
    val glassShape = ContinuousRoundedCornerShape(config.cornerRadius)
    val resolvedOptics = baseOptics.copy(
        blurRadius = OpticalSizeValue.Fixed(blurRadius),
        refractionStrength = refractionStrength,
        depth = OpticalSizeValue.Fixed(depth),
    )

    return baseStyle.then {
        shape(glassShape)
        optics(resolvedOptics)
        tint(tint)
        fallbackColor(fallbackScrim)
        specularIntensity(specularIntensity)
        rimHighlight(rimHighlightIntensity, 1.dp, 0f)
        chromaMultiplier(chromaMultiplier)
        if (config.increasedContrast) {
            edgeOutline(borderColor, borderWidth, 1f)
        }
        if (config.interactionEffects && !config.reducedMotion) {
            pressed {
                lightingIntensity(0.85f)
                refractionMultiplier(if (config.refractionEnabled) 1.06f else 1f)
                scale(0.985f)
            }
        }
    }
}
