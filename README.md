# Student Portal App (Native Android)

This project is a native Android application built with **Kotlin** and **Jetpack Compose**. It is NOT a Next.js web application, so it does not use or require Capacitor. 

## Build Android APK

Since this is a native Android project, you can build the APK directly using Android's native build system (Gradle).

### Generating a Debug APK

To generate a debug APK, run the following command in the project root:

```bash
gradle assembleDebug
```

The generated APK will be located at:
`app/build/outputs/apk/debug/app-debug.apk`

Note: A copy of the debug APK has already been generated and is available in the `APK_DOWNLOAD` directory in this workspace.

### Generating a Release APK

To generate a release APK (requires keystore configuration):

```bash
gradle assembleRelease
```

The generated release APK will be located at:
`app/build/outputs/apk/release/app-release.apk`
