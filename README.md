# ScrollGuard

ScrollGuard is a native Android application built in Kotlin using Jetpack Compose. It helps users track and block short-form video consumption (Instagram Reels, YouTube Shorts, and Snapchat Spotlight) to improve focus and reduce compulsive scrolling.

## Features
- **Usage Tracking**: Monitors the number of reels/shorts viewed and total time spent.
- **Dynamic Blocking**: Overlays a block screen when short-form content is detected.
- **Configurable Quotas**: Set daily limits on the number of videos or time spent.
- **Schedule Blocking**: Block access during specific hours (e.g., work hours).
- **Local Data**: All tracking data is stored locally in a Room database; nothing leaves your device.
- **JSON-Driven Detection**: View-id patterns are stored in `assets/detection_config.json` for easy updates.

## Technical Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Storage**: Room Database
- **Background Tasks**: WorkManager
- **Core Mechanism**: AccessibilityService + SYSTEM_ALERT_WINDOW

## How to Build and Run
1. **Open in Android Studio**:
   - Open Android Studio.
   - Select "Open" and navigate to the `ScrollGuard` directory.
   - Wait for Gradle sync to complete.

2. **Build the APK**:
   - Go to `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
   - Once the build finishes, a notification will appear with a link to the APK location (usually `app/build/outputs/apk/debug/app-debug.apk`).

3. **Install on Device**:
   - Enable "Developer Options" and "USB Debugging" on your Android device.
   - Connect your device and run the app directly from Android Studio.
   - Alternatively, sideload the APK by copying it to your phone and enabling "Install unknown apps" for your file manager.

## Permissions Required
- **Accessibility Service**: Required to detect when you are watching short-form videos.
- **Display Over Other Apps**: Required to show the blocking overlay.

## Disclaimer
Resource-id matching for Instagram, YouTube, and Snapchat may break when these apps are updated. You can update the patterns in `app/src/main/assets/detection_config.json` to fix detection without changing the core logic.
