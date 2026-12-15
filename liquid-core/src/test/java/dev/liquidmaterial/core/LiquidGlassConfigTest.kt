package dev.liquidmaterial.core

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LiquidGlassConfigTest {

    @Test
    fun defaultsMatchBalancedRegularPolicy() {
        val config = LiquidGlassConfig()
        assertEquals(LiquidMaterial.Regular, config.material)
        assertEquals(LiquidPerformance.Balanced, config.performance)
        assertTrue(config.refractionEnabled)
        assertTrue(config.adaptiveTint)
        assertTrue(config.interactionEffects)
        assertFalse(config.reducedTransparency)
        assertFalse(config.increasedContrast)
        assertFalse(config.reducedMotion)
        assertEquals(20.dp, config.cornerRadius)
        assertEquals(Color.Unspecified, config.tintColor)
        assertEquals(Dp.Unspecified, config.blurRadius)
        assertNull(config.refractionStrength)
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeCornerRadiusThrows() {
        LiquidGlassConfig(cornerRadius = (-1).dp)
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeBlurRadiusThrows() {
        LiquidGlassConfig(blurRadius = (-4).dp)
    }

    @Test(expected = IllegalArgumentException::class)
    fun outOfRangeRefractionStrengthThrows() {
        LiquidGlassConfig(refractionStrength = 1.5f)
    }

    @Test
    fun zeroCornerRadiusAndBoundaryRefractionAreAllowed() {
        val config = LiquidGlassConfig(
            cornerRadius = 0.dp,
            blurRadius = 0.dp,
            refractionStrength = 0f,
        )
        assertEquals(0.dp, config.cornerRadius)
        assertEquals(0.dp, config.blurRadius)
        assertEquals(0f, config.refractionStrength)
    }
}
