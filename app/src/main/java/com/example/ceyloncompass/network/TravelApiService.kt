package com.example.ceyloncompass.network

import com.example.ceyloncompass.model.TravelPlace
import retrofit2.http.GET

data class PlacesResponse(val places: List<TravelPlace>)

interface TravelApiService {
    // You can replace this with a real API or a GitHub Gist raw URL
    @GET("places.json") 
    suspend fun getPlaces(): PlacesResponse
}
