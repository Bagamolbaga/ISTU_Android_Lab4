package com.example.lab_4.data

import androidx.annotation.DrawableRes

/**
 * Модель места/заведения в городе
 */
data class Place(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val rating: Float,
    val imageUrl: String,
    val categoryId: String
)

/**
 * Модель категории мест
 */
data class Category(
    val id: String,
    val name: String,
    val icon: String,
    val description: String
)

/**
 * Данные для навигации в Drawer
 */
data class DrawerItem(
    val id: String,
    val name: String,
    val route: String,
    val isCategory: Boolean = false
)

/**
 * Предметы нижней навигации
 */
data class BottomNavItem(
    val route: String,
    val name: String,
    val icon: String
)
