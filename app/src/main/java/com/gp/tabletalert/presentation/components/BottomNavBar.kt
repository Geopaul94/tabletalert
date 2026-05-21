package com.gp.tabletalert.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.gp.tabletalert.presentation.navigation.Screen

private data class NavItem(val screen: Screen, val label: String)

@Composable
fun BottomNavBar(navController: NavController) {
    val items = listOf(
        NavItem(Screen.Home, "Home"),
        NavItem(Screen.AddMedicine, "Add"),
        NavItem(Screen.History, "History")
    )
    val backStack = navController.currentBackStackEntryAsState()
    val current = backStack.value?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = current == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = when (item.screen) {
                            Screen.Home -> Icons.Default.Home
                            Screen.AddMedicine -> Icons.Default.Add
                            Screen.History -> Icons.Default.DateRange
                        },
                        contentDescription = item.label
                    )
                },
                label = { Text(item.label) }
            )
        }
    }
}
