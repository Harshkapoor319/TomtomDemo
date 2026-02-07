package com.tomtomdemo.domain.model

import com.tomtom.sdk.location.GeoPoint

data class Place(
    val id: String,
    val name: String,
    val location: GeoPoint,
    val type: PlaceType
)

enum class PlaceType {
    RESTAURANT,
    HOSPITAL
}
