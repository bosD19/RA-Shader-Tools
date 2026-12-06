# R-A Shader Tools — NBA 2K20 Edition

## Build APK with GitHub Actions from an Android phone

1. Create a GitHub repository named `RA-Shader-Tools`.
2. Upload the **contents** of this project ZIP to the repository root (not the ZIP file itself).
3. Make sure `.github/workflows/build-apk.yml` is included.
4. Commit the files to the `main` branch.
5. Open the repository's **Actions** tab.
6. Select **Build R-A Shader APK** and press **Run workflow** if it has not started automatically.
7. Wait for the workflow to show a green check.
8. Open the completed workflow run, scroll to **Artifacts**, and download `R-A-Shader-Tools-debug`.
9. Extract the downloaded artifact ZIP. Install `app-debug.apk` on your Android phone.

## Build contents
- User-provided original R-A logo
- Red/black Android WebView UI
- Floating R-A control bubble for use over other Android apps
- System-wide screen brightness control (requires Android "Display over other apps" and "Modify system settings" permissions)
- Preset sliders and JSON import/export for the other graphics values
- Preset profiles, local save, JSON import/export

## Important limitation
The floating brightness control changes Android's system screen brightness and therefore also affects NBA 2K20 and other apps. Contrast, saturation, sharpness, vibrance, gamma and bloom are currently preset values only; they do not alter other apps or the game's rendering. A no-root overlay cannot directly replace another app's GPU rendering pipeline.

## Build environment
- JDK 17
- Android SDK Platform 35
- Android Gradle Plugin 8.6.1
- Gradle 8.9
