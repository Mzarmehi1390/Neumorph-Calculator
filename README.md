# Neumorph Calculator

A native Android calculator built with Kotlin and Jetpack Compose, styled with restrained neumorphic depth, soft keycaps and a black / white / neon-green palette.

## Features
- Basic arithmetic with operator precedence, parentheses, percentage and live result preview
- Scientific functions: trigonometry, inverse trigonometry, logarithms, roots, powers and constants
- DEG / RAD mode
- Local calculation history (up to 100 records)
- Unit conversion for length, mass, time and volume
- Memory actions (M+, MR, MC) and answer reuse
- Automatic light / dark appearance following Android system settings
- Responsive keypad sizing, tactile press animation and haptic feedback
- Native Kotlin + Jetpack Compose UI

## Platform and build
- Minimum Android: API 35
- Target SDK: API 36
- Compile SDK: API 37.1
- Java / Kotlin bytecode target: 17
- Current app version: 1.4.0 (versionCode 6)

Open the project in Android Studio with JDK 17 and Android SDK 37. Run:
```bash
gradle testDebugUnitTest
gradle assembleDebug
gradle assembleRelease
```

GitHub Actions runs unit tests and builds both APK variants. The debug APK is installable for testing. The release APK produced by CI is unsigned and must be signed with the app owner's release key before public distribution.

## Release checklist
1. Run the GitHub Actions workflow and confirm unit tests plus both APK build variants pass.
2. Install and exercise the debug APK on a physical Android device.
3. Sign the release APK with the project's private release keystore before publishing it.
4. Keep the keystore and signing credentials out of the repository.
