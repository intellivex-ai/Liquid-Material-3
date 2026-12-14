plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}
android {
    namespace = "dev.liquidmaterial.material3"
    compileSdk = 37
    defaultConfig { minSdk = 26 }
    buildFeatures { compose = true }
}
dependencies {
    implementation(platform(libs.compose.bom))
    api(libs.compose.material3)
    api(project(":liquid-core"))
    api(project(":liquid-glass"))
    implementation(libs.haze.glass.material3)
}
