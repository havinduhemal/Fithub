# Fithub

Fithub is a native Android fitness app prototype. It brings workout cards and fitness tips together with local sign-up, sign-in, and an in-app map.

## Features

- **Home** shows recommended tips, workout classes, and beginner workout cards.
- **Discover** displays workout cards with sample durations and exercise counts. The content is bundled with the app.
- **Sign up and sign in** work with an on-device SQLite database. Use a demo username and password because this prototype stores passwords as plain text.
- **Map** opens from the **Report** tab and can show the device's location when location permission is granted.

## Tech stack

| Area | Technology |
| --- | --- |
| Android app | Java, XML layouts, AndroidX, Material Components |
| Local database | SQLite via `SQLiteOpenHelper` |
| Map and location | Maps SDK for Android, Google Play services Location, Dexter |
| Build | Android Gradle Plugin 8.3.1, Gradle Wrapper 8.4 |

## Run locally

1. Download or clone this repository and open the project root in Android Studio.
2. Use JDK 17 for Gradle, install Android SDK 34, and sync the project. Use a device or emulator running Android 7.0 (API 24) or later. For the map, use a device or emulator with Google Play services.
3. For the map demo, enable **Maps SDK for Android** in your Google Cloud project. Create a restricted key for the app's package (`com.s92069040.fithub`) and the SHA-1 fingerprint of your signing certificate. See the [Google Maps setup guide](https://developers.google.com/maps/documentation/android-sdk/get-api-key).
4. In your local copy, set the `my_api_key` string in `app/src/main/res/values/strings.xml`. Keep a placeholder such as `YOUR_MAPS_API_KEY` in the version you commit.
5. Run the `app` configuration. Create a demo account, sign in, then open **Home** and **Discover**. To try the map, open **Report** and grant location permission.

## Build a debug APK

From the project root on Windows, run the following command.

```powershell
.\gradlew.bat assembleDebug
```

Gradle writes the APK to `app/build/outputs/apk/debug/app-debug.apk`.
