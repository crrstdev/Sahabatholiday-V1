package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data object FleetRoute

@Serializable
data class VehicleDetailRoute(val slug: String)

@Serializable
data object TourismMapRoute

@Serializable
data class ServicesRoute(val highlightServiceId: String? = null)

@Serializable
data object AboutRoute

@Serializable
data object ContactRoute
