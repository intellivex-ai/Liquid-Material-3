package dev.liquidmaterial.glass

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

/**
 * Screen- or container-scoped backdrop capture state backed by Haze.
 *
 * Prefer creating one [LiquidBackdropState] per screen via [rememberLiquidBackdropState]
 * and sharing it across all glass surfaces on that screen.
 */
@Stable
class LiquidBackdropState internal constructor(
    val hazeState: HazeState,
)

/**
 * Remembers a [LiquidBackdropState] tied to the current composition lifecycle.
 */
@Composable
fun rememberLiquidBackdropState(): LiquidBackdropState {
    val hazeState = rememberHazeState()
    return remember(hazeState) { LiquidBackdropState(hazeState) }
}

/**
 * Ambient [LiquidBackdropState] provided by [LiquidBackdropHost] or manually via
 * [CompositionLocalProvider]. When null, [LiquidGlassSurface] renders its deliberate
 * standalone fallback appearance.
 */
val LocalLiquidBackdropState = compositionLocalOf<LiquidBackdropState?> { null }

/**
 * Marks this composable as a backdrop source feeding [state].
 */
fun Modifier.liquidBackdropSource(
    state: LiquidBackdropState,
    zIndex: Float = 0f,
    key: Any? = null,
): Modifier = hazeSource(state = state.hazeState, zIndex = zIndex, key = key)

/**
 * Convenience container that captures [backdrop] as a shared Haze source and exposes
 * [state] through [LocalLiquidBackdropState] to every glass surface inside [overlay].
 */
@Composable
fun LiquidBackdropHost(
    modifier: Modifier = Modifier,
    state: LiquidBackdropState = rememberLiquidBackdropState(),
    backdrop: @Composable BoxScope.() -> Unit,
    overlay: @Composable BoxScope.() -> Unit,
) {
    CompositionLocalProvider(LocalLiquidBackdropState provides state) {
        Box(modifier = modifier) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .liquidBackdropSource(state),
                content = backdrop,
            )
            overlay()
        }
    }
}
