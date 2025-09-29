package com.nguyen.jetweather.screens.main

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.nguyen.jetweather.data.DataOrException

@Composable
fun MainScreen(navController: NavHostController, viewModel: MainViewModel = hiltViewModel()) {
    ShowData(viewModel)
}

@Composable
fun ShowData(viewModel: MainViewModel) {
    val data = produceState(initialValue = DataOrException(loading = true)) {
        value = viewModel.getWeather("Seattle")
    }.value

    if (data.loading == true) {
        CircularProgressIndicator()
    } else if (data.data != null) {
        Text("Main screen ${data.data!!}")
    } else {
        Text("Error")
    }
    Text("Main screen")
}