package com.tomtomdemo.domain.usecase

import com.tomtom.sdk.location.GeoPoint
import com.tomtomdemo.domain.repository.MapRepository
import javax.inject.Inject

class GetNearbyPlacesUseCase @Inject constructor(private val repo: MapRepository) {
    suspend operator fun invoke(lat: Double, lon: Double) =
        repo.getNearbyPlaces(lat, lon)
}

class GetRouteUseCase @Inject constructor(private val repo: MapRepository) {
    suspend operator fun invoke(start: GeoPoint, end: GeoPoint) =
        repo.getRoute(start, end)
}
