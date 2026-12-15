# Implementation Roadmap

## M0 — Bootstrap
- [x] Multi-module project skeleton
- [x] API 26 minimum declared
- [x] Material 3 dependency boundary
- [x] Initial theme/config API
- [x] Gradle 9.6.0 wrapper and AGP 9.5.3 built-in Kotlin build verified
- [x] Basic showcase activity

## M1 — Haze Integration (Completed)
- [x] Add screen-level `LiquidBackdropState`, `Modifier.liquidBackdropSource`, and `LiquidBackdropHost`
- [x] Add Haze 2.2.0 `GlassStyle` presets (`Regular`, `Clear`, `Frosted`, `Adaptive`, `Tinted`, `UltraThin`)
- [x] Connect `LiquidGlassSurface` to `HazeInput.Sources` with `ContinuousRoundedCornerShape`
- [x] Map `reducedTransparency`, `increasedContrast`, and `reducedMotion` to `LocalGlassAccessibilitySettings` and `GlassReducedMotionPolicy`
- [x] Implement and unit-test API 26 / 31 / 33+ rendering capability tiers (`LiquidRenderingCapability`)
- [x] Demonstrate live scrolling backdrop with `Regular`, `Clear`, and `Frosted` glass in showcase app
- [ ] Run instrumented Compose UI tests on API 26, 31, and 33+ emulators/devices

## M2 — Visual Tokens
- [ ] Dedicated color token system (light/dark glass tints, highlights, outlines, shadows)
- [ ] Continuous shape token scale (small, medium, large, extra-large)
- [ ] Effects token layer (refraction, specular, rim, shadow depth)
- [ ] Spring motion and interaction tokens

## M3 — Component Wrappers
- [x] `LiquidButton` (with shared `MutableInteractionSource` and backdrop)
- [ ] Priority 1: `LiquidSurface`, `LiquidCard`, `LiquidElevatedButton`, `LiquidOutlinedButton`, `LiquidTextButton`, `LiquidIconButton`, `LiquidFloatingActionButton`
- [ ] Priority 2: `LiquidTopAppBar`, `LiquidNavigationBar`, `LiquidNavigationRail`, `LiquidDrawer`, `LiquidTabRow`, `LiquidBottomSheet`
- [ ] Priority 3: `LiquidDialog`, `LiquidAlertDialog`, `LiquidDropdownMenu`, `LiquidTextField`, `LiquidSearchBar`, `LiquidSlider`, `LiquidSwitch`, `LiquidCheckbox`, `LiquidRadioButton`, `LiquidProgressIndicator`
- [ ] Priority 4: `LiquidListItem`, `LiquidChip`, `LiquidBadge`, `LiquidTooltip`, `LiquidSnackbar`, `LiquidDatePicker`, `LiquidTimePicker`

## M4 — Accessibility & Performance
- [x] Reduced transparency and increased contrast policy mapping
- [x] Reduced motion interaction policy mapping
- [ ] System-level accessibility setting observers
- [ ] Macrobenchmark and real-device frame timing
- [ ] Memory and lifecycle instrumentation tests

## M5 — Release
- [ ] Public API review and KDoc pass
- [ ] Multi-screen showcase catalog and real-time playground
- [ ] GitHub Actions CI build, test, and lint workflow
- [ ] Maven publication configuration
- [ ] Versioning and changelog
