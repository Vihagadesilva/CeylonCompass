package com.example.ceyloncompass.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ceyloncompass.model.TravelPlace
import com.example.ceyloncompass.repository.TravelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TravelRepository(application)
    
    private val _places = MutableStateFlow<List<TravelPlace>>(emptyList())
    val places: StateFlow<List<TravelPlace>> = _places.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        fetchPlaces()
    }

    fun fetchPlaces() {
        viewModelScope.launch {
            _isLoading.value = true
            _places.value = repository.getPlaces()
            _isLoading.value = false
        }
    }
}
