package dev.liquidmaterial.core

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class LiquidMaterial { Regular, Clear, Frosted, Adaptive }
enum class LiquidPerformance { Performance, Balanced, Quality }

@Immutable
data class LiquidGlassConfig(
    val material: LiquidMaterial = LiquidMaterial.Regular,
    val performance: LiquidPerformance = LiquidPerformance.Balanced,
    val refractionEnabled: Boolean = true,
    val adaptiveTint: Boolean = true,
    val interactionEffects: Boolean = true,
    val reducedTransparency: Boolean = false,
    val cornerRadius: Dp = 20.dp,
) {
    init {
        require(cornerRadius >= 0.dp) { "cornerRadius must be non-negative" }
    }
}
