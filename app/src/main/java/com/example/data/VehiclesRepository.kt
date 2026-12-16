package com.example.data

import com.example.R
import com.example.model.Vehicle
import com.example.model.VehicleCategoryId
import com.example.model.VehicleGalleryItem

object VehiclesRepository {
    val categories: List<VehicleCategoryId> = VehicleCategoryId.entries

    val vehicles: List<Vehicle> = listOf(
        Vehicle(
            id = "hiace",
            slug = "toyota-hiace",
            name = "Toyota Hiace",
            category = "Minibus Eksekutif",
            categoryId = VehicleCategoryId.MINIBUS,
            capacity = "14–15 Penumpang",
            capacityNumber = 15,
            transmission = "Manual / Executive",
            fuel = "Diesel Hemat & Bertenaga",
            luggage = "Bagasi Kabin Luas (12–15 Koper)",
            mainImageRes = R.drawable.img_fleet_toyota_hiace,
            mainImageAlt = "Rental Hiace Malang eksterior putih bersih siap antar jemput wisata",
            gallery = listOf(
                VehicleGalleryItem(
                    id = "hiace-ext",
                    imageRes = R.drawable.img_fleet_toyota_hiace,
                    alt = "Tampak depan dan samping Toyota Hiace armada rental mobil Malang",
                    caption = "Eksterior bersih terawat untuk perjalanan keluarga besar & korporat"
                ),
                VehicleGalleryItem(
                    id = "hiace-int",
                    imageRes = R.drawable.img_travel_cabin_interior,
                    alt = "Interior kabin luas Toyota Hiace dengan kursi reclining untuk travel Malang",
                    caption = "Kabin tinggi dengan legroom lega dan AC merata hingga baris belakang"
                ),
                VehicleGalleryItem(
                    id = "hiace-route",
                    imageRes = R.drawable.img_hero_rental_malang,
                    alt = "Perjalanan travel Malang menuju Gunung Bromo menggunakan armada eksekutif",
                    caption = "Siap melayani rute Malang, Batu, Bromo, dan lintas kota Jawa Timur"
                )
            ),
            facilities = listOf(
                "AC Ceiling Ducting Dingin Merata",
                "Kursi Reclining Seat Ergonomis",
                "Audio & Hiburan Multimedia",
                "Port Charger USB di Setiap Baris",
                "Suspensi Nyaman Perjalanan Jauh",
                "Driver Berpengalaman & Ramah"
            ),
            shortDescription =
                "Minibus premium berkapasitas hingga 15 penumpang dengan kabin lega untuk wisata keluarga, tamu VIP, dan perjalanan dinas.",
            fullDescription =
                "Toyota Hiace menjadi pilihan utama layanan rental Hiace Malang bagi rombongan keluarga, tamu perusahaan, maupun wisata eksekutif ke Bromo dan Batu. Desain kabin beratap tinggi memudahkan pergerakan di dalam kendaraan, dipadukan dengan suspensi stabil dan pendingin kabin yang merata di setiap baris kursi.",
            idealRoutes = listOf(
                "Malang – Gunung Bromo",
                "Kota Wisata Batu",
                "Bandara Juanda – Malang",
                "Tour Jawa & Bali"
            ),
            routeStops = listOf(
                "Pool Soekarno-Hatta",
                "Stasiun Malang",
                "Kota Wisata Batu",
                "Bromo Sunrise",
                "Bandara Juanda"
            ),
            terms = listOf(
                "Tersedia layanan dengan sopir profesional berpengalaman rute Malang & Jawa Timur.",
                "Ketersediaan unit dipastikan setelah konfirmasi jadwal melalui WhatsApp admin.",
                "Kondisi unit selalu dicek kelayakan mesin, ban, dan kebersihan kabin sebelum berangkat.",
                "Penyesuaian titik jemput (bandara, stasiun, hotel, atau rumah) tanpa ribet."
            )
        ),
        Vehicle(
            id = "avanza",
            slug = "toyota-avanza",
            name = "Toyota Avanza",
            category = "MPV Keluarga",
            categoryId = VehicleCategoryId.MPV,
            capacity = "6–7 Penumpang",
            capacityNumber = 7,
            transmission = "Manual / Automatic",
            fuel = "Bensin Efisien",
            luggage = "4–5 Koper Sedang",
            mainImageRes = R.drawable.img_fleet_toyota_avanza,
            mainImageAlt = "Rental Avanza Malang warna abu-abu metalik siap untuk perjalanan keluarga",
            gallery = listOf(
                VehicleGalleryItem(
                    id = "avanza-ext",
                    imageRes = R.drawable.img_fleet_toyota_avanza,
                    alt = "Toyota Avanza armada sewa mobil Malang di jalur wisata Batu",
                    caption = "Unit Toyota Avanza terbaru yang tangguh di tanjakan Batu maupun jalan tol"
                ),
                VehicleGalleryItem(
                    id = "avanza-route",
                    imageRes = R.drawable.img_hero_rental_malang,
                    alt = "Armada travel Malang melintasi jalur pegunungan Jawa Timur",
                    caption = "Nyaman untuk perjalanan keluarga, antar jemput bandara, dan agenda bisnis"
                ),
                VehicleGalleryItem(
                    id = "avanza-int",
                    imageRes = R.drawable.img_travel_cabin_interior,
                    alt = "Suasana kabin bersih dan rapi armada rental mobil Malang",
                    caption = "Kabin bersih bebas asap rokok dengan pendingin udara ganda"
                )
            ),
            facilities = listOf(
                "AC Double Blower Sejuk",
                "Kabin 3 Baris Fleksibel",
                "Head Unit Bluetooth & USB",
                "Kursi ISOFIX Ramah Anak",
                "Opsi Dengan Sopir atau Lepas Kunci",
                "Perawatan Berkala Bengkel Resmi"
            ),
            shortDescription =
                "MPV serbaguna andalan keluarga dan eksekutif untuk mobilitas di Malang Raya, Batu, hingga antar jemput Bandara Juanda.",
            fullDescription =
                "Layanan rental Avanza Malang kami menghadirkan unit generasi terbaru yang lincah menembus lalu lintas perkotaan sekaligus nyaman di rute pegunungan Batu dan Pujon. Sangat ideal untuk liburan keluarga kecil, perjalanan kerja, atau antar jemput bandara dengan bagasi fleksibel.",
            idealRoutes = listOf(
                "City Tour Malang",
                "Wisata Keluarga Batu",
                "Drop Bandara Abdulrachman Saleh",
                "Bandara Juanda Surabaya"
            ),
            routeStops = listOf(
                "Pool Soekarno-Hatta",
                "Bandara Abd. Saleh",
                "Jatim Park Batu",
                "Pantai Malang Selatan"
            ),
            terms = listOf(
                "Tersedia pilihan sewa dengan sopir maupun lepas kunci (sesuai persyaratan verifikasi).",
                "Durasi pemakaian fleksibel untuk harian, mingguan, hingga kontrak bulanan perusahaan.",
                "Setiap unit diserahkan dalam kondisi bersih, wangi, dan tangki bahan bakar terukur.",
                "Konsultasi rute wisata dan penjadwalan langsung dibantu tim admin via WhatsApp."
            )
        ),
        Vehicle(
            id = "brio",
            slug = "honda-brio",
            name = "Honda Brio",
            category = "City Car",
            categoryId = VehicleCategoryId.CITY_CAR,
            capacity = "4–5 Penumpang",
            capacityNumber = 5,
            transmission = "Automatic (CVT) / Manual",
            fuel = "Irit Bahan Bakar",
            luggage = "2–3 Koper Kabin",
            mainImageRes = R.drawable.img_fleet_honda_brio,
            mainImageAlt = "Rental Brio Malang city car kompak modern di area hotel kota",
            gallery = listOf(
                VehicleGalleryItem(
                    id = "brio-ext",
                    imageRes = R.drawable.img_fleet_honda_brio,
                    alt = "Honda Brio RS kuning metalik armada rental mobil Malang",
                    caption = "Lincah untuk mobilitas jalanan kota Malang, kampus, dan destinasi kafe"
                ),
                VehicleGalleryItem(
                    id = "brio-int",
                    imageRes = R.drawable.img_travel_cabin_interior,
                    alt = "Interior kabin nyaman armada sewa mobil Malang",
                    caption = "Kabin ringkas, modern, dan bersih untuk perjalanan personal maupun pasangan"
                ),
                VehicleGalleryItem(
                    id = "brio-route",
                    imageRes = R.drawable.img_hero_rental_malang,
                    alt = "Layanan travel dan sewa mobil Malang Raya",
                    caption = "Responsif dan efisien untuk kebutuhan harian maupun akhir pekan"
                )
            ),
            facilities = listOf(
                "Transmisi Halus & Mudah Dikendarai",
                "Konsumsi BBM Sangat Efisien",
                "AC Digital Dingin",
                "Audio Touchscreen & Koneksi Smartphone",
                "Ukuran Ringkas Mudah Parkir",
                "Opsi Lepas Kunci atau Dengan Sopir"
            ),
            shortDescription =
                "City car gesit dan hemat bahan bakar untuk perjalanan personal, pasangan, mahasiswa, dan agenda kerja dalam kota Malang.",
            fullDescription =
                "Untuk kebutuhan rental Brio Malang yang praktis dan lincah, Honda Brio menawarkan kenyamanan berkendara di jalanan perkotaan yang padat maupun area parkir pusat perbelanjaan dan kuliner. Cocok untuk kunjungan kerja singkat, acara keluarga, maupun eksplorasi destinasi populer di Malang dan Batu.",
            idealRoutes = listOf(
                "Pusat Kota Malang",
                "Area Kampus & Bisnis",
                "Kuliner & Kafe Batu",
                "Stasiun Malang Kota Baru"
            ),
            routeStops = listOf(
                "Pool Soekarno-Hatta",
                "Stasiun Malang",
                "Kayutangan Heritage",
                "Alun-Alun Batu"
            ),
            terms = listOf(
                "Dapat disewa dengan sopir maupun lepas kunci sesuai ketentuan dan ketersediaan unit.",
                "Wajib menunjukkan identitas resmi yang masih berlaku untuk opsi lepas kunci.",
                "Wilayah penggunaan meliputi Malang Raya dan kota tujuan sesuai kesepakatan awal.",
                "Pemesanan cepat tanpa sistem antre melalui konfirmasi WhatsApp admin."
            )
        ),
        Vehicle(
            id = "elf-long",
            slug = "isuzu-elf-long",
            name = "Isuzu Elf Long",
            category = "Microbus Rombongan",
            categoryId = VehicleCategoryId.ROMBONGAN,
            capacity = "18–19 Penumpang",
            capacityNumber = 19,
            transmission = "Manual Heavy-Duty",
            fuel = "Diesel Torsi Besar",
            luggage = "Ruang Bagasi Rombongan Besar",
            mainImageRes = R.drawable.img_fleet_isuzu_elf_long,
            mainImageAlt = "Rental Elf Long Malang microbus wisata di kawasan pegunungan Jawa Timur",
            gallery = listOf(
                VehicleGalleryItem(
                    id = "elf-ext",
                    imageRes = R.drawable.img_fleet_isuzu_elf_long,
                    alt = "Isuzu Elf Long putih armada sewa kendaraan rombongan Malang",
                    caption = "Sasis panjang berkapasitas hingga 19 penumpang untuk rombongan besar"
                ),
                VehicleGalleryItem(
                    id = "elf-int",
                    imageRes = R.drawable.img_travel_cabin_interior,
                    alt = "Interior kursi berbaris nyaman pada armada Isuzu Elf Long Malang",
                    caption = "Susunan kursi lega dengan jarak pandang luas dan AC individual"
                ),
                VehicleGalleryItem(
                    id = "elf-route",
                    imageRes = R.drawable.img_hero_rental_malang,
                    alt = "Perjalanan wisata rombongan Jawa Timur menggunakan Isuzu Elf Long",
                    caption = "Tangguh untuk jalur wisata pegunungan, pantai selatan, dan luar kota"
                )
            ),
            facilities = listOf(
                "Kapasitas Hingga 19 Kursi Nyaman",
                "AC Ducting Per Kepala Sejuk",
                "Mikrofon & Sistem Audio Karaoke",
                "Bagasi Belakang & Rak Atas Lega",
                "Suspensi Kuat Jalur Pegunungan",
                "Sopir Spesialis Rute Rombongan"
            ),
            shortDescription =
                "Microbus berkapasitas hingga 19 kursi untuk study tour, outing kantor, ziarah, dan perjalanan wisata rombongan antar kota.",
            fullDescription =
                "Layanan rental Elf Long Malang hadir menjawab kebutuhan transportasi grup besar dalam satu kendaraan yang solid dan terkoordinasi. Dengan tenaga mesin diesel yang andal di jalur menanjak serta kabin lapang, perjalanan rombongan menuju Bromo, Pantai Tiga Warna, maupun luar kota Jawa-Bali tetap terasa nyaman.",
            idealRoutes = listOf(
                "Outing & Gathering Kantor",
                "Pantai Malang Selatan",
                "Tour Bromo – Ijen",
                "Ziarah & Study Tour"
            ),
            routeStops = listOf(
                "Pool Soekarno-Hatta",
                "Pantai Balekambang",
                "Kawasan Bromo",
                "Surabaya / Banyuwangi"
            ),
            terms = listOf(
                "Disertakan pengemudi berpengalaman yang menguasai rute wisata dan medan tanjakan.",
                "Waktu penjemputan dan titik kumpul rombongan disesuaikan jadwal panitia.",
                "Kapasitas maksimal penumpang tetap memperhatikan kenyamanan dan ruang bagasi.",
                "Informasi ketersediaan tanggal dan detail penawaran dikonsultasikan via WhatsApp."
            )
        )
    )

    fun getBySlug(slug: String): Vehicle? = vehicles.find { it.slug == slug }
}
