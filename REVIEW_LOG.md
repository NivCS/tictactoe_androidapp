# Review log

Mistakes the coding agent made while building this app, how we noticed them, and how we fixed them.

## 1. The screen jumped up when the game ended

**What was wrong:** In the first version of `GameScreen`, the agent centered the status text, the board and the button vertically as one group (`Arrangement.spacedBy(16.dp, Alignment.CenterVertically)`). The **Play again** button was only added when the game ended. That made the group taller, so it was centered again and everything moved up a little.

**How we noticed:** While playing on the emulator, we saw the whole screen jump up as soon as a game ended.

**How it was fixed:** The status text now sits at the top, and the board is in a `Box` with `weight(1f)` that takes the space left in the middle. The button is inside a `Box(Modifier.height(48.dp))` that is always on screen, even when it is empty, so its space is kept from the start (`GameScreen.kt`). We checked on the emulator that the board stays in the same place before and after a win, and after rotating the phone.
