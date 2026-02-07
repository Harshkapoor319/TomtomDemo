package com.tomtomdemo.presentation.ui

import android.Manifest
import android.R.attr.onClick
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.tomtom.sdk.location.DefaultLocationProviderFactory
import com.tomtom.sdk.location.GeoLocation
import com.tomtom.sdk.location.GeoPoint
import com.tomtom.sdk.location.LocationProvider
import com.tomtom.sdk.location.OnLocationUpdateListener
import com.tomtom.sdk.map.display.MapOptions
import com.tomtom.sdk.map.display.TomTomMap
import com.tomtom.sdk.map.display.camera.CameraOptions
import com.tomtom.sdk.map.display.image.ImageFactory
import com.tomtom.sdk.map.display.marker.Marker
import com.tomtom.sdk.map.display.marker.MarkerOptions
import com.tomtom.sdk.map.display.route.RouteOptions
import com.tomtom.sdk.map.display.ui.MapFragment
import com.tomtomdemo.R
import com.tomtomdemo.domain.model.PlaceType
import com.tomtomdemo.domain.model.RouteInfo
import com.tomtomdemo.presentation.viewmodel.MapViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val apiKey = "yOova41MHVUxvZqHopKxTgdaOKn72q7B"
    private lateinit var mapFragment: MapFragment
    private lateinit var tomTomMap: TomTomMap
    private lateinit var locationProvider: LocationProvider
    private lateinit var onLocationUpdateListener: OnLocationUpdateListener

    private var userMarker: Marker? = null

    private var currentLocation: GeoPoint? = null
    private val mapViewModel: MapViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initMap()
        initLocationProvider()
    }

    private fun initMap() {
        val mapOptions = MapOptions(mapKey = apiKey)
        mapFragment = MapFragment.newInstance(mapOptions)
        supportFragmentManager.beginTransaction()
            .replace(R.id.map_container, mapFragment)
            .commit()
        mapFragment.getMapAsync { map ->
            tomTomMap = map
            enableUserLocation()
            observeViewModel()
        }
    }

    private fun areLocationPermissionsGranted() = ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.ACCESS_FINE_LOCATION,
    ) == PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.ACCESS_COARSE_LOCATION,
    ) == PackageManager.PERMISSION_GRANTED

    private val locationPermissionRequest =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions(),
        ) { permissions ->
            if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true &&
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
            ) {
                showUserLocation()
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.location_permission_denied),
                    Toast.LENGTH_SHORT,
                ).show()
            }
        }

    private fun requestLocationPermissions() {
        locationPermissionRequest.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            ),
        )
    }

    /**
     * In order to show the user’s location, the application must use the device’s location services,
     * which requires the appropriate permissions.
     */
    private fun enableUserLocation() {
        if (areLocationPermissionsGranted()) {
            showUserLocation()
        } else {
            requestLocationPermissions()
        }
    }

    private fun initLocationProvider() {
        locationProvider = DefaultLocationProviderFactory.create(context = applicationContext)
        locationProvider.enable()
    }

    private fun showUserLocation() {
        locationProvider.enable()
        onLocationUpdateListener = OnLocationUpdateListener { location ->
            currentLocation = GeoPoint(location.position.latitude, location.position.longitude)
            tomTomMap.moveCamera(CameraOptions(location.position, zoom = 14.0))
            addManualUserMarker(location)
            locationProvider.removeOnLocationUpdateListener(onLocationUpdateListener)
        }
        locationProvider.addOnLocationUpdateListener(onLocationUpdateListener)
        tomTomMap.addMarkerClickListener { marker ->
            // If you want route
            currentLocation?.let { current ->
                mapViewModel.fetchRoute(current, marker.coordinate)
            }
        }
    }

    private fun addManualUserMarker(location: GeoLocation) {
        val markerOptions = MarkerOptions(
            coordinate = location.position,
            pinImage = ImageFactory.fromResource(R.drawable.ic_blue_dot), // Your custom icon
        )

        // If marker doesn't exist, create it. If it does, update it.
        if (userMarker == null) {
            userMarker = tomTomMap.addMarker(markerOptions)
        } else {
            userMarker?.coordinate = location.position
        }

        mapViewModel.loadPlaces(
            location.position.latitude,
            location.position.longitude
        )
    }

    private fun observeViewModel() {
        mapViewModel.places.observe(this@MainActivity) { places ->
            places.forEach { place ->
                tomTomMap.addMarker(
                    MarkerOptions(
                        coordinate = place.location,
                        pinImage = ImageFactory.fromResource(
                            if (place.type == PlaceType.HOSPITAL) R.drawable.ic_hospital
                            else R.drawable.ic_restaurant),
                        tag = place.name
                    )
                )
            }
        }

        mapViewModel.route.observe(this@MainActivity) { route ->
            tomTomMap.clear()
            tomTomMap.addRoute(
                RouteOptions(
                    geometry = route.polyline
                )
            )

            showInfoDialog(route)
        }
    }

    private fun showInfoDialog(route: RouteInfo) {
        AlertDialog.Builder(this@MainActivity)
            .setTitle("Route Info")
            .setMessage(
                "Distance: %.2f km\nETA: %d mins"
                    .format(route.distanceKm, route.durationMin)
            )
            .setPositiveButton("OK", null)
            .show()
    }
}