package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DestinationsRepository
import com.example.model.DestinationCategoryId
import com.example.model.DestinationRegion
import com.example.model.LatLngPoint
import com.example.model.TourismDestination
import com.example.util.MapHelpers
import com.example.util.OsrmRouteService
import com.example.util.RouteState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MapFocusCommand(
    val lat: Double,
    val lng: Double,
    val zoom: Double,
    val nonce: Long = System.currentTimeMillis()
)

class TourismMapViewModel : ViewModel() {
    private val _selectedCategory = MutableStateFlow(DestinationCategoryId.SEMUA)
    val selectedCategory: StateFlow<DestinationCategoryId> = _selectedCategory.asStateFlow()

    private val _selectedRegion = MutableStateFlow(DestinationRegion.SEMUA)
    val selectedRegion: StateFlow<DestinationRegion> = _selectedRegion.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _activeDestination = MutableStateFlow<TourismDestination?>(
        DestinationsRepository.destinations.firstOrNull()
    )
    val activeDestination: StateFlow<TourismDestination?> = _activeDestination.asStateFlow()

    private val _tripDestinationIds = MutableStateFlow(DestinationsRepository.defaultTripIds)
    val tripDestinationIds: StateFlow<List<String>> = _tripDestinationIds.asStateFlow()

    private val _routeState = MutableStateFlow<RouteState>(RouteState.Idle)
    val routeState: StateFlow<RouteState> = _routeState.asStateFlow()

    private val _showBoundaries = MutableStateFlow(true)
    val showBoundaries: StateFlow<Boolean> = _showBoundaries.asStateFlow()

    private val _focusCommand = MutableStateFlow<MapFocusCommand?>(null)
    val focusCommand: StateFlow<MapFocusCommand?> = _focusCommand.asStateFlow()

    private val _userLocation = MutableStateFlow<LatLngPoint?>(null)
    val userLocation: StateFlow<LatLngPoint?> = _userLocation.asStateFlow()

    private val _geoNotice = MutableStateFlow<String?>(null)
    val geoNotice: StateFlow<String?> = _geoNotice.asStateFlow()

    val filteredDestinations: StateFlow<List<TourismDestination>> = combine(
        _selectedCategory,
        _selectedRegion,
        _searchQuery
    ) { category, region, query ->
        MapHelpers.filterDestinations(
            destinations = DestinationsRepository.destinations,
            category = category,
            region = region,
            searchQuery = query
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DestinationsRepository.destinations
    )

    val tripDestinations: StateFlow<List<TourismDestination>> = combine(
        _tripDestinationIds
    ) { (ids) ->
        ids.mapNotNull { id -> DestinationsRepository.destinations.find { it.id == id } }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DestinationsRepository.defaultTripIds.mapNotNull { id ->
            DestinationsRepository.destinations.find { it.id == id }
        }
    )

    private var routeJob: Job? = null

    init {
        viewModelScope.launch {
            tripDestinations.collect { stops ->
                fetchRouteForStops(stops)
            }
        }
    }

    private fun fetchRouteForStops(stops: List<TourismDestination>) {
        routeJob?.cancel()
        if (stops.size < 2) {
            _routeState.value = RouteState.Idle
            return
        }
        _routeState.value = RouteState.Loading
        routeJob = viewModelScope.launch {
            _routeState.value = OsrmRouteService.fetchRoadRoute(stops)
        }
    }

    fun selectCategory(category: DestinationCategoryId) {
        _selectedCategory.value = category
    }

    fun selectRegion(region: DestinationRegion) {
        _selectedRegion.value = region
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectDestination(dest: TourismDestination, zoomLevel: Double = 13.0) {
        _activeDestination.value = dest
        _focusCommand.value = MapFocusCommand(
            lat = dest.lat,
            lng = dest.lng,
            zoom = zoomLevel,
            nonce = System.nanoTime()
        )
    }

    fun setActiveDestinationOnly(dest: TourismDestination) {
        _activeDestination.value = dest
    }

    fun toggleTripDestination(dest: TourismDestination) {
        val current = _tripDestinationIds.value
        _tripDestinationIds.value = if (current.contains(dest.id)) {
            current.filter { it != dest.id }
        } else {
            current + dest.id
        }
    }

    fun removeTripDestination(id: String) {
        _tripDestinationIds.value = _tripDestinationIds.value.filter { it != id }
    }

    fun moveTripDestination(index: Int, direction: Int) {
        val current = _tripDestinationIds.value.toMutableList()
        val target = index + direction
        if (index !in current.indices || target !in current.indices) return
        val item = current.removeAt(index)
        current.add(target, item)
        _tripDestinationIds.value = current
    }

    fun clearTrip() {
        _tripDestinationIds.value = emptyList()
    }

    fun loadPresetTrip() {
        _tripDestinationIds.value = DestinationsRepository.defaultTripIds
    }

    fun toggleBoundaries() {
        _showBoundaries.value = !_showBoundaries.value
    }

    fun resetMapView() {
        _geoNotice.value = null
        _focusCommand.value = MapFocusCommand(
            lat = MapHelpers.MALANG_RAYA_CENTER_LAT,
            lng = MapHelpers.MALANG_RAYA_CENTER_LNG,
            zoom = MapHelpers.MALANG_RAYA_DEFAULT_ZOOM,
            nonce = System.nanoTime()
        )
    }

    fun zoomToCoordinates(lat: Double, lng: Double, zoom: Double) {
        _focusCommand.value = MapFocusCommand(
            lat = lat,
            lng = lng,
            zoom = zoom,
            nonce = System.nanoTime()
        )
    }

    fun setUserLocation(point: LatLngPoint) {
        _userLocation.value = point
        _geoNotice.value = null
        _focusCommand.value = MapFocusCommand(
            lat = point.lat,
            lng = point.lng,
            zoom = 13.0,
            nonce = System.nanoTime()
        )
    }

    fun setGeoNotice(message: String?) {
        _geoNotice.value = message
    }
}
