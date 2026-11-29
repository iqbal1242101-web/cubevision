# CubeVision AI — Android starter project

This is an Android Studio source project for the first CubeVision AI prototype.

## What works
- Android app shell for phones (min SDK 23)
- Selects a video from the gallery/files picker
- Reads the selected video and extracts six preview frames for inspection
- Clear-selection control

## Not implemented yet
- Automatic cube-face/sticker colour recognition
- Reconstructing and validating the 54-sticker cube state
- A Rubik's Cube solving algorithm and move-by-move animation

The app says this clearly in its interface; it does not claim a video has been solved.

## Build an APK
1. Install Android Studio on a computer.
2. Open this `CubeVisionAI` folder.
3. Let Gradle sync finish (Android Studio may download the Android Gradle Plugin).
4. Choose **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Find the output under `app/build/outputs/apk/debug/`.

This environment cannot compile or sign an Android APK, so the ZIP contains the editable Android Studio project, not an installable APK.
