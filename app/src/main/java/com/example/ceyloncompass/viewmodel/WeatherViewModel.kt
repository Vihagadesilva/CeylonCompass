package com.example.ceyloncompass.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ceyloncompass.network.CurrentWeather
import com.example.ceyloncompass.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    private val _weather = MutableStateFlow<CurrentWeather?>(null)
    val weather: StateFlow<CurrentWeather?> = _weather.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun fetchWeather(lat: Double, lng: Double) {
        if (lat == 0.0 && lng == 0.0) {
            _weather.value = null
            return
        }
        viewModelScope.launch {
            _isLoading.value = true
            val response = repository.getWeather(lat, lng)
            _weather.value = response?.current_weather
            _isLoading.value = false
        }
    }
}
