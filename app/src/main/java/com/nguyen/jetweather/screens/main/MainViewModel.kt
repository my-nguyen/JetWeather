package com.nguyen.jetweather.screens.main

import androidx.lifecycle.ViewModel
import com.nguyen.jetweather.data.DataOrException
import com.nguyen.jetweather.model.Weather
import com.nguyen.jetweather.repository.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val repository: Repository) : ViewModel() {
    suspend fun getWeather(city: String, units: String) : DataOrException<Weather, Boolean, Exception> {
        return repository.getWeather(city, units)
    }
}