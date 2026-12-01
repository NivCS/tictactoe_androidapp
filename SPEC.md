# SPEC: Tic Tac Toe

A Tic Tac Toe game for two players sharing one Android device. Kotlin, Jetpack Compose and Material 3 only, no XML layouts.

## Screen

One screen, always showing:

- **Status text:** "X's turn" or "O's turn" during play; "X wins!", "O wins!" or "It's a draw!" at the end.
- **Board:** a 3x3 grid of tappable cells.
- **Play again button:** shown only when the game has ended.

Everything must fit and be usable in both portrait and landscape.

## Rules

1. The first player is X and always starts; the second is O. Turns alternate.
2. Tapping an empty cell places the current player's mark.
3. Tapping a taken cell, or any cell after the game has ended, does nothing.
4. Three equal marks in a row, column or diagonal win, including on the ninth move.
5. A full board with no winner is a draw.
6. Play again clears the board and X starts.

## State

- The only stored state is the board: 9 cells, each empty, X or O.
- Whose turn it is and the result are calculated from the board.
- The board is kept with `rememberSaveable`, so rotation does not reset the game.

## Out of scope

Computer opponent, online play, score history, player names, undo.

## Done when

- [ ] X wins, O wins and a draw each show the right result and Play again.
- [ ] A win on the ninth move shows as a win, not a draw.
- [ ] Taps on taken cells, and taps after the end, change nothing.
- [ ] Rotating mid-game keeps the marks and turn; rotating after the end keeps the result.
- [ ] Play again starts an empty board with X's turn.
- [ ] `./gradlew assembleDebug` succeeds.
