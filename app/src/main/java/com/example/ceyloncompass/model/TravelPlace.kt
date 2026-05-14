package com.example.ceyloncompass.model

data class TravelPlace(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val imageUrl: String,
    val rating: Double,
    val category: String,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)
