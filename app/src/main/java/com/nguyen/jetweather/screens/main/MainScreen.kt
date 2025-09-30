package com.nguyen.jetweather.screens.main

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.nguyen.jetweather.data.DataOrException
import com.nguyen.jetweather.model.Weather
import com.nguyen.jetweather.widgets.WeatherAppBar

@Composable
fun MainScreen(navController: NavHostController, viewModel: MainViewModel = hiltViewModel()) {
    val data = produceState(initialValue = DataOrException(loading = true)) {
        value = viewModel.getWeather("Seattle")
    }.value

    if (data.loading == true) {
        CircularProgressIndicator()
    } else if (data.data != null) {
        MainScaffold(data.data!!, navController)
    }
}

@Composable
fun MainScaffold(weather: Weather, navController: NavController) {
    Scaffold(topBar = {
        WeatherAppBar(
            title = "${weather.city.name}, ${weather.city.country}",
            navController = navController,
            elevation = 5.dp
        ) {
            Log.d("TAGG", "MainScaffold: button clicked")
        }
    }) { padding ->
        MainContent(modifier = Modifier.padding(padding), weather)
    }
}

@Composable
fun MainContent(modifier: Modifier, weather: Weather) {
    Surface(modifier = modifier) {
        Text(weather.city.name)
    }
}