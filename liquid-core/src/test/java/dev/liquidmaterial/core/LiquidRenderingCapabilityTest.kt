package dev.liquidmaterial.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LiquidRenderingCapabilityTest {

    @Test
    fun api26To30UsesScrimFallback() {
        for (api in 26..30) {
            assertEquals(
                LiquidRenderingTier.ScrimFallback,
                LiquidRenderingCapability.resolveRenderingTier(apiLevel = api),
            )
            assertFalse(LiquidRenderingCapability.supportsHardwareBlur(api))
            assertFalse(LiquidRenderingCapability.supportsAgslShaders(api))
        }
    }

    @Test
    fun api31And32UseHardwareBlurFallback() {
        for (api in 31..32) {
            assertEquals(
                LiquidRenderingTier.HardwareBlurFallback,
                LiquidRenderingCapability.resolveRenderingTier(apiLevel = api),
            )
            assertTrue(LiquidRenderingCapability.supportsHardwareBlur(api))
            assertFalse(LiquidRenderingCapability.supportsAgslShaders(api))
        }
    }

    @Test
    fun api33AndAboveUseFullShader() {
        for (api in listOf(33, 34, 35, 36, 37)) {
            assertEquals(
                LiquidRenderingTier.FullShader,
                LiquidRenderingCapability.resolveRenderingTier(apiLevel = api),
            )
            assertTrue(LiquidRenderingCapability.supportsHardwareBlur(api))
            assertTrue(LiquidRenderingCapability.supportsAgslShaders(api))
        }
    }

    @Test
    fun reducedTransparencyOverridesEveryApiLevel() {
        for (api in listOf(26, 31, 33, 37)) {
            assertEquals(
                LiquidRenderingTier.ReducedTransparencyFallback,
                LiquidRenderingCapability.resolveRenderingTier(
                    apiLevel = api,
                    reducedTransparency = true,
                ),
            )
        }
    }
}
