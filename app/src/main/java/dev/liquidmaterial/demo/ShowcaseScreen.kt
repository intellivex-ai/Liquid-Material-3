package dev.liquidmaterial.demo

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LiquidMaterial
import dev.liquidmaterial.core.LiquidMaterialTheme
import dev.liquidmaterial.core.LiquidRenderingCapability
import dev.liquidmaterial.core.LiquidRenderingTier
import dev.liquidmaterial.glass.LiquidBackdropHost
import dev.liquidmaterial.glass.LiquidGlassSurface
import dev.liquidmaterial.glass.rememberLiquidBackdropState
import dev.liquidmaterial.material3.LiquidButton

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiquidShowcaseApp() {
    var darkTheme by remember { mutableStateOf(true) }
    var selectedMaterial by remember { mutableStateOf(LiquidMaterial.Regular) }
    var reducedTransparency by remember { mutableStateOf(false) }
    var increasedContrast by remember { mutableStateOf(false) }
    var refractionEnabled by remember { mutableStateOf(true) }
    var buttonPressCount by remember { mutableIntStateOf(0) }

    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = Color(0xFF8EC5FF),
            secondary = Color(0xFFCBB2FF),
            surface = Color(0xFF10141C),
            background = Color(0xFF0A0E14),
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF005AC1),
            secondary = Color(0xFF6B3FA0),
            surface = Color(0xFFF6F8FC),
            background = Color(0xFFEEF2F9),
        )
    }

    val activeConfig = LiquidGlassConfig(
        material = selectedMaterial,
        refractionEnabled = refractionEnabled,
        reducedTransparency = reducedTransparency,
        increasedContrast = increasedContrast,
        cornerRadius = 24.dp,
    )

    val renderingTier = LiquidRenderingCapability.resolveRenderingTier(
        apiLevel = Build.VERSION.SDK_INT,
        reducedTransparency = reducedTransparency,
    )

    LiquidMaterialTheme(
        colorScheme = colorScheme,
        config = activeConfig,
    ) {
        val backdropState = rememberLiquidBackdropState()
        val scrollState = rememberScrollState()

        LiquidBackdropHost(
            modifier = Modifier.fillMaxSize(),
            state = backdropState,
            backdrop = {
                VibrantBackdropCanvas(
                    darkTheme = darkTheme,
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState),
                )
            },
            overlay = {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    // Floating header over the live scrolling backdrop
                    LiquidGlassSurface(
                        modifier = Modifier.fillMaxWidth(),
                        config = activeConfig,
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column {
                                    Text(
                                        text = "Liquid Material 3",
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.SemiBold,
                                    )
                                    Text(
                                        text = "Haze 2.2.0 • ${selectedMaterial.name} Glass",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                                LiquidButton(
                                    onClick = { darkTheme = !darkTheme },
                                    config = activeConfig.copy(cornerRadius = 16.dp),
                                ) {
                                    Text(if (darkTheme) "Light" else "Dark")
                                }
                            }
                            Text(
                                text = renderingTierSummary(renderingTier, Build.VERSION.SDK_INT),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.82f),
                            )
                        }
                    }

                    // Side-by-side comparison of Regular, Clear, and Frosted over live backdrop
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            listOf(
                                LiquidMaterial.Regular to "Balanced blur & rim",
                                LiquidMaterial.Clear to "Shallow blur, high clarity",
                                LiquidMaterial.Frosted to "Dense diffusion",
                            ).forEach { (preset, caption) ->
                                LiquidGlassSurface(
                                    modifier = Modifier.weight(1f),
                                    config = activeConfig.copy(
                                        material = preset,
                                        cornerRadius = 20.dp,
                                    ),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        Text(
                                            text = preset.name,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                        )
                                        Text(
                                            text = caption,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.78f),
                                        )
                                    }
                                }
                            }
                        }

                        // Controls card
                        LiquidGlassSurface(
                            modifier = Modifier.fillMaxWidth(),
                            config = activeConfig,
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    LiquidMaterial.entries.forEach { preset ->
                                        FilterChip(
                                            selected = selectedMaterial == preset,
                                            onClick = { selectedMaterial = preset },
                                            label = { Text(preset.name) },
                                        )
                                    }
                                }

                                SettingRow(
                                    label = "Reduced Transparency",
                                    checked = reducedTransparency,
                                    onCheckedChange = { reducedTransparency = it },
                                )
                                SettingRow(
                                    label = "Increased Contrast",
                                    checked = increasedContrast,
                                    onCheckedChange = { increasedContrast = it },
                                )
                                SettingRow(
                                    label = "Refraction (API 33+)",
                                    checked = refractionEnabled,
                                    onCheckedChange = { refractionEnabled = it },
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = "Scroll background behind cards",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                                    )
                                    LiquidButton(
                                        onClick = { buttonPressCount++ },
                                        config = activeConfig.copy(cornerRadius = 18.dp),
                                    ) {
                                        Text("LiquidButton ($buttonPressCount)")
                                    }
                                }
                            }
                        }
                    }
                }
            },
        )
    }
}

@Composable
private fun SettingRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun VibrantBackdropCanvas(
    darkTheme: Boolean,
    modifier: Modifier = Modifier,
) {
    val gradientColors = if (darkTheme) {
        listOf(
            Color(0xFF0B132B),
            Color(0xFF1C2541),
            Color(0xFF3A506B),
            Color(0xFF2B1B4D),
            Color(0xFF102A43),
        )
    } else {
        listOf(
            Color(0xFFE0ECFF),
            Color(0xFFFDE2F3),
            Color(0xFFD7F9F1),
            Color(0xFFFFF1D0),
            Color(0xFFE3E7FF),
        )
    }

    Column(
        modifier = modifier
            .background(Brush.verticalGradient(gradientColors))
            .padding(horizontal = 20.dp, vertical = 120.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        val accents = listOf(
            Color(0xFFFF5E7E),
            Color(0xFF38BDF8),
            Color(0xFFA78BFA),
            Color(0xFF34D399),
            Color(0xFFFBBF24),
            Color(0xFFFB7185),
        )
        accents.forEachIndexed { index, accent ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(accent.copy(alpha = if (darkTheme) 0.32f else 0.42f))
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Backdrop Band #${index + 1}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (darkTheme) Color.White else Color(0xFF111827),
                    )
                    Text(
                        text = "High-contrast geometry and color for verifying live Haze blur & refraction.",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (darkTheme) Color.White.copy(alpha = 0.85f) else Color(0xFF1F2937),
                    )
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(accent),
                )
            }
        }
        Spacer(modifier = Modifier.height(220.dp))
    }
}

private fun renderingTierSummary(tier: LiquidRenderingTier, apiLevel: Int): String = when (tier) {
    LiquidRenderingTier.FullShader ->
        "API $apiLevel • Full AGSL shader glass (refraction, depth blur, rim highlights)"
    LiquidRenderingTier.HardwareBlurFallback ->
        "API $apiLevel • Hardware RenderEffect blur fallback (refraction omitted)"
    LiquidRenderingTier.ScrimFallback ->
        "API $apiLevel • API 26–30 translucent scrim & edge outline fallback"
    LiquidRenderingTier.ReducedTransparencyFallback ->
        "API $apiLevel • Reduced Transparency active (opaque surface override)"
}
