package dev.liquidmaterial.glass

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LiquidMaterial

/**
 * Resolved, pure optical and surface specification derived from LiquidGlassConfig and theme colors.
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

/** Resolves the visual preset and accessibility overrides deterministically. */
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
            false, neutralTintBase.copy(alpha = if (isDarkTheme) 0.28f else 0.24f),
            surfaceColor.copy(alpha = if (isDarkTheme) 0.72f else 0.76f),
            borderBase.copy(alpha = if (isDarkTheme) 0.24f else 0.16f), 1.dp,
            20.dp, 0.70f, 0.45f, 0.48f,
            if (isDarkTheme) 0.32f else 0.70f, 1.05f,
        )
        LiquidMaterial.Clear -> LiquidGlassStyleSpec(
            true, neutralTintBase.copy(alpha = if (isDarkTheme) 0.12f else 0.10f),
            surfaceColor.copy(alpha = if (isDarkTheme) 0.44f else 0.42f),
            borderBase.copy(alpha = if (isDarkTheme) 0.34f else 0.24f), 1.dp,
            8.dp, 0.85f, 0.25f, 0.62f, 0.90f, 1.00f,
        )
        LiquidMaterial.Frosted -> LiquidGlassStyleSpec(
            false, neutralTintBase.copy(alpha = if (isDarkTheme) 0.46f else 0.42f),
            surfaceColor.copy(alpha = if (isDarkTheme) 0.86f else 0.88f),
            borderBase.copy(alpha = if (isDarkTheme) 0.28f else 0.18f), 1.dp,
            32.dp, 0.45f, 0.70f, 0.35f,
            if (isDarkTheme) 0.28f else 0.55f, 1.12f,
        )
        LiquidMaterial.Adaptive -> LiquidGlassStyleSpec(
            false, surfaceColor.copy(alpha = if (isDarkTheme) 0.34f else 0.30f),
            surfaceColor.copy(alpha = if (isDarkTheme) 0.78f else 0.80f),
            primaryColor.copy(alpha = if (isDarkTheme) 0.32f else 0.22f), 1.dp,
            22.dp, 0.65f, 0.50f, 0.46f,
            if (isDarkTheme) 0.35f else 0.65f, 1.08f,
        )
        LiquidMaterial.Tinted -> LiquidGlassStyleSpec(
            false, primaryColor.copy(alpha = if (isDarkTheme) 0.28f else 0.22f),
            primaryColor.copy(alpha = if (isDarkTheme) 0.54f else 0.48f),
            primaryColor.copy(alpha = if (isDarkTheme) 0.48f else 0.36f), 1.dp,
            20.dp, 0.68f, 0.45f, 0.50f,
            if (isDarkTheme) 0.40f else 0.68f, 1.15f,
        )
        LiquidMaterial.UltraThin -> LiquidGlassStyleSpec(
            true, neutralTintBase.copy(alpha = if (isDarkTheme) 0.08f else 0.06f),
            surfaceColor.copy(alpha = if (isDarkTheme) 0.34f else 0.32f),
            borderBase.copy(alpha = if (isDarkTheme) 0.26f else 0.18f), 0.75.dp,
            6.dp, 0.55f, 0.18f, 0.55f, 0.75f, 1.00f,
        )
    }

    val resolvedTint = when {
        config.tintColor != Color.Unspecified -> config.tintColor
        !config.adaptiveTint && config.material == LiquidMaterial.Adaptive ->
            neutralTintBase.copy(alpha = defaultSpec.tint.alpha)
        else -> defaultSpec.tint
    }
    val resolvedBlur = if (config.blurRadius != Dp.Unspecified) config.blurRadius else defaultSpec.blurRadius
    val configuredRefraction = config.refractionStrength
    val resolvedRefraction = when {
        !config.refractionEnabled || config.reducedTransparency -> 0f
        configuredRefraction != null -> configuredRefraction
        else -> defaultSpec.refractionStrength
    }
    return defaultSpec.copy(
        tint = resolvedTint,
        fallbackScrim = if (config.reducedTransparency) surfaceColor.copy(alpha = 0.96f) else defaultSpec.fallbackScrim,
        borderColor = if (config.increasedContrast) borderBase.copy(alpha = 0.68f) else defaultSpec.borderColor,
        borderWidth = if (config.increasedContrast) 1.5.dp else defaultSpec.borderWidth,
        blurRadius = resolvedBlur,
        refractionStrength = resolvedRefraction,
    )
}
