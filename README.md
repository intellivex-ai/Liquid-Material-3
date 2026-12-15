# Liquid Material 3

A native Android design-system extension built on Google Jetpack Compose Material 3.
It adds adaptive, backdrop-sampled Liquid Glass surfaces powered by Haze 2.2.0 while preserving Material 3 component behavior and accessibility semantics.

## Verified Stack
- **Android Gradle Plugin**: `9.5.3` (built-in Kotlin, `compileSdk` 37.1)
- **Gradle Wrapper**: `9.6.0`
- **Kotlin**: `2.4.21` (with `org.jetbrains.kotlin.plugin.compose`)
- **Compose BOM**: `2026.12.00`
- **Haze**: `2.2.0` (`haze`, `haze-glass`, `haze-glass-material3`)
- **Minimum Android API**: `26` (Android 8.0)
- **Target Android API**: `36`
- **JDK**: `17`

## Modules
- `liquid-core`: `LiquidGlassConfig`, `LiquidMaterial` presets (`Regular`, `Clear`, `Frosted`, `Adaptive`, `Tinted`, `UltraThin`), `LiquidPerformance`, `LiquidMaterialTheme`, `LocalLiquidGlassConfig`, and `LiquidRenderingCapability` (API 26/31/33+ tier resolution).
- `liquid-glass`: Haze 2.2.0 backdrop capture (`LiquidBackdropState`, `rememberLiquidBackdropState`, `LocalLiquidBackdropState`, `Modifier.liquidBackdropSource`, `LiquidBackdropHost`), optical style resolution (`LiquidGlassStyleSpec`), and Haze-backed `LiquidGlassSurface`.
- `liquid-material3`: Material 3 component extensions starting with `LiquidButton` (shared `MutableInteractionSource` and `LocalLiquidBackdropState`).
- `app`: Interactive showcase app demonstrating a live scrolling backdrop behind `Regular`, `Clear`, `Frosted`, `Adaptive`, `Tinted`, and `UltraThin` glass, light/dark themes, accessibility overrides, and active API rendering tier diagnostics.

## Compatibility & Fallback Policy
API 26 is the minimum supported platform. Full optical effects are capability-dependent:
- **API 33+ (Android 13+)**: Full Haze AGSL `RuntimeShader` refraction, depth blur, rim highlights, and specular optics.
- **API 31–32 (Android 12–12L)**: Hardware `RenderEffect` blur and tone approximation; refraction is omitted.
- **API 26–30 (Android 8.0–11)**: Deliberate translucent scrim, tint, and edge outline fallback.
- **Accessibility**: `reducedTransparency` forces an opaque surface fallback and disables refraction across every API level; `increasedContrast` strengthens borders and contrast; `reducedMotion` suppresses interactive scale/motion.

## Quick Usage

```kotlin
val backdropState = rememberLiquidBackdropState()

LiquidBackdropHost(
    modifier = Modifier.fillMaxSize(),
    state = backdropState,
    backdrop = {
        // Your scrollable screen content
    },
    overlay = {
        LiquidGlassSurface(
            config = LiquidGlassConfig(material = LiquidMaterial.Regular),
        ) {
            Text("Floating Glass Card", modifier = Modifier.padding(20.dp))
        }
    },
)
```

## Build & Test

```bash
./gradlew assembleDebug
./gradlew test
./gradlew lintDebug
```

## Upstream Sources
- AndroidX: https://github.com/androidx/androidx
- Compose Material 3 source: https://github.com/androidx/androidx/tree/androidx-main/compose/material3/material3
- Haze Glass: https://chrisbanes.github.io/haze/2.2.0/effects/glass/
- Haze repository: https://github.com/chrisbanes/haze

## Scope Boundary
This project depends on Google's published Material 3 artifact. It does not copy, fork, or modify Google's AndroidX source. The extension API is intentionally separate so upstream Material 3 updates can be adopted cleanly.
