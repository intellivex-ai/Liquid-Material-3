package dev.liquidmaterial.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LiquidMaterial

/**
 * Conservative API-26-safe placeholder surface.
 * Backdrop capture will be connected to a Haze source/state in the next implementation stage.
 */
@Composable
fun LiquidGlassSurface(
    modifier: Modifier = Modifier,
    config: LiquidGlassConfig = LiquidGlassConfig(),
    content: @Composable BoxScope.() -> Unit,
) {
    val shape = RoundedCornerShape(config.cornerRadius)
    val fill = when (config.material) {
        LiquidMaterial.Clear -> Color.White.copy(alpha = 0.10f)
        LiquidMaterial.Frosted -> Color.White.copy(alpha = 0.28f)
        LiquidMaterial.Adaptive -> Color.White.copy(alpha = 0.18f)
        LiquidMaterial.Regular -> Color.White.copy(alpha = 0.16f)
    }
    Box(
        modifier = modifier.clip(shape).background(fill)
            .border(1.dp, Color.White.copy(alpha = 0.24f), shape).padding(1.dp),
        content = content,
    )
}
