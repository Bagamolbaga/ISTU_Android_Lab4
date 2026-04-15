package com.example.lab_4.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lab_4.data.DrawerItem
import com.example.lab_4.data.SampleData

/**
 * Компоненты навигационного Drawer
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityNavigationDrawer(
    isOpen: Boolean,
    onDismissRequest: () -> Unit,
    onCategorySelected: (String) -> Unit,
    currentCategoryId: String,
    content: @Composable () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = if (isOpen) DrawerValue.Open else DrawerValue.Closed)
    
    LaunchedEffect(isOpen) {
        if (isOpen) {
            drawerState.open()
        } else {
            drawerState.close()
        }
    }
    
    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                DrawerHeader()
                DrawerContent(
                    drawerItems = SampleData.drawerItems,
                    currentCategoryId = currentCategoryId,
                    onItemSelected = onCategorySelected
                )
            }
        },
        drawerState = drawerState,
        gesturesEnabled = true,
//        onDismissRequest = onDismissRequest,
        content = content
    )
}

@Composable
private fun DrawerHeader() {
    Spacer(modifier = Modifier.height(16.dp))
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(56.dp),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.LocationCity,
                    contentDescription = "Город",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column {
            Text(
                text = "Санкт-Петербург",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Гид по городу",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    
    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
}

@Composable
private fun DrawerContent(
    drawerItems: List<DrawerItem>,
    currentCategoryId: String,
    onItemSelected: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = "Категории",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        
        drawerItems.filter { it.isCategory }.forEach { item ->
            DrawerItemRow(
                item = item,
                isSelected = currentCategoryId == item.id,
                onClick = { onItemSelected(item.id) }
            )
        }
        
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        
        Text(
            text = "Дополнительно",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        
        drawerItems.filter { !it.isCategory }.forEach { item ->
            DrawerItemRow(
                item = item,
                isSelected = false,
                onClick = { onItemSelected(item.id) }
            )
        }
    }
}

@Composable
private fun DrawerItemRow(
    item: DrawerItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val icon = when (item.id) {
        "all" -> Icons.Default.Home
        "cafes" -> Icons.Default.Coffee
        "restaurants" -> Icons.Default.Restaurant
        "parks" -> Icons.Default.Park
        "museums" -> Icons.Default.Museum
        "shopping" -> Icons.Default.ShoppingBag
        "about" -> Icons.Default.Info
        "settings" -> Icons.Default.Settings
        else -> Icons.Default.Home
    }
    
    NavigationDrawerItem(
        icon = { Icon(imageVector = icon, contentDescription = null) },
        label = { Text(text = item.name) },
        selected = isSelected,
        onClick = onClick,
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

/**
 * Компонент нижней навигации (Bottom Navigation)
 */
@Composable
fun CityBottomNavigation(
    items: List<Triple<String, String, ImageVector>>,
    currentRoute: String,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        items.forEach { (route, name, icon) ->
            NavigationBarItem(
                icon = { Icon(imageVector = icon, contentDescription = name) },
                label = { Text(text = name) },
                selected = currentRoute == route ||
                    (route != "home" && currentRoute.startsWith(route.split("/").first())),
                onClick = { onItemSelected(route) }
            )
        }
    }
}
