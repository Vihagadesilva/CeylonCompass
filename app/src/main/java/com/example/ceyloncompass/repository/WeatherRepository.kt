package com.example.ceyloncompass.repository

import com.example.ceyloncompass.network.WeatherResponse
import com.example.ceyloncompass.network.WeatherRetrofitClient

class WeatherRepository {
    suspend fun getWeather(lat: Double, lng: Double): WeatherResponse? {
        return try {
            WeatherRetrofitClient.apiService.getCurrentWeather(latitude = lat, longitude = lng)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
