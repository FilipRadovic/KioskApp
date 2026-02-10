package com.frcoding.kioskapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.frcoding.kioskapp.presentation.menu_screen.MenuScreenRoot

@Composable
fun NavigationRoot(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = NavRoute.Menu.route
    ) {
        composable(NavRoute.Menu.route) {
            MenuScreenRoot()
        }
    }
}