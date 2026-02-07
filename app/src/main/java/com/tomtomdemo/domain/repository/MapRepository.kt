package com.tomtomdemo.domain.repository

import com.tomtom.sdk.location.GeoPoint
import com.tomtomdemo.domain.model.Place
import com.tomtomdemo.domain.model.RouteInfo

interface MapRepository {
    suspend fun getNearbyPlaces(lat: Double, lon: Double): List<Place>
    suspend fun getRoute(start: GeoPoint, end: GeoPoint): RouteInfo
}
