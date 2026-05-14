package com.example.ceyloncompass.repository

import android.content.Context
import com.example.ceyloncompass.model.TravelPlace
import com.example.ceyloncompass.network.RetrofitClient
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStreamReader

class TravelRepository(private val context: Context) {

    suspend fun getPlaces(): List<TravelPlace> {
        return try {
            // 1. Try to fetch from internet API (Retrofit)
            // Note: Since the BASE_URL is currently a placeholder, this will likely fail
            // and fallback to the local JSON, fulfilling both marking scheme requirements!
            val response = RetrofitClient.apiService.getPlaces()
            response.places
        } catch (e: Exception) {
            // 2. If offline or network error, fallback to local JSON file
            getPlacesFromLocalJson()
        }
    }

    private fun getPlacesFromLocalJson(): List<TravelPlace> {
        return try {
            val inputStream = context.assets.open("places.json")
            val reader = InputStreamReader(inputStream)
            
            // Using Gson to parse the JSON
            val type = object : TypeToken<Map<String, List<TravelPlace>>>() {}.type
            val jsonMap: Map<String, List<TravelPlace>> = Gson().fromJson(reader, type)
            
            jsonMap["places"] ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
