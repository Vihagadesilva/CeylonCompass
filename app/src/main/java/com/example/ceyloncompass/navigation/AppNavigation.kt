package com.example.ceyloncompass.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ceyloncompass.screens.*
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AppNavigation(navController: NavHostController) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val startDestination = if (currentUser != null) BottomNavItem.Home.route else Screen.Welcome.route

    NavHost(
        navController = navController,
        startDestination = startDestination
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
                },
                onSignUpClick = {
                    navController.navigate(Screen.SignUp.route)
                }
            )
        }

        // Sign Up Screen
        composable(route = Screen.SignUp.route) {
            SignUpScreen(
                onSignUpSuccess = {
                    navController.navigate(BottomNavItem.Home.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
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
        
        // Main Screen with Bottom Navigation - Accommodations Tab
        composable(route = BottomNavItem.Accommodations.route) {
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
        
        // Main Screen with Bottom Navigation - Profile Tab
        composable(route = BottomNavItem.Profile.route) {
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
        
        // Food Detail Screen (Full Screen - No Bottom Nav)
        composable(
            route = Screen.FoodDetail.route,
            arguments = listOf(
                navArgument("foodId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val foodId = backStackEntry.arguments?.getInt("foodId") ?: 0
            FoodDetailScreen(
                foodId = foodId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
