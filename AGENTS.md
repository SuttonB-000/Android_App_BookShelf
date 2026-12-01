# Repository Guidelines

## Project Structure & Module Organization

This single-module Android app keeps Kotlin code in `app/src/main/java/com/example/bookshelf`, with the activity and Compose UI in `ui` and themes in `ui/theme`. Network, repository, and model code belong in `data/network`, `data/repository`, and `model` respectively. Resources and the manifest are in `app/src/main/res` and `app/src/main/AndroidManifest.xml`. JVM and device tests live in `app/src/test` and `app/src/androidTest`. Gradle configuration is in the root and `app/build.gradle.kts`; dependency versions are in `gradle/libs.versions.toml`.

## Project Goals & Architecture

This app follows the Android Basics with Compose [Bookshelf codelab](https://developer.android.com/codelabs/basic-android-kotlin-compose-bookshelf), which builds an app that retrieves book data and displays book cover images from the Google Books API. Keep network access, data handling, and UI responsibilities separated as the app grows: use a repository to expose data to the UI, a ViewModel to load data and expose screen state, and Compose screens to render that state. Network requests should run asynchronously with Kotlin coroutines; use Retrofit for API calls and Coil for remote cover images when implementing the codelab features. Include clear loading, success, and error states, and avoid making requests directly from composables.

## Build, Test, and Development Commands

Use the Gradle wrapper:

- `./gradlew assembleDebug` builds a debug APK.
- `./gradlew testDebugUnitTest` runs local JVM tests.
- `./gradlew connectedDebugAndroidTest` runs instrumentation tests on a connected device or emulator.
- `./gradlew installDebug` installs the debug build on a connected device.

On Windows, use `gradlew.bat`; Android tasks require a configured SDK.

## Coding Style & Naming Conventions

Use four-space indentation and package `com.example.bookshelf`. Name classes and composables in `UpperCamelCase`; functions and properties in `lowerCamelCase`; Android resource files in lowercase `snake_case`. Keep composables focused, accept `Modifier` where appropriate, and place shared styling in `ui/theme`. No formatter or linter is configured.

## Testing Guidelines

Use JUnit in `app/src/test` for JVM logic and AndroidJUnitRunner in `app/src/androidTest` for device or Compose behavior. Name test classes with a `Test` suffix and methods for the behavior tested. Device tests require an emulator or connected device.

## Commit & Pull Request Guidelines

Git history is unavailable, so use concise imperative commit subjects, such as `Add book detail screen`. Pull requests should summarize changes, link related issues, include UI screenshots when relevant, and report build/test tasks run.

## Configuration Notes

Do not commit machine-specific SDK paths or local secrets. Keep environment-specific settings in local, ignored configuration files and shared project settings in Gradle files.
