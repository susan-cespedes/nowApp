package com.susan.nowapp.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Olvidepass : Screen("olvidepass")



}