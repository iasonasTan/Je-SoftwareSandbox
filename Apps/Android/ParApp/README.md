# ParApp

ParApp is a small Android app for keeping a personal registry of names and tracking a checkbox for each one.

## Features

- Add names to a registry and remove them when they are no longer needed.
- View registered names on the Home screen and mark each one with a checkbox.
- Reset all checkboxes at once.
- Keep the name registry and checkbox states on the device between app launches.
- Switch between Home, Registry, and Info from the bottom navigation bar.

The registry is stored in the app's private internal storage; checkbox states use Android SharedPreferences. The data is local to the device and is not synced by the app.

## Requirements

- Android 7.0 (API 24) or later
- Android Studio with the Android SDK
- JDK 11 or a compatible JDK supported by the installed Android Gradle Plugin

## Build and run

Open this directory in Android Studio and run the `app` configuration on a device or emulator. Alternatively, from this directory run:

```sh
./gradlew installDebug
```

To build a debug APK without installing it:

```sh
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Project details

- Application ID: `com.je.parapp`
- Minimum Android version: API 24
- Written in Kotlin, using the Android Gradle Plugin and AndroidX/Material libraries
- Developer: Jason Tan
