package com.example.ceyloncompass.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Using a placeholder base URL. 
    // You should host your places.json on GitHub Gists or mockapi.io and replace this.
    private const val BASE_URL = "https://raw.githubusercontent.com/YourUsername/YourRepo/main/"

    val apiService: TravelApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TravelApiService::class.java)
    }
}
