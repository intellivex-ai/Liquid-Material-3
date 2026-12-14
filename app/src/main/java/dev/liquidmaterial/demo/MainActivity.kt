package dev.liquidmaterial.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.liquidmaterial.core.LiquidGlassConfig
import dev.liquidmaterial.core.LiquidMaterial
import dev.liquidmaterial.core.LiquidMaterialTheme
import dev.liquidmaterial.glass.LiquidGlassSurface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var material by remember { mutableStateOf(LiquidMaterial.Regular) }
            val config = LiquidGlassConfig(material = material)
            LiquidMaterialTheme(colorScheme = MaterialTheme.colorScheme, config = config) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Text("Liquid Material 3", style = MaterialTheme.typography.headlineMedium)
                        Text("Material: ${material.name}")
                        LiquidGlassSurface(config = config) {
                            Column(Modifier.padding(20.dp)) {
                                Text("Glass surface preview", style = MaterialTheme.typography.titleLarge)
                                Text("API 26 fallback is active in this scaffold.")
                            }
                        }
                        Button(onClick = {
                            material = when (material) {
                                LiquidMaterial.Regular -> LiquidMaterial.Clear
                                LiquidMaterial.Clear -> LiquidMaterial.Frosted
                                LiquidMaterial.Frosted -> LiquidMaterial.Adaptive
                                LiquidMaterial.Adaptive -> LiquidMaterial.Regular
                            }
                        }) { Text("Change glass material") }
                        Spacer(Modifier.height(8.dp))
                        Text("Next: connect Haze backdrop capture and glass rendering.")
                    }
                }
            }
        }
    }
}
