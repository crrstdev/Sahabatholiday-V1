package com.example.util

import android.net.Uri
import com.example.model.DestinationCategoryId
import com.example.model.DestinationCluster
import com.example.model.DestinationRegion
import com.example.model.LatLngPoint
import com.example.model.TourismDestination
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.math.abs
import kotlin.math.roundToInt

sealed interface RouteState {
    data object Idle : RouteState
    data object Loading : RouteState
    data class Success(
        val coordinates: List<LatLngPoint>,
        val distanceKm: Double,
        val durationMinutes: Int
    ) : RouteState

    data class Unavailable(val errorMessage: String) : RouteState
}

object MapHelpers {
    const val MALANG_RAYA_CENTER_LAT = -8.02
    const val MALANG_RAYA_CENTER_LNG = 112.61
    const val MALANG_RAYA_DEFAULT_ZOOM = 10.5

    fun filterDestinations(
        destinations: List<TourismDestination>,
        category: DestinationCategoryId,
        region: DestinationRegion,
        searchQuery: String
    ): List<TourismDestination> {
        val query = searchQuery.trim().lowercase()
        return destinations.filter { dest ->
            val matchesCategory =
                category == DestinationCategoryId.SEMUA || dest.category == category
            val matchesRegion =
                region == DestinationRegion.SEMUA || dest.region == region
            val matchesSearch = query.isEmpty() ||
                dest.name.lowercase().contains(query) ||
                dest.district.lowercase().contains(query) ||
                dest.region.label.lowercase().contains(query) ||
                dest.categoryLabel.lowercase().contains(query)
            matchesCategory && matchesRegion && matchesSearch
        }
    }

    fun clusterDestinations(
        destinations: List<TourismDestination>,
        zoom: Double,
        tripDestinationIds: List<String>
    ): List<DestinationCluster> {
        if (zoom >= 11.0 || destinations.size <= 6) {
            return destinations.map { item ->
                DestinationCluster(id = item.id, lat = item.lat, lng = item.lng, items = listOf(item))
            }
        }

        val thresholdDeg = if (zoom <= 9.5) 0.085 else 0.045
        val clusters = mutableListOf<MutableList<TourismDestination>>()

        for (dest in destinations) {
            if (tripDestinationIds.contains(dest.id)) {
                clusters.add(mutableListOf(dest))
                continue
            }

            val existing = clusters.find { group ->
                group.all { !tripDestinationIds.contains(it.id) } &&
                    abs(group.map { it.lat }.average() - dest.lat) <= thresholdDeg &&
                    abs(group.map { it.lng }.average() - dest.lng) <= thresholdDeg
            }

            if (existing != null) {
                existing.add(dest)
            } else {
                clusters.add(mutableListOf(dest))
            }
        }

        return clusters.map { group ->
            if (group.size == 1) {
                val item = group.first()
                DestinationCluster(id = item.id, lat = item.lat, lng = item.lng, items = group)
            } else {
                DestinationCluster(
                    id = "cluster-${group.first().id}",
                    lat = group.map { it.lat }.average(),
                    lng = group.map { it.lng }.average(),
                    items = group
                )
            }
        }
    }

    fun buildGoogleMapsLink(lat: Double, lng: Double, label: String? = null): String {
        val query = if (!label.isNullOrBlank()) "$lat,$lng ($label)" else "$lat,$lng"
        return "https://www.google.com/maps/search/?api=1&query=${Uri.encode(query)}"
    }

    fun formatDistanceKm(distanceMeters: Double): Double =
        ((distanceMeters / 1000.0) * 10.0).roundToInt() / 10.0

    fun formatDurationMinutes(durationSeconds: Double): Int =
        maxOf(1, (durationSeconds / 60.0).roundToInt())

    fun formatDurationReadable(totalMinutes: Int): String {
        if (totalMinutes < 60) return "$totalMinutes menit"
        val hours = totalMinutes / 60
        val mins = totalMinutes % 60
        return if (mins == 0) "$hours jam" else "$hours jam $mins menit"
    }
}

@Serializable
private data class OsrmResponse(
    val code: String? = null,
    val routes: List<OsrmRoute> = emptyList()
)

@Serializable
private data class OsrmRoute(
    val distance: Double = 0.0,
    val duration: Double = 0.0,
    val geometry: OsrmGeometry? = null
)

@Serializable
private data class OsrmGeometry(
    val coordinates: List<List<Double>> = emptyList()
)

object OsrmRouteService {
    private val client by lazy {
        HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                    }
                )
            }
        }
    }

    fun buildOsrmRouteUrl(waypoints: List<TourismDestination>): String {
        val coordsParam = waypoints.joinToString(";") { "${it.lng},${it.lat}" }
        return "https://router.project-osrm.org/route/v1/driving/$coordsParam?overview=full&geometries=geojson"
    }

    suspend fun fetchRoadRoute(waypoints: List<TourismDestination>): RouteState {
        if (waypoints.size < 2) return RouteState.Idle

        return try {
            val url = buildOsrmRouteUrl(waypoints)
            val data: OsrmResponse = client.get(url).body()
            val route = data.routes.firstOrNull()
            val rawCoords = route?.geometry?.coordinates.orEmpty()

            if (data.code != "Ok" || route == null || rawCoords.isEmpty()) {
                RouteState.Unavailable("Rute jalan tidak ditemukan oleh layanan routing.")
            } else {
                val points = rawCoords.mapNotNull { pair ->
                    if (pair.size >= 2) LatLngPoint(lat = pair[1], lng = pair[0]) else null
                }
                RouteState.Success(
                    coordinates = points,
                    distanceKm = MapHelpers.formatDistanceKm(route.distance),
                    durationMinutes = MapHelpers.formatDurationMinutes(route.duration)
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            RouteState.Unavailable(
                "Rute jalan dari OSRM tidak dapat dimuat saat ini. Anda tetap dapat memesan rute destinasi ini via WhatsApp."
            )
        }
    }
}
