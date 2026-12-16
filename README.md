# MSA Tank Assault

Standalone Android tank battle game with a campaign mode.

## Android build

The Android project is in `android/`. It targets Android 14 (API 34), supports Android 7.0+ (API 24), and uses Java 17 with Android Gradle Plugin 8.7.3.

GitHub Actions builds a debug APK on pushes to `main` and on manual runs:

1. Open the **Actions** tab.
2. Select **Tank Assault Android APK**.
3. Choose **Run workflow**.
4. Download `tank-assault-android-debug` from the completed run's Artifacts section.

The debug APK is for testing. A signed release APK for store submission requires a separately configured signing keystore and encrypted GitHub Actions secrets. No signing keys or passwords belong in this public repository.
