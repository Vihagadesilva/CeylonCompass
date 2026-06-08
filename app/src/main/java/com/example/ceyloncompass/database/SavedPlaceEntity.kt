package com.example.ceyloncompass.database

import androidx.room.Entity
import com.example.ceyloncompass.model.TravelPlace

@Entity(tableName = "saved_places", primaryKeys = ["id", "userId"])
data class SavedPlaceEntity(
    val id: Int,
    val userId: String,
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

fun TravelPlace.toSavedPlaceEntity(userId: String): SavedPlaceEntity {
    return SavedPlaceEntity(
        id = id,
        userId = userId,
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
