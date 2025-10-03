package com.nguyen.jetweather.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nguyen.jetweather.screens.main.MainScreen
import com.nguyen.jetweather.screens.main.MainViewModel
import com.nguyen.jetweather.screens.about.AboutScreen
import com.nguyen.jetweather.screens.favorites.FavoritesScreen
import com.nguyen.jetweather.screens.search.SearchScreen
import com.nguyen.jetweather.screens.settings.SettingsScreen
import com.nguyen.jetweather.screens.splash.WeatherSplashScreen

@Composable
fun WeatherNavigation() {
    val navController: NavHostController = rememberNavController()
    NavHost(navController = navController, startDestination = WeatherScreens.SplashScreen.name) {
        composable(WeatherScreens.SplashScreen.name) {
            WeatherSplashScreen(navController = navController)
        }

        val route = WeatherScreens.MainScreen.name
        composable(
            route = "$route/{city}",
            arguments = listOf(navArgument(name = "city") { type = NavType.StringType })
        ) { navBack ->
            navBack.arguments?.getString("city").let { city ->
                val viewModel = hiltViewModel<MainViewModel>()
                MainScreen(navController = navController, mainViewModel = viewModel, city = city)
            }
        }

        composable(WeatherScreens.SearchScreen.name) {
            SearchScreen(navController = navController)
        }

        composable(WeatherScreens.AboutScreen.name) {
            AboutScreen(navController = navController)
        }

        composable(WeatherScreens.SettingsScreen.name) {
            SettingsScreen(navController = navController)
        }

        composable(WeatherScreens.FavoritesScreen.name) {
            FavoritesScreen(navController = navController)
        }
    }
}