# JARVIS — Android AI Assistant

A native Android assistant foundation for the JARVIS project.

## Current milestone
This repository now contains a minimal Java-based Android application and a GitHub Actions workflow that builds a debug APK. The current screen is a starter interface; voice recognition, wake-word detection, LLM integration, memory, and Android actions are planned features and are not yet implemented.

## Technology
- Java
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- Android compile SDK 35
- Minimum Android SDK 23

## Build
The GitHub Actions workflow **Android Debug APK** runs on pushes and pull requests to `main`. It builds with:

```bash
gradle assembleDebug
```

The APK is uploaded as the workflow artifact named `jarvis-debug-apk`.

## Project structure
- `app/src/main/java/com/jarvis/ai/MainActivity.java` — starter activity
- `app/src/main/AndroidManifest.xml` — app declaration
- `.github/workflows/android.yml` — automated APK build

## Privacy
JARVIS will not access messages, chats, microphone, or personal data without the required user permission and explicit user-controlled settings. No microphone permission or background listening is enabled in this starter milestone.
