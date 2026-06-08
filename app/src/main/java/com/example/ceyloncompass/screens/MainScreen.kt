package com.example.ceyloncompass.screens

import android.content.Intent
import android.net.Uri
import androidx.core.net.toUri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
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
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import com.example.ceyloncompass.util.NetworkConnectivityObserver
import com.example.ceyloncompass.util.ConnectivityStatus

@Composable
fun MainScreen(
    navController: NavHostController,
    onCategoryClick: (String) -> Unit,
    onPlaceClick: (Int) -> Unit
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val context = LocalContext.current
    val connectivityObserver = remember { NetworkConnectivityObserver(context) }
    val networkStatus by connectivityObserver.observe().collectAsState(initial = ConnectivityStatus.Available)
    val isOffline = networkStatus != ConnectivityStatus.Available
    
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = "tel:1912".toUri() // 1912 is Sri Lanka Tourist Police
                    }
                    context.startActivity(intent)
                },
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                icon = {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Emergency Tourist Police"
                    )
                },
                text = {
                    Text(
                        text = "SOS",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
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
                                popUpTo(BottomNavItem.Home.route) {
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
    )
    { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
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

                BottomNavItem.Accommodations.route -> {
                    AccommodationsScreen(
                        onPlaceClick = onPlaceClick,
                        paddingValues = paddingValues
                    )
                }

                BottomNavItem.Food.route -> {
                    FoodSpotsScreen(
                        paddingValues = paddingValues,
                        onFoodClick = { foodId ->
                            navController.navigate(com.example.ceyloncompass.navigation.Screen.FoodDetail.createRoute(foodId))
                        }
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

                BottomNavItem.Profile.route -> {
                    ProfileScreen(
                        paddingValues = paddingValues,
                        onNavigateToLogin = {
                            navController.navigate(com.example.ceyloncompass.navigation.Screen.Login.route)
                        },
                        onNavigateToSavedPlaces = {
                            navController.navigate(BottomNavItem.Saved.route) {
                                popUpTo(BottomNavItem.Home.route) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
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

            // Offline Banner
            AnimatedVisibility(
                visible = isOffline,
                enter = expandVertically(),
                exit = shrinkVertically(),
                modifier = Modifier.align(Alignment.TopCenter)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE53935))
                        .padding(vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "You are offline. Showing offline data.",
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}


