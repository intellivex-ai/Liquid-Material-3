package dev.liquidmaterial.core

import android.os.Build

/**
 * Describes the rendering tier active on the current Android API level and accessibility policy.
 */
enum class LiquidRenderingTier {
    /** Android 13+ (API 33+): Full RuntimeShader/AGSL refraction, depth blur, and specular optics. */
    FullShader,

    /** Android 12–12L (API 31–32): Hardware RenderEffect blur and tone approximation; refraction omitted. */
    HardwareBlurFallback,

    /** Android 8.0–11 (API 26–30): Deliberate translucent scrim, tint, and edge outline fallback. */
    ScrimFallback,

    /** Reduced-transparency accessibility override active on any API level. */
    ReducedTransparencyFallback,
}

/**
 * Capability boundary for Android API 26–37+ rendering fallbacks.
 *
 * AGSL and RuntimeShader effects are strictly guarded behind API 33+.
 */
object LiquidRenderingCapability {
    const val MIN_SUPPORTED_API: Int = 26
    const val HARDWARE_BLUR_API: Int = 31
    const val FULL_SHADER_API: Int = 33

    /**
     * Resolves the effective [LiquidRenderingTier] for the supplied [apiLevel] and
     * [reducedTransparency] accessibility preference.
     */
    fun resolveRenderingTier(
        apiLevel: Int = Build.VERSION.SDK_INT,
        reducedTransparency: Boolean = false,
    ): LiquidRenderingTier {
        if (reducedTransparency) {
            return LiquidRenderingTier.ReducedTransparencyFallback
        }
        return when {
            apiLevel >= FULL_SHADER_API -> LiquidRenderingTier.FullShader
            apiLevel >= HARDWARE_BLUR_API -> LiquidRenderingTier.HardwareBlurFallback
            else -> LiquidRenderingTier.ScrimFallback
        }
    }

    /** Returns true when AGSL RuntimeShader optics are supported by the platform. */
    fun supportsAgslShaders(apiLevel: Int = Build.VERSION.SDK_INT): Boolean =
        apiLevel >= FULL_SHADER_API

    /** Returns true when hardware RenderEffect blur is supported by the platform. */
    fun supportsHardwareBlur(apiLevel: Int = Build.VERSION.SDK_INT): Boolean =
        apiLevel >= HARDWARE_BLUR_API
}
