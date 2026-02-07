package com.tomtomdemo.data.repository

import com.tomtom.sdk.location.GeoPoint
import com.tomtomdemo.data.remote.api.TomTomRoutingApi
import com.tomtomdemo.data.remote.api.TomTomSearchApi
import com.tomtomdemo.domain.model.Place
import com.tomtomdemo.domain.model.PlaceType
import com.tomtomdemo.domain.model.RouteInfo
import com.tomtomdemo.domain.repository.MapRepository
import javax.inject.Inject

class MapRepositoryImpl @Inject constructor(
    private val searchApi: TomTomSearchApi,
    private val routingApi: TomTomRoutingApi
) : MapRepository {

    override suspend fun getNearbyPlaces(lat: Double, lon: Double): List<Place> {
        val response = searchApi.getNearbyPlaces(
            lat,
            lon,
            categories = "7315,7321",
            apiKey = "yOova41MHVUxvZqHopKxTgdaOKn72q7B"
        )

        return response.results.map {
            Place(
                id = it.id,
                name = it.poi.name,
                location = GeoPoint(it.position.lat, it.position.lon),
                type = if (it.poi.categories.any { c -> c.contains("hospital", true) })
                    PlaceType.HOSPITAL
                else
                    PlaceType.RESTAURANT
            )
        }
    }

    override suspend fun getRoute(start: GeoPoint, end: GeoPoint): RouteInfo {
        val response = routingApi.getRoute(
            "${start.latitude},${start.longitude}",
            "${end.latitude},${end.longitude}",
            "pedestrian",
            "yOova41MHVUxvZqHopKxTgdaOKn72q7B"
        )

        val route = response.routes.first()

        return RouteInfo(
            polyline = route.legs.first().points.map {
                GeoPoint(it.latitude, it.longitude)
            },
            distanceKm = route.summary.lengthInMeters / 1000.0,
            durationMin = route.summary.travelTimeInSeconds / 60
        )
    }
}
