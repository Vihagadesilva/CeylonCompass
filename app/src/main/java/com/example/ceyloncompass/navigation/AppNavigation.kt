package com.example.ceyloncompass.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ceyloncompass.screens.*

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        // Welcome Screen
        composable(route = Screen.Welcome.route) {
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        
        // Login Screen
        composable(route = Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(BottomNavItem.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onSkipLogin = {
                    navController.navigate(BottomNavItem.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        // Main Screen with Bottom Navigation - Home Tab
        composable(route = BottomNavItem.Home.route) {
            MainScreen(
                navController = navController,
                onCategoryClick = { category ->
                    navController.navigate(Screen.CategoryList.createRoute(category))
                },
                onPlaceClick = { placeId ->
                    navController.navigate(Screen.PlaceDetail.createRoute(placeId))
                }
            )
        }
        
        // Main Screen with Bottom Navigation - Explore Tab
        composable(route = BottomNavItem.Explore.route) {
            MainScreen(
                navController = navController,
                onCategoryClick = { category ->
                    navController.navigate(Screen.CategoryList.createRoute(category))
                },
                onPlaceClick = { placeId ->
                    navController.navigate(Screen.PlaceDetail.createRoute(placeId))
                }
            )
        }
        
        // Main Screen with Bottom Navigation - Food Tab
        composable(route = BottomNavItem.Food.route) {
            MainScreen(
                navController = navController,
                onCategoryClick = { category ->
                    navController.navigate(Screen.CategoryList.createRoute(category))
                },
                onPlaceClick = { placeId ->
                    navController.navigate(Screen.PlaceDetail.createRoute(placeId))
                }
            )
        }
        
        // Main Screen with Bottom Navigation - Saved Tab
        composable(route = BottomNavItem.Saved.route) {
            MainScreen(
                navController = navController,
                onCategoryClick = { category ->
                    navController.navigate(Screen.CategoryList.createRoute(category))
                },
                onPlaceClick = { placeId ->
                    navController.navigate(Screen.PlaceDetail.createRoute(placeId))
                }
            )
        }
        
        // Category List Screen (Full Screen - No Bottom Nav)
        composable(
            route = Screen.CategoryList.route,
            arguments = listOf(
                navArgument("category") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "All"
            CategoryListScreen(
                category = category,
                onBackClick = {
                    navController.popBackStack()
                },
                onPlaceClick = { placeId ->
                    navController.navigate(Screen.PlaceDetail.createRoute(placeId))
                }
            )
        }
        
        // Place Detail Screen (Full Screen - No Bottom Nav)
        composable(
            route = Screen.PlaceDetail.route,
            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
            PlaceDetailScreen(
                itemId = itemId,
                onBackClick = {
                    navController.popBackStack()
                },
                onBookNow = {
                    // TODO: Implement booking functionality
                }
            )
        }
    }
}
