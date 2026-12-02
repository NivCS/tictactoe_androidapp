package com.example.tictactoe

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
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
    // Landscape has little height, so the extra space above the text is only added in portrait.
    val isPortrait = LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT
    // The turn text uses the same color as that player's marks; the result uses the normal text color.
    val statusColor = when {
        gameOver -> MaterialTheme.colorScheme.onSurface
        currentPlayer(board) == "X" -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.tertiary
    }
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(start = 16.dp, top = 16.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = status,
                modifier = Modifier.padding(top = if (isPortrait) 24.dp else 0.dp),
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = statusColor,
            )
            // The board gets all the space that is left and sits in its middle.
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                // aspectRatio: the largest square that fits, in portrait and landscape.
                Card(modifier = Modifier.aspectRatio(1f)) {
                    Board(board, onCellClick, Modifier.fillMaxSize().padding(6.dp))
                }
            }
            // Always the same height, so the board doesn't move when the button appears.
            Box(modifier = Modifier.height(48.dp), contentAlignment = Alignment.Center) {
                if (gameOver) {
                    Button(onClick = onPlayAgain) {
                        Text("Play again")
                    }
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
    FilledTonalButton(
        onClick = onClick,
        // Without this an empty cell has no name for screen readers.
        modifier = modifier.semantics { contentDescription = "$label $mark" },
        shape = MaterialTheme.shapes.medium,
        contentPadding = PaddingValues(0.dp),
    ) {
        Text(
            text = mark,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold,
            color = if (mark == "X") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary,
        )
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
