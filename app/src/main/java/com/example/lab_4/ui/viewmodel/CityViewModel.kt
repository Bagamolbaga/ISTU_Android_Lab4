package com.example.lab_4.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lab_4.data.Place
import com.example.lab_4.data.SampleData

/**
 * ViewModel для управления состоянием приложения
 * Сохраняет состояние при изменении конфигурации
 */
class CityViewModel : ViewModel() {
    
    var drawerOpened by mutableStateOf(false)
        private set
    
    var selectedCategoryId by mutableStateOf<String>("all")
        private set
    
    var favorites by mutableStateOf<Set<Int>>(emptySet())
        private set
    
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
