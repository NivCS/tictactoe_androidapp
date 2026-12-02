# Tic Tac Toe

A two-player Tic Tac Toe game for one Android phone, written in Kotlin with Jetpack Compose and Material 3. Course assignment A1.

**Demo video (1-3 minutes):** _link coming soon_

## Requirements

- Android Studio, which comes with its own JDK. Use that JDK: this project's Gradle (9.9.3) needs a recent one.
- Android SDK 37.
- An emulator or a phone with Android 7.0 or newer (minSdk 24).

## Run it from Android Studio

1. Open the project folder in Android Studio.
2. Wait for the Gradle sync to finish.
3. Pick an emulator or a connected phone, and press **Run**.

## Run it from the command line

Point `JAVA_HOME` to Android Studio's JDK. In PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
```

Then build the app:

```
./gradlew assembleDebug
```

The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

To install it, start an emulator or connect a phone, and run:

```
./gradlew installDebug
```

Then open **Tic Tac Toe** from the app drawer. In PowerShell, write `.\gradlew` instead of `./gradlew`.

## How to play

- X always goes first. The top of the screen shows whose turn it is.
- Tap an empty cell to place your mark.
- When someone gets three in a row, or the board is full, the result is shown with a **Play again** button.
- Rotating the phone keeps the game as it is.

## Project files

- `SPEC.md`: what the app does, in half a page.
- `CLAUDE.md`: the rules we gave the coding agent.
- `REVIEW_LOG.md`: mistakes the agent made and how we fixed them.
- `app/src/main/java/com/example/tictactoe/`:
  - `GameLogic.kt`: the game rules (whose turn, winner, draw).
  - `GameScreen.kt`: the screen (status text, board, Play again button).
  - `MainActivity.kt`: keeps the board and connects the rules to the screen.
