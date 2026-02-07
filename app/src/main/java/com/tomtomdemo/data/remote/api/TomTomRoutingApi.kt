package com.tomtomdemo.data.remote.api

import com.tomtomdemo.data.remote.dto.RouteResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TomTomRoutingApi {

    @GET("routing/1/calculateRoute/{start}:{end}/json")
    suspend fun getRoute(
        @Path("start") start: String,
        @Path("end") end: String,
        @Query("travelMode") travelMode: String,
        @Query("key") apiKey: String
    ): RouteResponse
}
