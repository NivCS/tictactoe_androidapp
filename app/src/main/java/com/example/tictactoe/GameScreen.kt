package com.example.tictactoe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun GameScreen(
    board: List<String>,
    status: String,
    gameOver: Boolean,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        ) {
            Text(text = status, style = MaterialTheme.typography.headlineMedium)
            // weight + aspectRatio: the largest square that fits, in portrait and landscape.
            Board(board, onCellClick, Modifier.weight(1f, fill = false).aspectRatio(1f))
            if (gameOver) {
                Button(onClick = onPlayAgain) {
                    Text("Play again")
                }
            }
        }
    }
}

@Composable
fun Board(board: List<String>, onCellClick: (Int) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (row in 0..2) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                for (column in 0..2) {
                    val index = row * 3 + column
                    Cell(
                        mark = board[index],
                        label = "Row ${row + 1}, column ${column + 1}",
                        onClick = { onCellClick(index) },
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                }
            }
        }
    }
}

@Composable
fun Cell(mark: String, label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        // Without this an empty cell has no name for screen readers.
        modifier = modifier.semantics { contentDescription = "$label $mark" },
        shape = MaterialTheme.shapes.medium,
        contentPadding = PaddingValues(0.dp),
    ) {
        Text(text = mark, style = MaterialTheme.typography.displaySmall)
    }
}

@Preview
@Composable
fun PlayingPreview() {
    MaterialTheme {
        GameScreen(listOf("X", "O", "X", "", "X", "", "O", "", ""), "O's turn", false, {}, {})
    }
}

@Preview
@Composable
fun WinPreview() {
    MaterialTheme {
        GameScreen(listOf("X", "O", "O", "", "X", "", "", "", "X"), "X wins!", true, {}, {})
    }
}

@Preview(widthDp = 800, heightDp = 360)
@Composable
fun DrawLandscapePreview() {
    MaterialTheme {
        GameScreen(listOf("X", "O", "X", "X", "O", "O", "O", "X", "X"), "It's a draw!", true, {}, {})
    }
}
