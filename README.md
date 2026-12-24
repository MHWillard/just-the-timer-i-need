# Just The Timer I Need

A minimalist, quiet countdown timer for meditation. Every app I used for meditation always had some quirk that frustrated me in my desire to have a no-frills, useful timer, so I made my own. Uses Kotlin and Jetpack Compose, orchestrated through Visual Studio Code and Github Copilot, with testing done in Android Studio.

## Intended features in final version of app:

- Granular timer control for hours, minutes, and seconds.
- Play, pause, stop buttons.
- Light/dark mode toggle right on timer screen.
- End gong is gentle and at low volume.
- No ads, ever.

## Build and test

Use Android Studio, or run with Gradle and an Android SDK:

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

On Windows, use `gradlew.bat`.

Run the instrumented Compose touch test on a connected device or emulator:

```sh
./gradlew connectedDebugAndroidTest
```