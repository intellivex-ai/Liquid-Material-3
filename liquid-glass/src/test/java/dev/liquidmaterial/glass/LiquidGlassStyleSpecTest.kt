package dev.liquidmaterial.glass

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazePerformanceMode
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LiquidMaterial
import dev.liquidmaterial.core.LiquidPerformance
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LiquidGlassStyleSpecTest {

    private val darkSurface = Color(0xFF10141C)
    private val lightSurface = Color(0xFFF6F8FC)
    private val primary = Color(0xFF38BDF8)

    @Test
    fun regularClearAndFrostedHaveDistinctOpticalProfiles() {
        val regular = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(material = LiquidMaterial.Regular),
            isDarkTheme = true,
            surfaceColor = darkSurface,
            primaryColor = primary,
        )
        val clear = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(material = LiquidMaterial.Clear),
            isDarkTheme = true,
            surfaceColor = darkSurface,
            primaryColor = primary,
        )
        val frosted = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(material = LiquidMaterial.Frosted),
            isDarkTheme = true,
            surfaceColor = darkSurface,
            primaryColor = primary,
        )

        assertFalse(regular.useClearBase)
        assertTrue(clear.useClearBase)
        assertFalse(frosted.useClearBase)

        assertTrue(clear.blurRadius < regular.blurRadius)
        assertTrue(regular.blurRadius < frosted.blurRadius)

        assertTrue(clear.tint.alpha < regular.tint.alpha)
        assertTrue(regular.tint.alpha < frosted.tint.alpha)

        assertTrue(clear.refractionStrength > regular.refractionStrength)
        assertTrue(regular.refractionStrength > frosted.refractionStrength)
    }

    @Test
    fun disablingRefractionZeroesRefractionStrength() {
        val spec = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(
                material = LiquidMaterial.Clear,
                refractionEnabled = false,
            ),
            isDarkTheme = false,
            surfaceColor = lightSurface,
            primaryColor = primary,
        )
        assertEquals(0f, spec.refractionStrength, 0.0001f)
    }

    @Test
    fun reducedTransparencyRaisesFallbackOpacityAndDisablesRefraction() {
        val spec = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(
                material = LiquidMaterial.Clear,
                reducedTransparency = true,
            ),
            isDarkTheme = false,
            surfaceColor = lightSurface,
            primaryColor = primary,
        )
        assertEquals(0f, spec.refractionStrength, 0.0001f)
        assertTrue(spec.fallbackScrim.alpha >= 0.95f)
    }

    @Test
    fun increasedContrastStrengthensBorder() {
        val normal = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(increasedContrast = false),
            isDarkTheme = true,
            surfaceColor = darkSurface,
            primaryColor = primary,
        )
        val highContrast = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(increasedContrast = true),
            isDarkTheme = true,
            surfaceColor = darkSurface,
            primaryColor = primary,
        )
        assertTrue(highContrast.borderColor.alpha > normal.borderColor.alpha)
        assertTrue(highContrast.borderWidth > normal.borderWidth)
    }

    @Test
    fun customOverridesAreRespected() {
        val customTint = Color.Magenta.copy(alpha = 0.25f)
        val spec = resolveLiquidGlassStyleSpec(
            config = LiquidGlassConfig(
                tintColor = customTint,
                blurRadius = 14.dp,
                refractionStrength = 0.33f,
            ),
            isDarkTheme = true,
            surfaceColor = darkSurface,
            primaryColor = primary,
        )
        assertEquals(customTint, spec.tint)
        assertEquals(14.dp, spec.blurRadius)
        assertEquals(0.33f, spec.refractionStrength, 0.0001f)
    }

    @Test
    fun performanceModeMappingMatchesHazeProfiles() {
        assertEquals(HazePerformanceMode.Performance, LiquidPerformance.Performance.toHazePerformanceMode())
        assertEquals(HazePerformanceMode.Default, LiquidPerformance.Balanced.toHazePerformanceMode())
        assertEquals(HazePerformanceMode.Quality, LiquidPerformance.Quality.toHazePerformanceMode())
    }
}
