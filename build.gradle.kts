plugins {
    id("com.android.application") version "8.6.0" apply false
    id("com.android.library") version "8.6.0" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false  // ✅ versión estable actual
    id("com.google.devtools.ksp") version "2.0.21-1.0.26" apply false // ✅ KSP compatible con Kotlin 2.0.21
}
