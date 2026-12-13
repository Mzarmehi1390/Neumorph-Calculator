# Neumorph Calculator

Native Android calculator built with Kotlin and Jetpack Compose.

## Android support
- Minimum supported OS: Android 15 (API 35).
- Target SDK: Android 16 (API 36), the latest stable Android platform.
- Compile SDK: API 37 to support the current stable Compose libraries. Android 17 is currently beta, so the app does not target its beta runtime behavior yet.

## Features
- Basic arithmetic, operator precedence, parentheses, percentage and live result preview
- Scientific functions: trigonometry, inverse trigonometry, logarithms, roots, powers and constants
- DEG/RAD mode
- Local calculation history (up to 100 records)
- Unit conversion: length, mass, time and volume
- Memory actions (M+, MR, MC), answer reuse and haptic feedback
- Automatic light/dark theme following Android system appearance
- English, left-to-right interface
- One UI-style compact calculator in black, white and neon green: soft 3D silicone keycaps, quick press springs, toolbar glyphs and a scientific panel that hosts memory and DEG/RAD controls

## Stack
Kotlin, Android Gradle Plugin 9.5.0, Jetpack Compose BOM 2026.12.00, Material 3, MVVM-style state holder, isolated expression evaluator, Gradle Kotlin DSL and JUnit.

## Build
Open in Android Studio with JDK 17 and Android SDK 37 installed. Run `gradle testDebugUnitTest` and `gradle assembleDebug`.

The CI workflow runs unit tests and creates a debug APK artifact. Verify on an emulator or physical Android device before release.
