package com.nguyen.jetweather.screens.main

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.nguyen.jetweather.data.DataOrException
import com.nguyen.jetweather.model.Weather
import com.nguyen.jetweather.navigation.WeatherScreens
import com.nguyen.jetweather.utils.formatDate
import com.nguyen.jetweather.utils.formatDecimals
import com.nguyen.jetweather.widgets.HumidityWindPressureRow
import com.nguyen.jetweather.widgets.SunsetSunriseRow
import com.nguyen.jetweather.widgets.WeatherAppBar
import com.nguyen.jetweather.widgets.WeatherDetailRow
import com.nguyen.jetweather.widgets.WeatherStateImage

@Composable
fun MainScreen(
    navController: NavHostController,
    viewModel: MainViewModel = hiltViewModel(),
    city: String?
) {
    Log.d("TAGG", "MainScreen: $city")
    val data = produceState(initialValue = DataOrException(loading = true)) {
        value = viewModel.getWeather(city = city.toString())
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
            onAddActionClicked = { navController.navigate(WeatherScreens.SearchScreen.name) },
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
    val imageUrl = "https://openweathermap.org/img/wn/${weather.list[0].weather[0].icon}.png"

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = formatDate(weather.list[0].dt),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(6.dp)
        )
        Surface(
            modifier = Modifier
                .padding(4.dp)
                .size(200.dp),
            shape = CircleShape,
            color = Color(0xFFFFC400)
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                WeatherStateImage(imageUrl)
                Text(
                    text = formatDecimals(weather.list[0].temp.day) + "°",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(weather.list[0].weather[0].main, fontStyle = FontStyle.Italic)
            }
        }
        HumidityWindPressureRow(weather)
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        SunsetSunriseRow(weather)
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text(
            text = "This Week",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFEEF1EF),
            shape = RoundedCornerShape(size = 14.dp),
        ) {
            LazyColumn(
                modifier = Modifier.padding(2.dp),
                contentPadding = PaddingValues(1.dp)
            ) {
                items(items = weather.list) { item ->
                    WeatherDetailRow(item)
                }
            }
        }
    }
}