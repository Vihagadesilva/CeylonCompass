package com.example.ceyloncompass.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ceyloncompass.model.TravelPlace

@Entity(tableName = "saved_places")
data class SavedPlaceEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val imageUrl: String,
    val rating: Double,
    val category: String,
    val latitude: Double,
    val longitude: Double
)

fun SavedPlaceEntity.toTravelPlace(): TravelPlace {
    return TravelPlace(
        id = id,
        name = name,
        description = description,
        location = location,
        imageUrl = imageUrl,
        rating = rating,
        category = category,
        latitude = latitude,
        longitude = longitude
    )
}

fun TravelPlace.toSavedPlaceEntity(): SavedPlaceEntity {
    return SavedPlaceEntity(
        id = id,
        name = name,
        description = description,
        location = location,
        imageUrl = imageUrl,
        rating = rating,
        category = category,
        latitude = latitude,
        longitude = longitude
    )
}
