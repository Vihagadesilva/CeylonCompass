package com.example.ceyloncompass.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object Home : Screen("home")
    data object CategoryList : Screen("category/{category}") {
        fun createRoute(category: String) = "category/$category"
    }
    data object PlaceDetail : Screen("place/{itemId}") {
        fun createRoute(itemId: Int) = "place/$itemId"
    }
    data object FoodDetail : Screen("food/{foodId}") {
        fun createRoute(foodId: Int) = "food/$foodId"
    }
    object SavedPlaces : Screen("saved")
}
