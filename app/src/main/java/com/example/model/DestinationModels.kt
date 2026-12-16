package com.example.model

import androidx.annotation.DrawableRes

enum class DestinationCategoryId(
    val id: String,
    val label: String,
    val colorTheme: MarkerColorTheme
) {
    SEMUA("semua", "Semua Destinasi", MarkerColorTheme.MERAH),
    WISATA_ALAM("wisata-alam", "Wisata Alam", MarkerColorTheme.HIJAU),
    PANTAI("pantai", "Pantai", MarkerColorTheme.BIRU),
    AIR_TERJUN("air-terjun", "Air Terjun", MarkerColorTheme.BIRU),
    WISATA_KELUARGA("wisata-keluarga", "Wisata Keluarga", MarkerColorTheme.ORANYE),
    WISATA_BUDAYA("wisata-budaya", "Wisata Budaya", MarkerColorTheme.UNGU),
    WISATA_PEGUNUNGAN("wisata-pegunungan", "Wisata Pegunungan", MarkerColorTheme.HIJAU),
    WISATA_KOTA("wisata-kota", "Wisata Kota", MarkerColorTheme.ORANYE)
}

enum class DestinationRegion(val label: String) {
    SEMUA("Semua Wilayah"),
    KOTA_MALANG("Kota Malang"),
    KOTA_BATU("Kota Batu"),
    KABUPATEN_MALANG("Kabupaten Malang")
}

enum class MarkerColorTheme(val hexColor: Long, val label: String) {
    HIJAU(0xFF16A34AL, "Wisata Alam & Pegunungan"),
    BIRU(0xFF0284C7L, "Wisata Air (Pantai & Air Terjun)"),
    ORANYE(0xFFEA580CL, "Wisata Keluarga & Kota"),
    UNGU(0xFF7C3AEDL, "Wisata Budaya & Sejarah"),
    MERAH(0xFFDC2626L, "Destinasi Unggulan")
}

data class TourismDestination(
    val id: String,
    val name: String,
    val region: DestinationRegion,
    val district: String,
    val category: DestinationCategoryId,
    val categoryLabel: String,
    val colorTheme: MarkerColorTheme,
    val isFeatured: Boolean,
    val lat: Double,
    val lng: Double,
    @DrawableRes val imageRes: Int,
    val imageAlt: String,
    val shortDescription: String,
    val recommendedVehicle: String
)

data class LatLngPoint(val lat: Double, val lng: Double)

data class RegionBoundary(
    val id: String,
    val name: String,
    val strokeColor: Int,
    val fillColor: Int,
    val coordinates: List<LatLngPoint>
)

data class DistrictLabel(
    val id: String,
    val name: String,
    val region: String,
    val lat: Double,
    val lng: Double
)

data class DestinationCluster(
    val id: String,
    val lat: Double,
    val lng: Double,
    val items: List<TourismDestination>
)
