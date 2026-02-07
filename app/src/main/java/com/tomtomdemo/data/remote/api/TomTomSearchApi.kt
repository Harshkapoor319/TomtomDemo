package com.tomtomdemo.data.remote.api

import com.tomtomdemo.data.remote.dto.NearbyResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface TomTomSearchApi {

    @GET("search/2/nearbySearch/.json")
    suspend fun getNearbyPlaces(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("radius") radius: Int = 10000,
        @Query("categorySet") categories: String,
        @Query("key") apiKey: String
    ): NearbyResponse
}
