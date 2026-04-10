package com.example.chatbot_adm_app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {
    Box(
        modifier = androidx.compose.ui.Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Teeside ChatBot", fontSize = 30.sp)
    }

    LaunchedEffect(Unit) {
        delay(2010) // 2-second splash
        navController.navigate("home") {
            popUpTo("splash") { inclusive = true } // Code remove splashScreen from back stack
        }
    }
}