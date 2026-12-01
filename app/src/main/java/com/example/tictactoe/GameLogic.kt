package com.example.tictactoe

// The board is 9 cells, row by row: index = row * 3 + column. Each cell is "", "X" or "O".

// Every row, column and diagonal that wins.
val winningLines = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
    listOf(0, 4, 8), listOf(2, 4, 6),                   // diagonals
)

// X starts, so it is X's turn whenever both players have made the same number of moves.
fun currentPlayer(board: List<String>): String {
    val xCount = board.count { it == "X" }
    val oCount = board.count { it == "O" }
    return if (xCount == oCount) "X" else "O"
}

// Returns "X" or "O" if that player has three in a line, otherwise null.
fun winner(board: List<String>): String? {
    for (line in winningLines) {
        val mark = board[line[0]]
        if (mark != "" && mark == board[line[1]] && mark == board[line[2]]) {
            return mark
        }
    }
    return null
}

// A draw is a full board with no winner. Checking the winner first means a win on the ninth move is a win.
fun isDraw(board: List<String>): Boolean = winner(board) == null && board.none { it == "" }

fun isGameOver(board: List<String>): Boolean = winner(board) != null || isDraw(board)

fun statusText(board: List<String>): String {
    val win = winner(board)
    return when {
        win != null -> "$win wins!"
        isDraw(board) -> "It's a draw!"
        else -> "${currentPlayer(board)}'s turn"
    }
}
