package com.example.data

import com.example.model.AdvantageItem
import com.example.model.CoverageArea
import com.example.model.ServiceIconType
import com.example.model.ServiceItem

object ServicesRepository {
    val services: List<ServiceItem> = listOf(
        ServiceItem(
            id = "harian",
            number = "01",
            title = "Rental Mobil Harian",
            shortTitle = "Sewa Harian",
            summary =
                "Solusi praktis untuk kebutuhan mobilitas singkat di Malang dan Batu, mulai dari agenda keluarga, wisuda, hingga kunjungan bisnis satu hari.",
            highlights = listOf(
                "Jadwal penjemputan fleksibel",
                "Pilihan City Car hingga Minibus",
                "Unit bersih & siap pakai"
            ),
            recommendedVehicles = listOf("Honda Brio", "Toyota Avanza", "Toyota Hiace"),
            iconType = ServiceIconType.CLOCK
        ),
        ServiceItem(
            id = "mingguan",
            number = "02",
            title = "Rental Mobil Mingguan",
            shortTitle = "Sewa Mingguan",
            summary =
                "Paket sewa beberapa hari hingga mingguan untuk tamu proyek, liburan panjang keluarga besar, atau kegiatan operasional tim lapangan.",
            highlights = listOf(
                "Perawatan unit terpantau rutin",
                "Dukungan admin responsif setiap hari",
                "Penggantian unit cepat bila darurat"
            ),
            recommendedVehicles = listOf("Toyota Avanza", "Honda Brio", "Toyota Hiace"),
            iconType = ServiceIconType.CALENDAR_DAYS
        ),
        ServiceItem(
            id = "bulanan",
            number = "03",
            title = "Rental Mobil Bulanan",
            shortTitle = "Sewa Bulanan",
            summary =
                "Layanan kontrak operasional kendaraan untuk instansi, perusahaan, dan ekspatriat di area Malang Raya tanpa repot biaya perawatan.",
            highlights = listOf(
                "Administrasi kontrak rapi & jelas",
                "Servis berkala terjadwal",
                "Penyesuaian armada sesuai kebutuhan divisi"
            ),
            recommendedVehicles = listOf("Toyota Avanza", "Honda Brio"),
            iconType = ServiceIconType.BUILDING
        ),
        ServiceItem(
            id = "dengan-sopir",
            number = "04",
            title = "Rental Mobil dengan Sopir",
            shortTitle = "Dengan Sopir",
            summary =
                "Nikmati perjalanan santai tanpa lelah menyetir bersama pengemudi profesional yang santun, tepat waktu, dan menguasai rute Jawa Timur.",
            highlights = listOf(
                "Driver hafal jalur wisata & alternatif",
                "Berpenampilan rapi & komunikatif",
                "Aman untuk rute pegunungan & luar kota"
            ),
            recommendedVehicles = listOf("Toyota Avanza", "Toyota Hiace", "Isuzu Elf Long"),
            iconType = ServiceIconType.USER_CHECK
        ),
        ServiceItem(
            id = "lepas-kunci",
            number = "05",
            title = "Rental Mobil Lepas Kunci",
            shortTitle = "Lepas Kunci",
            summary =
                "Kebebasan berkendara dengan privasi penuh untuk unit tertentu (tersedia sesuai syarat verifikasi data dan ketersediaan armada).",
            highlights = listOf(
                "Privasi perjalanan terjaga penuh",
                "Unit matic & manual terawat",
                "Proses verifikasi cepat via WhatsApp"
            ),
            recommendedVehicles = listOf("Honda Brio", "Toyota Avanza"),
            iconType = ServiceIconType.KEY_ROUND
        ),
        ServiceItem(
            id = "antar-jemput-bandara",
            number = "06",
            title = "Antar Jemput Bandara & Stasiun",
            shortTitle = "Antar Jemput Bandara",
            summary =
                "Layanan penjemputan dan pengantaran tepat waktu ke Bandara Abdulrachman Saleh Malang, Bandara Juanda Surabaya, serta Stasiun Malang.",
            highlights = listOf(
                "Pantauan jadwal kedatangan pesawat/kereta",
                "Penjemputan langsung di pintu kedatangan",
                "Kapasitas koper terjamin"
            ),
            recommendedVehicles = listOf("Toyota Avanza", "Toyota Hiace", "Isuzu Elf Long"),
            iconType = ServiceIconType.PLANE
        ),
        ServiceItem(
            id = "perjalanan-wisata",
            number = "07",
            title = "Perjalanan Wisata & Travel Malang",
            shortTitle = "Wisata Bromo & Batu",
            summary =
                "Rencanakan trip nyaman ke Gunung Bromo, Kota Wisata Batu, Pantai Malang Selatan, hingga rute wisata Jawa Timur dan Bali.",
            highlights = listOf(
                "Rute wisata fleksibel sesuai itinerary Anda",
                "Rekomendasi spot & waktu tempuh optimal",
                "Cocok untuk keluarga maupun private trip"
            ),
            recommendedVehicles = listOf("Toyota Hiace", "Toyota Avanza", "Isuzu Elf Long"),
            iconType = ServiceIconType.MOUNTAIN
        ),
        ServiceItem(
            id = "sewa-rombongan",
            number = "08",
            title = "Sewa Kendaraan Rombongan",
            shortTitle = "Sewa Rombongan",
            summary =
                "Transportasi terpadu untuk outing kantor, study tour, kunjungan kerja, maupun acara keluarga besar menggunakan Hiace dan Elf Long.",
            highlights = listOf(
                "Kapasitas 14 hingga 19 penumpang per unit",
                "Bisa pesan lebih dari satu armada sekaligus",
                "Koordinasi titik kumpul bersama panitia"
            ),
            recommendedVehicles = listOf("Toyota Hiace", "Isuzu Elf Long"),
            iconType = ServiceIconType.USERS
        )
    )

    val advantages: List<AdvantageItem> = listOf(
        AdvantageItem(
            number = "01",
            title = "Armada Terawat & Bersih",
            description =
                "Setiap unit menjalani pemeriksaan mesin, pengereman, AC, dan sterilisasi kabin sebelum diserahkan kepada pelanggan."
        ),
        AdvantageItem(
            number = "02",
            title = "Pengemudi Andal & Santun",
            description =
                "Driver berpengalaman di jalur perkotaan Malang, tanjakan Batu, hingga rute pegunungan Bromo dengan standar berkendara aman."
        ),
        AdvantageItem(
            number = "03",
            title = "Respon Cepat via WhatsApp",
            description =
                "Tanpa formulir berbelit atau registrasi akun. Konsultasi unit, jadwal, dan penawaran langsung terhubung ke admin kami."
        ),
        AdvantageItem(
            number = "04",
            title = "Fleksibel Sesuai Rencana Anda",
            description =
                "Kebutuhan harian, antar jemput bandara, hingga wisata rombongan dapat disesuaikan dengan durasi, rute, dan jumlah peserta."
        )
    )

    val coverageAreas: List<CoverageArea> = listOf(
        CoverageArea(
            region = "Kota Malang",
            summary =
                "Penjemputan cepat di Lowokwaru, Klojen, Blimbing, Sukun, Kedungkandang, Stasiun Malang Kota Baru, hingga Kayutangan Heritage."
        ),
        CoverageArea(
            region = "Kota Wisata Batu",
            summary =
                "Layanan wisata harian ke Kecamatan Batu, Junrejo, Bumiaji, Jatim Park 1–3, Museum Angkut, Paralayang Gunung Banyak, dan Selecta."
        ),
        CoverageArea(
            region = "Kabupaten Malang & Bromo",
            summary =
                "Rute fleksibel menuju Singosari, Lawang, Kepanjen, Tumpang, jalur wisata Gunung Bromo Sunrise, serta Pantai Balekambang dan Tiga Warna."
        ),
        CoverageArea(
            region = "Bandara & Lintas Jawa Timur",
            summary =
                "Antar jemput Bandara Abdulrachman Saleh, Bandara Juanda Surabaya, Stasiun Gubeng, serta perjalanan dinas ke Surabaya, Banyuwangi, dan Bali."
        )
    )
}
