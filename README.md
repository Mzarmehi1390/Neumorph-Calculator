# Neumorph Calculator

Native Android calculator built with Kotlin and Jetpack Compose.

## Features
- Basic arithmetic, operator precedence, parentheses, percentage and live result preview
- Scientific functions: trigonometry, inverse trigonometry, logarithms, roots, powers and constants
- DEG/RAD mode
- Local calculation history (up to 100 records)
- Unit conversion: length, mass, time and volume
- Memory actions (M+, MR, MC), answer reuse and haptic feedback
- Automatic light/dark theme following Android system appearance
- Persian-first interface and RTL layout support

## Stack
Kotlin 2.5, Android Gradle Plugin 9, Jetpack Compose, Material 3, MVVM-style state holder, isolated expression evaluator, Gradle Kotlin DSL, JUnit.

## Build
Open in a recent Android Studio with JDK 17 and Android SDK 36. Run `gradle testDebugUnitTest` and `gradle assembleDebug`.

The CI workflow runs unit tests and creates a debug APK artifact. Verify on an emulator or physical Android device before release.
