# KMM / KMP Setup Guide

This project now has two modules:

- `app`: Android application UI
- `shared`: Kotlin Multiplatform shared code for Android and iOS

## How to structure the app

- Put business logic, models, networking, and repository code in `shared/src/commonMain`
- Put Android-specific implementations in `shared/src/androidMain`
- Put iOS-specific implementations in `shared/src/iosMain`
- Keep Android UI in `app`
- Build the iOS UI in Xcode with SwiftUI or UIKit, then call the shared Kotlin code from the generated framework

## Android workflow

1. Open the project in Android Studio
2. Sync Gradle
3. Run the `app` configuration on an emulator or device
4. Use `shared` for code you want to reuse on both platforms

## iOS workflow

1. Open the project on a Mac with Xcode installed
2. Build the shared framework with Gradle
3. Create an iOS app in Xcode
4. Add the generated shared framework to the iOS app
5. Call `Greeting().greet("iPhone")` from Swift to verify integration

## Typical folder usage

- `commonMain`: shared logic
- `androidMain`: Android-only code
- `iosMain`: iOS-only code
- `app`: Android screens and Android app entry point

## Next good steps

- Add shared data models
- Add Ktor for networking in `shared`
- Add SQLDelight or Room/KMP-friendly persistence
- Create the iOS app target in Xcode and connect it to the `shared` module

## Important note for this project

This project uses Android Gradle Plugin 9, so the shared module uses the newer `com.android.kotlin.multiplatform.library` plugin instead of the older `com.android.library` plugin. That is required for current KMP projects on AGP 9+.
