package com.example.lab_4.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab_4.data.FavoritesDataManager
import com.example.lab_4.data.Place
import com.example.lab_4.data.SampleData
import kotlinx.coroutines.launch

/**
 * ViewModel для управления состоянием приложения
 * Сохраняет состояние при изменении конфигурации
 */
class CityViewModel(application: Application) : AndroidViewModel(application) {

    private val dataManager = FavoritesDataManager(application)

    init {
        loadFavorites()
    }

    var drawerOpened by mutableStateOf(false)
        private set

    var selectedCategoryId by mutableStateOf<String>("all")
        private set

    var favorites by mutableStateOf<Set<Int>>(emptySet())
        private set

    private fun loadFavorites() {
        viewModelScope.launch {
            favorites = dataManager.getFavorites()
        }
    }

    private fun saveFavorites() {
        viewModelScope.launch {
            dataManager.saveFavorites(favorites)
        }
    }
    
    fun toggleDrawer() {
        drawerOpened = !drawerOpened
    }
    
    fun closeDrawer() {
        drawerOpened = false
    }
    
    fun selectCategory(categoryId: String) {
        selectedCategoryId = categoryId
        closeDrawer()
    }
    
    fun toggleFavorite(placeId: Int) {
        favorites = if (placeId in favorites) {
            favorites - placeId
        } else {
            favorites + placeId
        }
        saveFavorites()
    }
    
    fun isFavorite(placeId: Int): Boolean {
        return placeId in favorites
    }
    
    fun getPlaces(): List<Place> {
        return SampleData.getPlacesByCategory(selectedCategoryId)
    }
    
    fun getPlaceById(placeId: Int): Place? {
        return SampleData.getPlaceById(placeId)
    }
    
    fun getFavoritePlaces(): List<Place> {
        return SampleData.places.filter { it.id in favorites }
    }
}
