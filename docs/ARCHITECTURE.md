# Architecture decisions

## Do not fork AndroidX
Consume `androidx.compose.material3:material3` as a dependency. The library provides additive wrappers and opt-in glass surfaces.

## Rendering pipeline
1. Compose content declares one or more Haze sources.
2. Glass surfaces read a shared Haze state.
3. Haze performs glass rendering where supported.
4. API 26-32 fallback paths keep shape, tint and contrast meaningful.
5. API 33+ may enable custom AGSL effects behind a capability boundary.

## State ownership
- `LiquidGlassConfig` is immutable and supplied at theme or component scope.
- Haze state belongs to the screen/backdrop host, not a global singleton.
- Interaction state stays in Compose components.
- Accessibility settings are mapped at the app boundary.

## Performance
- Start with Haze's Balanced performance mode.
- Prefer one backdrop source per screen.
- Avoid independent glass effects on every list row.
- Benchmark before enabling experimental source sharing.
- Never allocate or compile shaders from pointer/touch callbacks.

## Compatibility
- API 26 is the library minimum.
- AGSL is API 33+ only.
- A fallback must not imply that refraction exists when it does not.
- Reduced transparency and increased contrast override decorative optics.
