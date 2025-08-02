package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.game.RPSGameScreen
import com.example.myapplication.game.TicTacToeScreen
import com.example.myapplication.game.MainMenuScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyGameApp()
        }
    }
}

@Composable
fun MyGameApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "menu") {
        composable("menu") { MainMenuScreen(navController) }
        composable("tictactoe") { TicTacToeScreen(navController) }
        composable("rps") { RPSGameScreen(navController) }
    }
}

@Composable
fun MainMenuScreen(navController: NavHostController) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Text("🎮 遊戲選單", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(32.dp))
        Button(onClick = { navController.navigate("tictactoe") }) {
            Text("⭕❌ 井字遊戲")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = { navController.navigate("rps") }) {
            Text("✌️ 剪刀石頭布")
        }
    }
}