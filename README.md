# Liquid Material 3

A native Android design-system extension built on Google Jetpack Compose Material 3.
It adds adaptive Liquid Glass surfaces while preserving Material 3 component behavior.

## Project decisions
- Kotlin + Jetpack Compose
- Material 3 as the component foundation (not a fork of AndroidX)
- Minimum Android API 26
- Haze 2.2.0 for backdrop/glass rendering
- AGSL is an optional enhancement on API 33+
- Balanced rendering profile
- Library + showcase app

## Modules
- `liquid-core`: tokens, theme configuration and accessibility policy
- `liquid-glass`: backdrop and glass rendering integration
- `liquid-material3`: Material 3 extensions and wrappers
- `app`: interactive showcase application

## Important compatibility rule
API 26 is the minimum supported platform. Full optical effects are capability-dependent.
Older devices must receive a deliberate tint/edge/scrim fallback. AGSL is guarded behind
API 33 and must never be required for the library to render.

## Build
Open this project in a current Android Studio release and let it generate/sync the Gradle
wrapper if needed. Use JDK 17 or the JDK required by the selected Android Gradle Plugin.
Then run:

```bash
./gradlew :app:assembleDebug
./gradlew test
```

The scaffold pins library versions in `gradle/libs.versions.toml`. Verify plugin versions
against the Android Studio/AGP combination installed on the build machine before release.

## Upstream sources
- AndroidX: https://github.com/androidx/androidx
- Compose Material 3 source: https://github.com/androidx/androidx/tree/androidx-main/compose/material3/material3
- Haze Glass: https://chrisbanes.github.io/haze/2.2.0/effects/glass/
- Haze repository: https://github.com/chrisbanes/haze

## Scope boundary
This project depends on Google's published Material 3 artifact. It does not copy, fork,
or modify Google's AndroidX source. The extension API is intentionally separate so upstream
Material 3 updates can be adopted without maintaining a large source fork.
