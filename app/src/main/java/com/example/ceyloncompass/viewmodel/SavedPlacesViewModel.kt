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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.google.firebase.auth.FirebaseAuth

class SavedPlacesViewModel(application: Application) : AndroidViewModel(application) {
    private val savedPlaceDao = AppDatabase.getDatabase(application).savedPlaceDao()
    private val auth = FirebaseAuth.getInstance()
    private val currentUserId = MutableStateFlow(auth.currentUser?.uid ?: "guest")

    init {
        auth.addAuthStateListener { firebaseAuth ->
            currentUserId.value = firebaseAuth.currentUser?.uid ?: "guest"
        }
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val savedPlaces: StateFlow<List<TravelPlace>> = currentUserId
        .flatMapLatest { uid -> savedPlaceDao.getAllSavedPlaces(uid) }
        .map { entities -> entities.map { it.toTravelPlace() } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleSavePlace(place: TravelPlace, isCurrentlySaved: Boolean) {
        viewModelScope.launch {
            val uid = currentUserId.value
            if (isCurrentlySaved) {
                savedPlaceDao.deleteSavedPlace(place.toSavedPlaceEntity(uid))
            } else {
                savedPlaceDao.insertSavedPlace(place.toSavedPlaceEntity(uid))
            }
        }
    }
    
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun isPlaceSaved(id: Int) = currentUserId.flatMapLatest { uid -> 
        savedPlaceDao.isPlaceSaved(id, uid) 
    }
}
