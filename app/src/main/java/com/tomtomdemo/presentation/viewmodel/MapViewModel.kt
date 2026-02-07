package com.tomtomdemo.presentation.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tomtom.sdk.location.GeoPoint
import com.tomtomdemo.domain.model.Place
import com.tomtomdemo.domain.model.RouteInfo
import com.tomtomdemo.domain.usecase.GetNearbyPlacesUseCase
import com.tomtomdemo.domain.usecase.GetRouteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getNearbyPlaces: GetNearbyPlacesUseCase,
    private val getRoute: GetRouteUseCase
) : ViewModel() {

    val places = MutableLiveData<List<Place>>()
    val route = MutableLiveData<RouteInfo>()

    fun loadPlaces(lat: Double, lon: Double) {
        viewModelScope.launch {
            places.value = getNearbyPlaces(lat, lon)
        }
    }

    fun fetchRoute(current: GeoPoint, dest: GeoPoint) {
        viewModelScope.launch {
            route.value = getRoute(current, dest)
        }
    }
}
