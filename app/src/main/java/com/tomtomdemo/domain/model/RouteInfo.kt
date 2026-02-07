package com.tomtomdemo.domain.model

import com.tomtom.sdk.location.GeoPoint

data class RouteInfo(
    val polyline: List<GeoPoint>,
    val distanceKm: Double,
    val durationMin: Int
)
