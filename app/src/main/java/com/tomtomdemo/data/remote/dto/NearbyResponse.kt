package com.tomtomdemo.data.remote.dto

data class NearbyResponse(
    val results: List<Result>
) {
    data class Result(
        val id: String,
        val poi: Poi,
        val position: Position
    )

    data class Poi(
        val name: String,
        val categories: List<String>
    )

    data class Position(
        val lat: Double,
        val lon: Double
    )
}
