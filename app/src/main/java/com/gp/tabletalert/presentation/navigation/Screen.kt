package com.gp.tabletalert.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddMedicine : Screen("add_medicine")
    object History : Screen("history")
}
