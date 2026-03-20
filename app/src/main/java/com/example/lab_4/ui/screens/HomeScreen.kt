package com.example.lab_4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lab_4.ui.components.CityBottomNavigation
import com.example.lab_4.ui.components.CityNavigationDrawer
import com.example.lab_4.ui.components.CityTopAppBar
import com.example.lab_4.ui.components.PlacesList
import com.example.lab_4.ui.navigation.Screen
import com.example.lab_4.ui.navigation.navigateToPlaceDetail
import com.example.lab_4.ui.navigation.navigateToScreen
import com.example.lab_4.ui.viewmodel.CityViewModel

/**
 * Главный экран приложения с Drawer и Bottom Navigation
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: CityViewModel
) {
    var currentBottomNavRoute by remember { mutableStateOf("home") }

    CityNavigationDrawer(
        isOpen = viewModel.drawerOpened,
        onDismissRequest = { viewModel.closeDrawer() },
        onCategorySelected = { categoryId ->
            viewModel.selectCategory(categoryId)
            when {
                categoryId == "about" -> navController.navigateToScreen(Screen.About)
                categoryId == "settings" -> navController.navigateToScreen(Screen.Settings)
                else -> {
                    currentBottomNavRoute = "category/$categoryId"
                    navController.navigateToScreen(Screen.Home)
                }
            }
        },
        currentCategoryId = viewModel.selectedCategoryId
    ) {
        Scaffold(
            topBar = {
                val title = when {
                    viewModel.selectedCategoryId == "all" -> "Санкт-Петербург"
                    else -> viewModel.selectedCategoryId.replaceFirstChar { it.uppercase() }
                }
                CityTopAppBar(
                    title = title,
                    onMenuClick = { viewModel.toggleDrawer() }
                )
            },
            bottomBar = {
                CityBottomNavigation(
                    items = listOf(
                        Triple("home", "Главная", Icons.Default.Home),
                        Triple("favorites", "Избранное", Icons.Default.Favorite),
                        Triple("about", "О приложении", Icons.Default.Info)
                    ),
                    currentRoute = currentBottomNavRoute,
                    onItemSelected = { route ->
                        currentBottomNavRoute = route
                        when {
                            route == "home" -> {
                                viewModel.selectCategory("all")
                                navController.navigateToScreen(Screen.Home)
                            }
                            route == "favorites" -> {
                                navController.navigateToScreen(Screen.Favorites)
                            }
                            route == "about" -> navController.navigateToScreen(Screen.About)
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                val places = viewModel.getPlaces()

                if (places.isEmpty()) {
                    EmptyState(modifier = Modifier.weight(1f))
                } else {
                    PlacesList(
                        places = places,
                        favorites = viewModel.favorites,
                        onFavoriteClick = { placeId -> viewModel.toggleFavorite(placeId) },
                        onPlaceClick = { placeId -> navController.navigateToPlaceDetail(placeId) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "В этой категории пока нет мест",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Выберите другую категорию в меню",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
