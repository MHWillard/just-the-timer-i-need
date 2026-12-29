# Just The Timer I Need

A minimalist, quiet countdown timer for meditation. Every app I used for meditation always had some quirk that frustrated me in my desire to have a no-frills, useful timer, so I made my own. Uses Kotlin and Jetpack Compose, orchestrated through Visual Studio Code and Github Copilot, with UI testing done in Android Studio.

Gong sound effect from [Alexander Jauk](https://pixabay.com/sound-effects/film-special-effects-zen-gong-199844/) on Pixabay.

## Features

- Granular timer control for hours, minutes, and seconds.
- Play/pause and stop buttons.
- Light/dark mode toggle right on timer screen, with a bit of decreased contrast.
- End gong is gentle and at low volume.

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