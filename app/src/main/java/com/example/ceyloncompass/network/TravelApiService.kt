package com.example.ceyloncompass.network

import com.example.ceyloncompass.model.TravelPlace
import retrofit2.http.GET

data class PlacesResponse(val places: List<TravelPlace>)

interface TravelApiService {
    // Fetching the hosted external JSON file
    @GET("019ea2e4-ec1f-717c-8f0d-50e7f522a97d") 
    suspend fun getPlaces(): PlacesResponse
}
