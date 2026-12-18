package org.qxteam.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.qxteam.tictactoe.ui.theme.TicTacToeTheme
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

enum class Win {
    PLAYER, CPU, DRAW
}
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
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null
        )
    }
    val win = remember { mutableStateOf<Win?>(null) }

    fun resetGame() {
        moves.forEachIndexed { index, _ ->
            moves[index] = null
        }

        win.value = null

    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.teal_700))
            .padding(top = 70.dp, bottom = 8.dp, start = 4.dp, end = 4.dp)
    ) {
        Text(
            text = "TIC TAC TOE GAME",
            modifier = Modifier.padding(8.dp),
            fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            fontWeight = FontWeight.Bold,
            style = TextStyle(
                color = colorResource(
                    R.color.gold
                )
            )
        )
        Header(isPlayerTurn.value)
        Board(moves) { offset ->
            val stillValidMoves = moves.any { it == null }
            if (stillValidMoves && win.value == null) {
                val xPointer = (offset.x / 333).toInt()
                val yPointer = (offset.y / 333).toInt()

                val locationOnMoves = yPointer * 3 + xPointer

                if (moves[locationOnMoves] == null && isPlayerTurn.value) {
                        moves[locationOnMoves] = true
                        isPlayerTurn.value = false
                    win.value = checkEndGame(moves)
                }
            }
        }

        if (!isPlayerTurn.value) {
            if (moves.any { it == null } && win.value == null) {
                CircularProgressIndicator(modifier = Modifier.padding(16.dp), color = Color.Red)
                val coroutineScope = rememberCoroutineScope()
                LaunchedEffect(Unit) {
                    coroutineScope.launch {
                        delay(1500L.milliseconds)
                        while (true) {
                            val i = Random.nextInt(9)
                            if (moves[i] == null) {
                                moves[i] = false
                                isPlayerTurn.value = true
                                win.value = checkEndGame(moves)
                                break
                            }
                        }
                    }
                }
            }
        }

        if (win.value != null) {
            when (win.value) {
                Win.PLAYER -> {
                    Text(
                        text = "Player has won...",
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp,
                        modifier = Modifier.padding(4.dp),
                        color = Color.Red
                    )
                }

                Win.CPU -> {
                    Text(
                        text = "CPU has won...",
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp,
                        modifier = Modifier.padding(4.dp),
                        color = Color.Red
                    )
                }

                Win.DRAW -> {
                    Text(
                        text = "Gamed Ended with DRAW...",
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp,
                        modifier = Modifier.padding(4.dp),
                        color = Color.Red
                    )
                }

                null -> {}
            }
            Button(
                modifier = Modifier.padding(4.dp),
                shape = RoundedCornerShape(20f),
                colors = ButtonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Gray
                ),
                onClick = { resetGame() }
            ) {
                Text(text = "Restart Game", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }

}

fun checkEndGame(moves: List<Boolean?>): Win? {
    var win: Win? = null

    if ((moves[0] == true && moves[1] == true && moves[2] == true) || (moves[3] == true && moves[4] == true && moves[5] == true) || (moves[6] == true && moves[7] == true && moves[8] == true) || (moves[0] == true && moves[3] == true && moves[6] == true) || (moves[1] == true && moves[4] == true && moves[7] == true) || (moves[2] == true && moves[5] == true && moves[8] == true) || (moves[0] == true && moves[4] == true && moves[8] == true) || (moves[2] == true && moves[4] == true && moves[6] == true)) {
        win =
            Win.PLAYER
    }
    if ((moves[0] == false && moves[1] == false && moves[2] == false) || (moves[3] == false && moves[4] == false && moves[5] == false) || (moves[6] == false && moves[7] == false && moves[8] == false) || (moves[0] == false && moves[3] == false && moves[6] == false) || (moves[1] == false && moves[4] == false && moves[7] == false) || (moves[2] == false && moves[5] == false && moves[8] == false) || (moves[0] == false && moves[4] == false && moves[8] == false) || (moves[2] == false && moves[4] == false && moves[6] == false)) {
        win =
            Win.CPU
    }
    if (win == null && moves.any { it == null }) {
        win = null
    } else if (win == null && moves.all { it != null }) {
        win = Win.DRAW
    }
    return win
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

@Composable
fun Board(moves: List<Boolean?>, onTap: (Offset) -> Unit) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(32.dp)
            .background(Color.LightGray)
            .pointerInput(Unit) {
                detectTapGestures(onTap = onTap)
            }
    ) {

        Column(modifier = Modifier.fillMaxSize(1f), verticalArrangement = Arrangement.SpaceEvenly) {

            Row(
                modifier = Modifier
                    .height(2.dp)
                    .fillMaxWidth(1f)
                    .background(Color.Black)
            ) { }
            Row(
                modifier = Modifier
                    .height(2.dp)
                    .fillMaxWidth(1f)
                    .background(Color.Black)
            ) { }

        }

        Row(modifier = Modifier.fillMaxSize(1f), horizontalArrangement = Arrangement.SpaceEvenly) {

            Column(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight(1f)
                    .background(Color.Black)
            ) { }
            Column(
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight(1f)
                    .background(Color.Black)
            ) { }

        }

        Column(modifier = Modifier.fillMaxSize(1f)) {
            for (i in 0..2) {
                Row(modifier = Modifier.weight(1f)) {
                    for (j in 0..2) {
                        Column(modifier = Modifier.weight(1f)) {
                           GetComposableFromMove(moves[i*3+j])
                        }
                    }
                }
            }
        }

    }
}

@Composable
fun GetComposableFromMove(move: Boolean?) {
    when (move) {
        true -> Image(
            painter = painterResource(R.drawable.ic_x),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(1f),
            colorFilter = ColorFilter.tint(Color.Blue)
        )

        false -> Image(
            painter = painterResource(R.drawable.ic_o), contentDescription = null,
            modifier = Modifier.fillMaxSize(1f),
            colorFilter = ColorFilter.tint(Color.Red)
        )

        null -> Image(
            painter = painterResource(R.drawable.ic_null),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(1f)
        )

    }
}

@Preview
@Composable
fun HeaderPreview() {
    TTTScreen()
}
