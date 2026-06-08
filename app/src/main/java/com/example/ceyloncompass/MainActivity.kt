package com.example.ceyloncompass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.ceyloncompass.navigation.AppNavigation
import com.example.ceyloncompass.ui.theme.CeylonCompassTheme
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import com.example.ceyloncompass.ui.theme.LocalDarkTheme
import com.example.ceyloncompass.ui.theme.LocalThemeToggle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val sharedPrefs = context.getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)
            var isDarkTheme by remember { mutableStateOf(sharedPrefs.getBoolean("is_dark", false)) }

            val toggleTheme = {
                isDarkTheme = !isDarkTheme
                sharedPrefs.edit().putBoolean("is_dark", isDarkTheme).apply()
            }

            CompositionLocalProvider(
                LocalDarkTheme provides isDarkTheme,
                LocalThemeToggle provides toggleTheme
            ) {
                CeylonCompassTheme(darkTheme = isDarkTheme) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        val navController = rememberNavController()
                        AppNavigation(navController = navController)
                    }
                }
            }
        }
    }
}