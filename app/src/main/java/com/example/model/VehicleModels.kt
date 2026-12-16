package com.example.model

import androidx.annotation.DrawableRes

enum class VehicleCategoryId(val id: String, val label: String) {
    ALL("all", "Semua Armada"),
    MINIBUS("minibus", "Toyota Hiace"),
    MPV("mpv", "Toyota Avanza"),
    CITY_CAR("city-car", "Honda Brio"),
    ROMBONGAN("rombongan", "Isuzu Elf Long")
}

data class VehicleGalleryItem(
    val id: String,
    @DrawableRes val imageRes: Int,
    val alt: String,
    val caption: String
)

data class Vehicle(
    val id: String,
    val slug: String,
    val name: String,
    val category: String,
    val categoryId: VehicleCategoryId,
    val capacity: String,
    val capacityNumber: Int,
    val transmission: String,
    val fuel: String,
    val luggage: String,
    @DrawableRes val mainImageRes: Int,
    val mainImageAlt: String,
    val gallery: List<VehicleGalleryItem>,
    val facilities: List<String>,
    val shortDescription: String,
    val fullDescription: String,
    val idealRoutes: List<String>,
    val routeStops: List<String>,
    val terms: List<String>
)
