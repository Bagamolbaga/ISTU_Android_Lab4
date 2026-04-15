package com.example.lab_4.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * DataManager для сохранения и загрузки избранных мест
 */
class FavoritesDataManager(private val context: Context) {

    private val FAVORITES_KEY = stringSetPreferencesKey("favorites")

    /**
     * Поток данных для наблюдения за изменениями избранных мест
     */
    val favoritesFlow: Flow<Set<Int>> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[FAVORITES_KEY]?.map { it.toInt() }?.toSet() ?: emptySet()
        }

    /**
     * Сохранить избранные места
     */
    suspend fun saveFavorites(favorites: Set<Int>) {
        context.dataStore.edit { preferences ->
            preferences[FAVORITES_KEY] = favorites.map { it.toString() }.toSet()
        }
    }

    /**
     * Загрузить избранные места (однократно)
     */
    suspend fun getFavorites(): Set<Int> {
        return context.dataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                preferences[FAVORITES_KEY]?.map { it.toInt() }?.toSet() ?: emptySet()
            }
            .first()
    }
}
