package com.example.lab_4.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lab_4.ui.screens.*
import com.example.lab_4.ui.viewmodel.CityViewModel

/**
 * Главный граф навигации приложения
 */
@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: CityViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            route = Screen.PlaceDetail.route,
            arguments = listOf(
                navArgument("placeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId") ?: 0
            PlaceDetailScreen(
                navController = navController,
                placeId = placeId,
                viewModel = viewModel
            )
        }

        composable(route = Screen.About.route) {
            AboutScreen(navController = navController)
        }

        composable(route = Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }

        composable(route = Screen.Favorites.route) {
            FavoritesScreen(navController = navController, viewModel = viewModel)
        }
    }
}
