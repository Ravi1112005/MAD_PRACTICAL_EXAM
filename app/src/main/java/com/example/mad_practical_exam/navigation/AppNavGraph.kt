package com.example.mad_practical_exam.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mad_practical_exam.screens.AnimationScreen
import com.example.mad_practical_exam.screens.MainScreen

sealed class Screen(val route: String) {
    object Main : Screen("main_screen")
    object Animation : Screen("animation_screen")
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Main.route) {
        composable(Screen.Main.route) {
            MainScreen(navController = navController)
        }
        composable(Screen.Animation.route) {
            AnimationScreen(navController = navController)
        }
    }
}
