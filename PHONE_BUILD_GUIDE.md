# Build CubeVision AI using only your phone

This project includes a GitHub Actions cloud build workflow.

1. In your phone browser, sign in to GitHub and create a new repository.
2. Upload the contents of this ZIP to the repository (including the hidden `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build CubeVision AI APK**.
5. Tap **Run workflow** and wait for the run to finish.
6. Open the completed run and download the `CubeVisionAI-debug-apk` artifact.
7. Extract the downloaded artifact ZIP; it contains `app-debug.apk`.
8. Open the APK and follow Android's install prompts. Only install APKs from projects you trust.

Notes:
- This is an unsigned debug APK, suitable for testing on your own device.
- GitHub account sign-in and cloud build are required.
- This starter app selects a video and extracts preview frames. It does not yet automatically recognize cube stickers or solve the cube.
