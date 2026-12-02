# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

University assignment A1: a two-player, single-device Tic Tac Toe Android app. `a1-llms.txt` is the full brief. If anything here or in `SPEC.md` disagrees with it, the brief wins.

Required behavior:

- X always moves first; show whose turn it is.
- When the game ends, show "X wins", "O wins" or a draw, plus a **Play again** button.
- Rotating the phone mid-game must not reset the board, the turn, or the result.

## Stack rules

- Kotlin only, UI in Jetpack Compose with Material 3 (`androidx.compose.material3`) only.
- No XML layouts, Views, Fragments, view/data binding, `AndroidView`, or Material 2 (`androidx.compose.material`). The only XML allowed is what Android itself needs (`AndroidManifest.xml`, `res/values`, launcher icons).
- Build through the Gradle wrapper (`gradlew`), never a system Gradle. Build scripts are Kotlin DSL (`*.gradle.kts`).
- Do not add features or dependencies the brief does not need (AI opponent, networking, database, DI, navigation, score history) unless asked.

## Assignment rules that affect how you work

- `SPEC.md` (half a page) must be committed before the first code. Do not scaffold the app or write code until it is.
- The students must be able to explain every line without the agent, and 25 points are for code written the way it was taught in class. Prefer the simplest idiomatic Compose, and ask before introducing an API or pattern not already used in the repo.
- `REVIEW_LOG.md` needs at least 3 real agent mistakes: what was wrong, how it was noticed, how it was fixed. When the user catches a mistake of yours, offer to record it. Never invent entries.
- `README.md` must say how to run the app and link to a 1-3 minute screen recording. Do not commit the video.
- The submitted commit is tagged `a1` and must pass `./gradlew assembleDebug`. Only tag when asked.

## Architecture

Single `app` module, package `com.example.tictactoe`.

- `GameLogic.kt`: the rules as plain functions of the board (`currentPlayer`, `winner`, `isDraw`, `isGameOver`, `statusText`). The turn and the result are calculated from the board, never stored.
- `MainActivity.kt`: sets the theme and holds the board, the only state, in `rememberSaveable` so rotation keeps it. It passes the board and the values calculated by `GameLogic` to `GameScreen`, and handles the cell clicks and Play again.
- `GameScreen.kt` is stateless UI (`GameScreen`, `Board`, `Cell`): data goes in, clicks come out as lambdas. The board is 9 strings (`"X"`, `"O"` or `""`), index = row * 3 + column.

Version constraints:

- AGP 9 compiles Kotlin itself: do not add the `org.jetbrains.kotlin.android` plugin.
- The installed SDK is 37.0. Compose BOM `2026.11.01` requires 37.1, so the BOM stays at `2026.09.00`.
- Keep `!gradle/wrapper/gradle-wrapper.jar` in `.gitignore`, after `*.jar`.

## Commands

On the original dev machine `JAVA_HOME` points to JDK 16, which is too old for current AGP. Use the JDK bundled with Android Studio (JDK 25 there, so Gradle must be 9.1 or newer). In PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
```

In PowerShell use `.\gradlew`; in Git Bash use `./gradlew`.

```
./gradlew assembleDebug                # build, required for submission
./gradlew installDebug                 # install on a running device/emulator
./gradlew lintDebug                    # Android lint
./gradlew testDebugUnitTest            # JVM unit tests
./gradlew testDebugUnitTest --tests "<package>.<TestClass>.<testMethod>"
./gradlew connectedDebugAndroidTest    # instrumented tests, need a device/emulator
```
