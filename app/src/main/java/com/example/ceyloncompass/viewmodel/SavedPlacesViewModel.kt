package com.example.ceyloncompass.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ceyloncompass.database.AppDatabase
import com.example.ceyloncompass.database.SavedPlaceEntity
import com.example.ceyloncompass.model.TravelPlace
import com.example.ceyloncompass.database.toTravelPlace
import com.example.ceyloncompass.database.toSavedPlaceEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SavedPlacesViewModel(application: Application) : AndroidViewModel(application) {
    private val savedPlaceDao = AppDatabase.getDatabase(application).savedPlaceDao()

    val savedPlaces: StateFlow<List<TravelPlace>> = savedPlaceDao.getAllSavedPlaces()
        .map { entities -> entities.map { it.toTravelPlace() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleSavePlace(place: TravelPlace, isCurrentlySaved: Boolean) {
        viewModelScope.launch {
            if (isCurrentlySaved) {
                savedPlaceDao.deleteSavedPlace(place.toSavedPlaceEntity())
            } else {
                savedPlaceDao.insertSavedPlace(place.toSavedPlaceEntity())
            }
        }
    }
    
    fun isPlaceSaved(id: Int) = savedPlaceDao.isPlaceSaved(id)
}
