package com.nguyen.jetweather.repository

import android.util.Log
import com.nguyen.jetweather.data.DataOrException
import com.nguyen.jetweather.model.Weather
import com.nguyen.jetweather.network.WeatherService
import javax.inject.Inject

class Repository @Inject constructor(private val service: WeatherService) {
    suspend fun getWeather(query: String, units: String) : DataOrException<Weather, Boolean, Exception> {
        val response = try {
            service.getWeather(query, units)
        } catch (e: Exception) {
            Log.d("TAGG", "exception: $e")
            return DataOrException(exception = e)
        }
        Log.d("TAGG", "returning $response")
        return DataOrException(data = response)
    }
}