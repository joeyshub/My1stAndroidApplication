package com.example.myapplication.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun RPSGameScreen(navController: NavHostController) {
    var result by remember { mutableStateOf("") }
    val choices = listOf("剪刀", "石頭", "布")

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(onClick = { navController.popBackStack() }) {
            Text(text = "← 返回主選單")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "請選擇你的出拳：",
            fontSize = 20.sp,
            modifier = Modifier.padding(16.dp)
        )

        Row(horizontalArrangement = Arrangement.Center) {
            choices.forEach { userChoice ->
                Button(
                    onClick = {
                        val computer = choices.random()
                        result = judgeRPS(player = userChoice, computer = computer)
                    },
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text(text = userChoice)
                }
            }
        }

        if (result.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "結果：$result",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(24.dp)
            )
        }
    }
}

fun judgeRPS(player: String, computer: String): String {
    return if (player == computer) {
        "平手！你和電腦都出 $player"
    } else if (
        (player == "剪刀" && computer == "布") ||
        (player == "石頭" && computer == "剪刀") ||
        (player == "布" && computer == "石頭")
    ) {
        "你贏了！你出 $player, 電腦出 $computer"
    } else {
        "你輸了！你出 $player, 電腦出 $computer"
    }
}
