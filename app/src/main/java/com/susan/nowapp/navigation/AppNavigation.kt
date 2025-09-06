package com.susan.nowapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.susan.nowapp.features.login.presentation.LoginScreen
import com.susan.nowapp.features.olvidepass.presentation.OlvidepassScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onForgotPassword = {
                    navController.navigate(Screen.Olvidepass.route)
                },

            )
        }
        composable(Screen.Olvidepass.route) {
            OlvidepassScreen(navController = navController)
        }
    }
}