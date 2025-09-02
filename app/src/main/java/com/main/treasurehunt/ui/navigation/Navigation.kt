package com.main.treasurehunt.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.main.treasurehunt.ui.screen.clue.ClueScreen
import com.main.treasurehunt.ui.screens.home.HomeScreen
import com.main.treasurehunt.ui.screens.treasure.TreasureScreen

object Routes {
    const val HOME = "home"
    const val CLUE = "clue"
    const val TREASURE = "treasure"
}

class Navigation {
    companion object {
        @Composable
        fun AppNavGraph(navController: NavHostController) {
            NavHost(
                navController = navController,
                startDestination = Routes.HOME
            ) {
                composable(Routes.HOME) {
                    HomeScreen(navController)
                }
                composable("${Routes.CLUE}/{id}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
                    ClueScreen(navController, id)
                }
                composable(Routes.TREASURE) {
                    TreasureScreen(navController)
                }
            }
        }
    }
}
