package com.example.ceyloncompass.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.ceyloncompass.navigation.BottomNavItem
import com.example.ceyloncompass.navigation.bottomNavItems

@Composable
fun MainScreen(
    navController: NavHostController,
    onCategoryClick: (String) -> Unit,
    onPlaceClick: (Int) -> Unit
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                bottomNavItems.forEach { item ->
                    val selected = currentDestination?.hierarchy?.any { 
                        it.route == item.route 
                    } == true
                    
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        selected = selected,
                        onClick = {
                            navController.navigate(item.route) {
                                // Pop up to the start destination of the graph to
                                // avoid building up a large stack of destinations
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Avoid multiple copies of the same destination
                                launchSingleTop = true
                                // Restore state when reselecting a previously selected item
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        // Content area - shows the current screen
        when (currentDestination?.route) {
            BottomNavItem.Home.route -> {
                HomeScreen(
                    onCategoryClick = onCategoryClick,
                    onPlaceClick = onPlaceClick,
                    onSavedPlacesClick = {
                        navController.navigate(BottomNavItem.Saved.route)
                    },
                    paddingValues = paddingValues
                )
            }
            BottomNavItem.Explore.route -> {
                ExploreScreen(
                    onCategoryClick = onCategoryClick,
                    paddingValues = paddingValues
                )
            }
            BottomNavItem.Food.route -> {
                FoodSpotsScreen(
                    paddingValues = paddingValues
                )
            }
            BottomNavItem.Saved.route -> {
                SavedPlacesScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onPlaceClick = onPlaceClick,
                    showBackButton = false,
                    paddingValues = paddingValues
                )
            }
            else -> {
                // Default to Home if route is not recognized
                HomeScreen(
                    onCategoryClick = onCategoryClick,
                    onPlaceClick = onPlaceClick,
                    onSavedPlacesClick = {
                        navController.navigate(BottomNavItem.Saved.route)
                    },
                    paddingValues = paddingValues
                )
            }
        }
    }
}
