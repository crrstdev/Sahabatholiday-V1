package com.example.model

enum class ServiceIconType {
    CLOCK,
    CALENDAR_DAYS,
    BUILDING,
    USER_CHECK,
    KEY_ROUND,
    PLANE,
    MOUNTAIN,
    USERS
}

data class ServiceItem(
    val id: String,
    val number: String,
    val title: String,
    val shortTitle: String,
    val summary: String,
    val highlights: List<String>,
    val recommendedVehicles: List<String>,
    val iconType: ServiceIconType
)

data class AdvantageItem(
    val number: String,
    val title: String,
    val description: String
)

data class CoverageArea(
    val region: String,
    val summary: String
)
