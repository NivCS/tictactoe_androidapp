# A1 Tic Tac Toe

> Assignment 1 brief. Mobile Application Development (681180), Colman College, 2026-27 Fall semester. Lecturer: Tal Zion. Android with Jetpack Compose and agentic development with Claude Code. Pairs · Out after L4 · Due Thursday night (23:59), last week of the semester · Stands alone. This file is the whole brief as text, for coding agents.

How to use it: put this file in your project and ask your agent, for example "Read llms.txt and turn the requirements into a checklist for SPEC.md" or "Which grading points does my app not meet yet?". The brief is the reference: if the agent and the brief disagree, the brief wins. You must still understand every line you submit.

[Image: Tic Tac Toe in Jetpack Compose]

Build a Tic Tac Toe game in Jetpack Compose.

- The game is for two players on one Android device.
- The first player is **X**, the second is **O**. Show whose turn it is.
- When the game ends, show the result (X wins, O wins, or a draw) and a **Play again** button.
- Rotating the phone mid-game must not reset the board.

Compose and Material 3 only, no XML layouts.

Plus the three files every assignment has: `SPEC.md`, `CLAUDE.md`, `REVIEW_LOG.md` (see How to work).

## How to work

Use Claude Code (or any agent) as much as you like, but you must understand every line you submit. Every assignment repo has three short files besides the code:

- `SPEC.md`: what you are building, in half a page. Commit it before the first code.
- `CLAUDE.md`: the rules you give the agent for this project (stack, Compose only, what it must not do).
- `REVIEW_LOG.md`: at least **3** things the agent got wrong, how you noticed, and how you fixed it.

## How to submit

- A private GitHub repo, the lecturer invited, with a git tag `a1` / `a2` / `a3` / `a4` on the submitted commit.
- `README.md` with how to run it and a link to a 1-3 minute screen recording (not the video file).
- The course AI declaration form.
- It builds (`./gradlew assembleDebug`). No secrets in git (`google-services.json`, keys).

## Grading

| Part | Points |
| --- | --- |
| The app works as described | 60 |
| Code written the way it was taught in class | 25 |
| `SPEC.md`, `CLAUDE.md` and `REVIEW_LOG.md` | 15 |

You may be asked to explain any line of your code without the agent. A pair that can't gets at most 50. Late: -10 points per day, up to 3 days.
