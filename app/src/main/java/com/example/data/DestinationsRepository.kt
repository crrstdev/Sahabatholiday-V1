package com.example.data

import android.graphics.Color
import com.example.R
import com.example.model.DestinationCategoryId
import com.example.model.DestinationRegion
import com.example.model.DistrictLabel
import com.example.model.LatLngPoint
import com.example.model.MarkerColorTheme
import com.example.model.RegionBoundary
import com.example.model.TourismDestination

object DestinationsRepository {
    val defaultTripIds: List<String> = listOf(
        "kayutangan-heritage",
        "jatim-park-2",
        "museum-angkut",
        "paralayang-gunung-banyak"
    )

    val destinations: List<TourismDestination> = listOf(
        TourismDestination(
            id = "kayutangan-heritage",
            name = "Kayutangan Heritage",
            region = DestinationRegion.KOTA_MALANG,
            district = "Kec. Klojen",
            category = DestinationCategoryId.WISATA_KOTA,
            categoryLabel = "Wisata Kota",
            colorTheme = MarkerColorTheme.MERAH,
            isFeatured = true,
            lat = -7.9774,
            lng = 112.6305,
            imageRes = R.drawable.img_tourism_kota_malang,
            imageAlt = "Kawasan Kayutangan Heritage di pusat Kota Malang",
            shortDescription =
                "Kawasan koridor bersejarah di jantung Kota Malang dengan arsitektur kolonial klasik, kafe tematik, dan suasana jalanan malam yang hidup.",
            recommendedVehicle = "Honda Brio / Toyota Avanza"
        ),
        TourismDestination(
            id = "kampung-jodipan",
            name = "Kampung Warna-Warni Jodipan",
            region = DestinationRegion.KOTA_MALANG,
            district = "Kec. Blimbing",
            category = DestinationCategoryId.WISATA_KOTA,
            categoryLabel = "Wisata Kota",
            colorTheme = MarkerColorTheme.ORANYE,
            isFeatured = false,
            lat = -7.9831,
            lng = 112.6378,
            imageRes = R.drawable.img_tourism_kota_malang,
            imageAlt = "Kampung Warna-Warni Jodipan tepi Sungai Brantas Malang",
            shortDescription =
                "Destinasi ikonik tepi Sungai Brantas dengan deretan rumah penuh warna, jembatan kaca, dan spot foto urban dekat Stasiun Malang.",
            recommendedVehicle = "Honda Brio / Toyota Avanza"
        ),
        TourismDestination(
            id = "alun-alun-tugu",
            name = "Alun-Alun Tugu Malang",
            region = DestinationRegion.KOTA_MALANG,
            district = "Kec. Klojen",
            category = DestinationCategoryId.WISATA_BUDAYA,
            categoryLabel = "Wisata Budaya",
            colorTheme = MarkerColorTheme.UNGU,
            isFeatured = false,
            lat = -7.9772,
            lng = 112.6338,
            imageRes = R.drawable.img_tourism_resort_malang,
            imageAlt = "Taman Alun-Alun Tugu di depan Balai Kota Malang",
            shortDescription =
                "Landmark bersejarah Kota Malang yang dikelilingi taman teratai, Gedung Balai Kota, dan jalur kuliner legendaris pusat kota.",
            recommendedVehicle = "Honda Brio / Toyota Avanza"
        ),
        TourismDestination(
            id = "museum-brawijaya",
            name = "Museum Brawijaya",
            region = DestinationRegion.KOTA_MALANG,
            district = "Kec. Klojen",
            category = DestinationCategoryId.WISATA_BUDAYA,
            categoryLabel = "Wisata Budaya",
            colorTheme = MarkerColorTheme.UNGU,
            isFeatured = false,
            lat = -7.9722,
            lng = 112.6212,
            imageRes = R.drawable.img_tourism_resort_malang,
            imageAlt = "Museum Brawijaya Jalan Ijen Kota Malang",
            shortDescription =
                "Museum perjuangan kemerdekaan di kawasan Jalan Ijen yang menyimpan koleksi sejarah nasional dan cocok untuk wisata edukasi.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "jatim-park-2",
            name = "Jatim Park 2",
            region = DestinationRegion.KOTA_BATU,
            district = "Kec. Batu",
            category = DestinationCategoryId.WISATA_KELUARGA,
            categoryLabel = "Wisata Keluarga",
            colorTheme = MarkerColorTheme.MERAH,
            isFeatured = true,
            lat = -7.8889,
            lng = 112.5295,
            imageRes = R.drawable.img_tourism_batu_avenue,
            imageAlt = "Kawasan wisata keluarga Jatim Park 2 di Kota Batu",
            shortDescription =
                "Taman wisata edukasi dan satwa terpadu (Batu Secret Zoo & Museum Satwa) yang menjadi tujuan favorit liburan keluarga dan rombongan.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "museum-angkut",
            name = "Museum Angkut",
            region = DestinationRegion.KOTA_BATU,
            district = "Kec. Batu",
            category = DestinationCategoryId.WISATA_KELUARGA,
            categoryLabel = "Wisata Keluarga",
            colorTheme = MarkerColorTheme.ORANYE,
            isFeatured = true,
            lat = -7.8788,
            lng = 112.5197,
            imageRes = R.drawable.img_tourism_wisata_keluarga,
            imageAlt = "Museum Angkut destinasi transportasi klasik Kota Batu",
            shortDescription =
                "Museum transportasi modern pertama di Asia Tenggara dengan zona tematik berbagai negara dan koleksi kendaraan klasik lintas era.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "paralayang-gunung-banyak",
            name = "Paralayang Gunung Banyak",
            region = DestinationRegion.KOTA_BATU,
            district = "Kec. Batu",
            category = DestinationCategoryId.WISATA_PEGUNUNGAN,
            categoryLabel = "Wisata Pegunungan",
            colorTheme = MarkerColorTheme.HIJAU,
            isFeatured = true,
            lat = -7.8565,
            lng = 112.4955,
            imageRes = R.drawable.img_tourism_pegunungan_malang,
            imageAlt = "Panorama pegunungan dari bukit Paralayang Gunung Banyak Kota Batu",
            shortDescription =
                "Spot panorama puncak Gunung Banyak untuk menikmati pemandangan Kota Batu dari ketinggian, udara sejuk, dan wisata taman langit.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "taman-selecta",
            name = "Taman Rekreasi Selecta",
            region = DestinationRegion.KOTA_BATU,
            district = "Kec. Bumiaji",
            category = DestinationCategoryId.WISATA_ALAM,
            categoryLabel = "Wisata Alam",
            colorTheme = MarkerColorTheme.HIJAU,
            isFeatured = false,
            lat = -7.818,
            lng = 112.5252,
            imageRes = R.drawable.img_tourism_batu_avenue,
            imageAlt = "Taman bunga pegunungan Selecta Bumiaji Kota Batu",
            shortDescription =
                "Taman bunga dataran tinggi berudara sejuk di lereng Gunung Arjuno dengan kolam renang alami dan wahana santai keluarga.",
            recommendedVehicle = "Toyota Avanza / Isuzu Elf Long"
        ),
        TourismDestination(
            id = "coban-rondo",
            name = "Air Terjun Coban Rondo",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Pujon",
            category = DestinationCategoryId.AIR_TERJUN,
            categoryLabel = "Air Terjun",
            colorTheme = MarkerColorTheme.BIRU,
            isFeatured = false,
            lat = -7.8848,
            lng = 112.4774,
            imageRes = R.drawable.img_tourism_pegunungan_malang,
            imageAlt = "Kawasan hutan pinus dan Air Terjun Coban Rondo Pujon",
            shortDescription =
                "Air terjun setinggi 84 meter di kawasan hutan pinus Pujon yang dilengkapi taman labirin dan area berkemah mudah dijangkau kendaraan.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "kebun-teh-wonosari",
            name = "Kebun Teh Wonosari Lawang",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Lawang",
            category = DestinationCategoryId.WISATA_ALAM,
            categoryLabel = "Wisata Alam",
            colorTheme = MarkerColorTheme.HIJAU,
            isFeatured = false,
            lat = -7.8213,
            lng = 112.6435,
            imageRes = R.drawable.img_tourism_pegunungan_malang,
            imageAlt = "Hamparan hijau Kebun Teh Wonosari Lawang Kabupaten Malang",
            shortDescription =
                "Agrowisata perkebunan teh di lereng Gunung Arjuno sisi utara Malang dengan jalur jalan kaki asri dan udara pagi yang segar.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "candi-singosari",
            name = "Candi Singosari",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Singosari",
            category = DestinationCategoryId.WISATA_BUDAYA,
            categoryLabel = "Wisata Budaya",
            colorTheme = MarkerColorTheme.UNGU,
            isFeatured = false,
            lat = -7.8878,
            lng = 112.6638,
            imageRes = R.drawable.img_tourism_resort_malang,
            imageAlt = "Situs bersejarah Candi Singosari di Kabupaten Malang",
            shortDescription =
                "Peninggalan bersejarah Kerajaan Singhasari dengan arsitektur batu andesit megah dan arca Dwarapala di jalur Malang–Surabaya.",
            recommendedVehicle = "Honda Brio / Toyota Avanza"
        ),
        TourismDestination(
            id = "coban-pelangi",
            name = "Air Terjun Coban Pelangi",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Poncokusumo",
            category = DestinationCategoryId.AIR_TERJUN,
            categoryLabel = "Air Terjun",
            colorTheme = MarkerColorTheme.BIRU,
            isFeatured = false,
            lat = -8.0124,
            lng = 112.8617,
            imageRes = R.drawable.img_tourism_pegunungan_malang,
            imageAlt = "Air Terjun Coban Pelangi di jalur menuju Bromo Poncokusumo",
            shortDescription =
                "Air terjun alami di kawasan Taman Nasional Bromo Tengger Semeru yang kerap memancarkan bias pelangi saat matahari pagi.",
            recommendedVehicle = "Toyota Avanza / Toyota Hiace"
        ),
        TourismDestination(
            id = "gerbang-bromo-tumpang",
            name = "Jalur Wisata Bromo via Tumpang",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Tumpang",
            category = DestinationCategoryId.WISATA_PEGUNUNGAN,
            categoryLabel = "Wisata Pegunungan",
            colorTheme = MarkerColorTheme.MERAH,
            isFeatured = true,
            lat = -8.0017,
            lng = 112.7623,
            imageRes = R.drawable.img_tourism_bromo_highland,
            imageAlt = "Jalur wisata pegunungan Gunung Bromo melalui Tumpang Malang",
            shortDescription =
                "Pintu akses utama wisata Gunung Bromo dari Malang Raya dengan titik transit shuttle dan panorama perbukitan Tengger.",
            recommendedVehicle = "Toyota Hiace / Isuzu Elf Long"
        ),
        TourismDestination(
            id = "pantai-balekambang",
            name = "Pantai Balekambang",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Bantur",
            category = DestinationCategoryId.PANTAI,
            categoryLabel = "Pantai",
            colorTheme = MarkerColorTheme.MERAH,
            isFeatured = true,
            lat = -8.4036,
            lng = 112.5393,
            imageRes = R.drawable.img_tourism_bromo_highland,
            imageAlt = "Pantai Balekambang pesisir selatan Kabupaten Malang",
            shortDescription =
                "Pantai ikonik Malang Selatan dengan garis pantai landai, batu karang, dan Pura Amerta Jati di atas pulau kecil yang dihubungkan jembatan.",
            recommendedVehicle = "Toyota Hiace / Isuzu Elf Long"
        ),
        TourismDestination(
            id = "pantai-tiga-warna",
            name = "Pantai Tiga Warna (Clungup)",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Sumbermanjing Wetan",
            category = DestinationCategoryId.PANTAI,
            categoryLabel = "Pantai",
            colorTheme = MarkerColorTheme.BIRU,
            isFeatured = false,
            lat = -8.4392,
            lng = 112.678,
            imageRes = R.drawable.img_tourism_pegunungan_malang,
            imageAlt = "Kawasan konservasi pesisir Pantai Tiga Warna Malang Selatan",
            shortDescription =
                "Kawasan konservasi mangrove dan teluk bergradasi tiga warna air laut yang jernih untuk snorkeling serta wisata alam pesisir.",
            recommendedVehicle = "Toyota Hiace / Isuzu Elf Long"
        ),
        TourismDestination(
            id = "waduk-karangkates",
            name = "Waduk Karangkates",
            region = DestinationRegion.KABUPATEN_MALANG,
            district = "Kec. Sumberpucung",
            category = DestinationCategoryId.WISATA_ALAM,
            categoryLabel = "Wisata Alam",
            colorTheme = MarkerColorTheme.HIJAU,
            isFeatured = false,
            lat = -8.1592,
            lng = 112.448,
            imageRes = R.drawable.img_tourism_batu_avenue,
            imageAlt = "Pemandangan perairan Waduk Karangkates Kabupaten Malang",
            shortDescription =
                "Bendungan terbesar di Jawa Timur dengan taman tepi danau, panorama perairan luas, dan jalur akses nyaman untuk rombongan.",
            recommendedVehicle = "Toyota Avanza / Isuzu Elf Long"
        )
    )

    val boundaries: List<RegionBoundary> = listOf(
        RegionBoundary(
            id = "kab-malang",
            name = "Kabupaten Malang",
            strokeColor = Color.argb(150, 10, 37, 64),
            fillColor = Color.argb(14, 10, 37, 64),
            coordinates = listOf(
                LatLngPoint(-7.76, 112.35),
                LatLngPoint(-7.73, 112.56),
                LatLngPoint(-7.76, 112.74),
                LatLngPoint(-7.94, 112.92),
                LatLngPoint(-8.25, 112.91),
                LatLngPoint(-8.46, 112.78),
                LatLngPoint(-8.45, 112.48),
                LatLngPoint(-8.28, 112.34),
                LatLngPoint(-7.98, 112.33),
                LatLngPoint(-7.76, 112.35)
            )
        ),
        RegionBoundary(
            id = "kota-batu",
            name = "Kota Batu",
            strokeColor = Color.argb(170, 22, 163, 74),
            fillColor = Color.argb(20, 22, 163, 74),
            coordinates = listOf(
                LatLngPoint(-7.76, 112.46),
                LatLngPoint(-7.76, 112.58),
                LatLngPoint(-7.89, 112.59),
                LatLngPoint(-7.94, 112.55),
                LatLngPoint(-7.91, 112.46),
                LatLngPoint(-7.83, 112.45),
                LatLngPoint(-7.76, 112.46)
            )
        ),
        RegionBoundary(
            id = "kota-malang",
            name = "Kota Malang",
            strokeColor = Color.argb(200, 245, 183, 0),
            fillColor = Color.argb(24, 245, 183, 0),
            coordinates = listOf(
                LatLngPoint(-7.91, 112.58),
                LatLngPoint(-7.91, 112.68),
                LatLngPoint(-8.03, 112.69),
                LatLngPoint(-8.04, 112.60),
                LatLngPoint(-7.97, 112.57),
                LatLngPoint(-7.91, 112.58)
            )
        )
    )

    val kecamatanLabels: List<DistrictLabel> = listOf(
        DistrictLabel("klojen", "Kec. Klojen", "Kota Malang", -7.977, 112.628),
        DistrictLabel("lowokwaru", "Kec. Lowokwaru", "Kota Malang", -7.944, 112.615),
        DistrictLabel("blimbing", "Kec. Blimbing", "Kota Malang", -7.945, 112.652),
        DistrictLabel("batu", "Kec. Batu", "Kota Batu", -7.875, 112.525),
        DistrictLabel("bumiaji", "Kec. Bumiaji", "Kota Batu", -7.825, 112.532),
        DistrictLabel("pujon", "Kec. Pujon", "Kabupaten Malang", -7.855, 112.465),
        DistrictLabel("lawang", "Kec. Lawang", "Kabupaten Malang", -7.833, 112.692),
        DistrictLabel("singosari", "Kec. Singosari", "Kabupaten Malang", -7.892, 112.668),
        DistrictLabel("tumpang", "Kec. Tumpang", "Kabupaten Malang", -8.003, 112.762),
        DistrictLabel("poncokusumo", "Kec. Poncokusumo", "Kabupaten Malang", -8.032, 112.82),
        DistrictLabel("kepanjen", "Kec. Kepanjen", "Kabupaten Malang", -8.13, 112.572),
        DistrictLabel("bantur", "Kec. Bantur", "Kabupaten Malang", -8.352, 112.565)
    )
}
