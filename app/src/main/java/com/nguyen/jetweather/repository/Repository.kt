package com.nguyen.jetweather.repository

import com.nguyen.jetweather.data.DataOrException
import com.nguyen.jetweather.model.Weather
import com.nguyen.jetweather.network.WeatherService
import javax.inject.Inject

class Repository @Inject constructor(private val service: WeatherService) {
    suspend fun getWeather(query: String) : DataOrException<Weather, Boolean, Exception> {
        val response = try {
            service.getWeather(query)
        } catch (e: Exception) {
            return DataOrException(exception = e)
        }
        return DataOrException(data = response)
    }
}