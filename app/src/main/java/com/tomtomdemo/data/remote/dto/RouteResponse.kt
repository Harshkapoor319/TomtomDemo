package com.tomtomdemo.data.remote.dto

data class RouteResponse(
    val routes: List<Route>
) {
    data class Route(
        val summary: Summary,
        val legs: List<Leg>
    )

    data class Summary(
        val lengthInMeters: Int,
        val travelTimeInSeconds: Int
    )

    data class Leg(
        val points: List<Point>
    )

    data class Point(
        val latitude: Double,
        val longitude: Double
    )
}
