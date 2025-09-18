# AppGiaoVat

Lightweight Android app (package: `t3h.demo.appgiaovat`) with user authentication (SignUp / LogIn / ForgotPassword) and a main activity — built with Kotlin, Retrofit/OkHttp and Coroutines.

This repository contains an Android application (minSdk 24, targetSdk 33) implemented in Kotlin. It includes basic authentication screens and networking plumbing to interact with an API (see `ApiResponse.kt` models). The project was built with the Android Gradle plugin and uses ViewBinding.

## Key facts

- ApplicationId / namespace: `t3h.demo.appgiaovat`
- Compile SDK: 33, Min SDK: 24
- Kotlin JVM target: 1.8
- Main activities: `SignUp` (launcher), `LogIn`, `ForgotPassword`, `MainActivity`
- Networking: Retrofit 2.9.0, OkHttp 4.9.1, Gson converter
- Concurrency: Kotlin Coroutines

## What is this about

The app appears to be a small classifieds/delivery-style application (name: "AppGiaoVat") with user registration and login flows. It includes data models for API responses and a login request. The manifest requests internet and location permissions, which implies the app likely accesses network services and location-based features in the main flow.

### Files of interest

- `app/src/main/java/t3h/demo/appgiaovat/activities/ApiResponse.kt` — data classes for API responses (StatusCode, Message, token, user info) and `LoginRequest`.
- `app/src/main/AndroidManifest.xml` — app activities, permissions, and launcher configuration.
- `app/build.gradle` — module configuration and dependencies (Retrofit, OkHttp, Coroutines, ViewBinding).

## Permissions

The manifest requests the following permissions (required at runtime where applicable):

- android.permission.INTERNET
- android.permission.ACCESS_FINE_LOCATION
- android.permission.ACCESS_COARSE_LOCATION
- android.permission.ACCESS_LOCATION_EXTRA_COMMANDS
- android.permission.ACCESS_NETWORK_STATE
- android.permission.READ_PHONE_STATE
- com.google.android.providers.gsf.permission.READ_GSERVICES

Note: Location permissions require runtime request on Android 6.0+ (minSdk 24 target is fine). Ensure you handle permission request flows in the UI.

## Build & Run (local)

Recommended: open the project in Android Studio (Electric Eel / Flamingo or later) and let it sync Gradle. Or use the Gradle wrapper from the project root.

Examples (from the repo root):

```bash
# build debug APK
./gradlew assembleDebug

# install on a connected device or emulator
./gradlew installDebug
```

If you prefer Android Studio, choose: File → Open → select this repository folder, then Run the app on an emulator or device.

## Suggested runtime checks

- Ensure an API base URL is configured (look for Retrofit setup files in the codebase).
- Grant location permission when prompted if the app needs location.
- Check logcat for networking errors or token/auth flows.

## Suggested small improvements (easy PR ideas)

- Add Kotlin Parcelize to `Data` if it needs to be passed between activities.
- Move API models into a `model` package and rename fields to use idiomatic Kotlin naming (e.g., `statusCode` instead of `StatusCode`) with `@SerializedName` for JSON mapping.
- Add a sample README screenshot and minimal `CONTRIBUTING.md`.

## GitHub blurb (short)

AppGiaoVat — Kotlin Android app with user authentication and networked backend integration (Retrofit + OkHttp + Coroutines). Includes SignUp/LogIn/ForgotPassword screens and a main activity. Minimum SDK 24, built with Android Gradle plugin.

## Suggested repository tags

android, kotlin, retrofit, okhttp, coroutines, viewbinding, gradle

---

If you want, I can also:

- produce a 1–2 line repository description for the GitHub “About” section,
- add a screenshot to the README and wire a sample API base URL config file,
- or refactor API models to use idiomatic Kotlin naming and add unit tests.
