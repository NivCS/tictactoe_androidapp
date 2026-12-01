package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                // The board is the only state. rememberSaveable keeps it when the phone rotates.
                var board by rememberSaveable { mutableStateOf(List(9) { "" }) }
                GameScreen(
                    board = board,
                    status = statusText(board),
                    gameOver = isGameOver(board),
                    onCellClick = { index ->
                        // Taken cells and taps after the game ended do nothing.
                        if (board[index] == "" && !isGameOver(board)) {
                            val newBoard = board.toMutableList()
                            newBoard[index] = currentPlayer(board)
                            board = newBoard
                        }
                    },
                    onPlayAgain = { board = List(9) { "" } },
                )
            }
        }
    }
}
