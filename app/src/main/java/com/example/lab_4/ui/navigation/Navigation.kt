package com.example.lab_4.ui.navigation

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.example.lab_4.ui.viewmodel.CityViewModel

/**
 * Маршруты навигации
 */
sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Category : Screen("category/{categoryId}") {
        fun createRoute(categoryId: String) = "category/$categoryId"
    }
    data object PlaceDetail : Screen("place/{placeId}") {
        fun createRoute(placeId: Int) = "place/$placeId"
    }
    data object About : Screen("about")
    data object Settings : Screen("settings")
    data object Favorites : Screen("favorites")
}

/**
 * Extension функция для навигации к экрану категории
 */
fun NavHostController.navigateToCategory(categoryId: String) {
    navigate(Screen.Category.createRoute(categoryId)) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

/**
 * Extension функция для навигации к экрану деталей места
 */
fun NavHostController.navigateToPlaceDetail(placeId: Int) {
    navigate(Screen.PlaceDetail.createRoute(placeId))
}

/**
 * Extension функция для навигации к экрану
 */
fun NavHostController.navigateToScreen(screen: Screen) {
    navigate(screen.route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
