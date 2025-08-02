package com.example.myapplication.game

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent { TicTacToeScreen() }
//    }
//}

@Composable
fun TicTacToeScreen(navController: NavHostController) {
    var board by remember { mutableStateOf(Array<Char?>(9) { null }) }
    var currentPlayer by remember { mutableStateOf('X') }
    var winner by remember { mutableStateOf<Char?>(null) }
    var isDraw by remember { mutableStateOf(false) }
    var xWins by remember { mutableStateOf(0) }
    var oWins by remember { mutableStateOf(0) }
    var draws by remember { mutableStateOf(0) }


    fun checkWinner(b: Array<Char?>): Char? {
        val lines = arrayOf(
            intArrayOf(0,1,2), intArrayOf(3,4,5), intArrayOf(6,7,8), // rows
            intArrayOf(0,3,6), intArrayOf(1,4,7), intArrayOf(2,5,8), // cols
            intArrayOf(0,4,8), intArrayOf(2,4,6)                      // diags
        )
        for (line in lines) {
            val (a, c, d) = line
            if (b[a] != null && b[a] == b[c] && b[a] == b[d]) return b[a]
        }
        return null
    }

    fun handleTap(index: Int) {
        if (board[index] != null || winner != null || isDraw) return
        val newBoard = board.copyOf()
        newBoard[index] = currentPlayer
        board = newBoard

        val w = checkWinner(newBoard)
        if (w != null) {
            winner = w
            if (w == 'X') xWins += 1
            if (w == 'O') oWins += 1
        } else if (newBoard.all { it != null }) {
            isDraw = true
            draws += 1
        } else {
            currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
        }
    }

    fun reset() {
        board = Array(9) { null }
        currentPlayer = 'X'
        winner = null
        isDraw = false
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize().padding(16.dp)
            ) {
                Text(
                    text = "X 勝: $xWins   O 勝: $oWins   平手: $draws",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = when {
                        winner != null -> "玩家 ${winner} 勝利！"
                        isDraw -> "平手！"
                        else -> "輪到玩家：$currentPlayer"
                    },
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                BoardGrid(board = board, onTap = ::handleTap)

                Spacer(Modifier.height(24.dp))
                Button(onClick = { reset() }) {
                    Text("重新開始")
                }
            }
        }
    }
}

@Composable
fun BoardGrid(board: Array<Char?>, onTap: (Int) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        for (row in 0 until 3) {
            Row {
                for (col in 0 until 3) {
                    val index = row * 3 + col
                    Cell(
                        symbol = board[index],
                        onClick = { onTap(index) },
                        modifier = Modifier
                            .size(96.dp)
                            .padding(6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun Cell(symbol: Char?, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol?.toString() ?: "",
            fontSize = 40.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )
    }
}
