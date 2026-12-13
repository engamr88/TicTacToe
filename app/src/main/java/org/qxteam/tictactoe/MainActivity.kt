package org.qxteam.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.qxteam.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TicTacToeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TTTScreen()
                }
            }
        }
    }
}

@Composable
fun TTTScreen() {
    // true: Player turn - False CPU turn
    val isPlayerTurn = remember { mutableStateOf(true) }

    // true: player move - false: CPU move - NULL: No MOVE
    val moves = remember {
        mutableStateListOf<Boolean?>(
            true,
            null,
            false,
            false,
            true,
            null,
            null,
            true,
            null
        )
    }
    Header(isPlayerTurn.value)
    Board(moves)

}

@Composable
fun Header(isPlayerTurn: Boolean) {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        val playerBoxColor = if (isPlayerTurn) Color.Blue else Color.LightGray
        val cpuBoxColor = if (isPlayerTurn) Color.LightGray else Color.Blue

        Box(
            modifier = Modifier
                .width(100.dp)
                .background(playerBoxColor)
        ) {

            Text(text = "Player", modifier = Modifier
                .padding(8.dp)
                .align(Alignment.Center))
        }

        Spacer(modifier = Modifier.width(50.dp))
        Box(
            modifier = Modifier
                .width(100.dp)
                .background(cpuBoxColor)
        ) {
            Text(text = "CPU", modifier = Modifier
                .padding(8.dp)
                .align(Alignment.Center))


        }

    }
}

fun Board(moves: List<Boolean?>) {

}

@Preview
@Composable
fun HeaderPreview() {
    Header(true)
}
