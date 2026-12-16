package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

data class TestimonialItem(
    val id: String,
    val name: String,
    val role: String,
    val organization: String,
    val vehicleUsed: String,
    val tripRoute: String,
    val quote: String
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

data class GalleryPhoto(
    val id: String,
    @DrawableRes val imageRes: Int,
    val alt: String,
    val title: String,
    val location: String
)

object TestimonialsRepository {
    val testimonials: List<TestimonialItem> = listOf(
        TestimonialItem(
            id = "testi-1",
            name = "Andi Prasetyo",
            role = "Manajer Operasional",
            organization = "PT Karya Mandiri Surabaya",
            vehicleUsed = "Toyota Hiace",
            tripRoute = "Bandara Juanda – Malang – Batu (3 Hari)",
            quote =
                "Penjemputan tim kami di Bandara Juanda berjalan sangat tepat waktu. Kabin Hiace bersih, AC dingin, dan sopirnya sangat memahami rute alternatif menuju Batu sehingga jadwal meeting kami tetap terjaga."
        ),
        TestimonialItem(
            id = "testi-2",
            name = "Dewi Kartika",
            role = "Koordinator Acara Keluarga",
            organization = "Keluarga Besar Kartika",
            vehicleUsed = "Isuzu Elf Long",
            tripRoute = "Malang Kota – Kawasan Bromo – Pantai Selatan",
            quote =
                "Kami sewa Elf Long untuk 18 anggota keluarga. Dari komunikasi awal di WhatsApp sampai hari kepulangan semuanya jelas dan ramah. Tanjakan menuju Bromo dilalui dengan halus dan aman."
        ),
        TestimonialItem(
            id = "testi-3",
            name = "Rizky Ramadhan",
            role = "Konsultan Pendidikan",
            organization = "Mitra Edukasi Brawijaya",
            vehicleUsed = "Toyota Avanza",
            tripRoute = "Stasiun Malang – Kampus & Kota Batu",
            quote =
                "Unit Avanza yang kami gunakan sangat terawat, wangi, dan nyaman untuk perjalanan kerja dua hari di Malang. Proses pemesanan langsung melalui WhatsApp jauh lebih praktis tanpa perlu membuat akun."
        ),
        TestimonialItem(
            id = "testi-4",
            name = "Nadia Kusuma",
            role = "Wisatawan & Fotografer",
            organization = "Jakarta",
            vehicleUsed = "Honda Brio",
            tripRoute = "City Tour Malang & Kuliner Batu",
            quote =
                "Untuk perjalanan berdua keliling kafe dan pusat kota Malang, Honda Brio sangat gesit dan mudah parkir. Kondisi mobil saat diantar ke hotel benar-benar rapi dan siap jalan."
        )
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            id = "faq-1",
            question = "Bagaimana cara mengetahui informasi harga rental mobil atau travel?",
            answer =
                "Silakan klik tombol Booking WhatsApp atau Hubungi Kami yang tersedia di aplikasi. Harga rental menyesuaikan tujuan perjalanan, durasi pemakaian, dan kebutuhan pelanggan sehingga admin kami akan memberikan penawaran terbaik yang paling sesuai dengan rencana Anda."
        ),
        FaqItem(
            id = "faq-2",
            question = "Apakah saya harus membuat akun atau login untuk memesan kendaraan?",
            answer =
                "Tidak perlu. Seluruh pemesanan dilakukan secara langsung tanpa login dan tanpa registrasi. Cukup isi formulir pemesanan singkat atau klik tombol WhatsApp pada kendaraan pilihan Anda untuk langsung terhubung dengan admin kami."
        ),
        FaqItem(
            id = "faq-3",
            question = "Apakah melayani antar jemput dari Bandara Juanda Surabaya atau Stasiun Malang?",
            answer =
                "Ya, kami melayani antar jemput dari dan ke Bandara Abdulrachman Saleh Malang, Bandara Internasional Juanda Surabaya, Stasiun Malang Kota Baru, serta hotel dan titik penjemputan pilihan Anda."
        ),
        FaqItem(
            id = "faq-4",
            question = "Apakah tersedia pilihan sewa lepas kunci di Malang?",
            answer =
                "Layanan lepas kunci tersedia untuk kategori unit tertentu (seperti Honda Brio dan Toyota Avanza) sesuai ketersediaan unit serta kelengkapan syarat verifikasi identitas. Untuk Toyota Hiace dan Isuzu Elf Long disewakan bersama pengemudi berpengalaman."
        ),
        FaqItem(
            id = "faq-5",
            question = "Kapan sebaiknya melakukan reservasi kendaraan?",
            answer =
                "Untuk perjalanan akhir pekan, musim liburan, atau pemesanan armada rombongan seperti Toyota Hiace dan Isuzu Elf Long, kami menyarankan melakukan konfirmasi minimal 3–7 hari sebelum tanggal keberangkatan agar unit pilihan Anda tersedia."
        )
    )

    val travelGallery: List<GalleryPhoto> = listOf(
        GalleryPhoto(
            id = "gal-1",
            imageRes = R.drawable.img_hero_rental_malang,
            alt = "Perjalanan travel Malang menuju Gunung Bromo saat matahari terbit",
            title = "Rute Wisata Bromo & Tengger",
            location = "Jawa Timur"
        ),
        GalleryPhoto(
            id = "gal-2",
            imageRes = R.drawable.img_fleet_toyota_hiace,
            alt = "Armada Toyota Hiace siap jemput tamu di hotel Malang",
            title = "Layanan Tamu VIP & Resort",
            location = "Malang & Batu"
        ),
        GalleryPhoto(
            id = "gal-3",
            imageRes = R.drawable.img_travel_cabin_interior,
            alt = "Interior kabin eksekutif bersih dan nyaman untuk perjalanan jarak jauh",
            title = "Kenyamanan Kabin Eksekutif",
            location = "Standar Kebersihan Armada"
        ),
        GalleryPhoto(
            id = "gal-4",
            imageRes = R.drawable.img_fleet_isuzu_elf_long,
            alt = "Isuzu Elf Long melayani perjalanan rombongan wisata pegunungan",
            title = "Perjalanan Rombongan Wisata",
            location = "Highland East Java"
        ),
        GalleryPhoto(
            id = "gal-5",
            imageRes = R.drawable.img_fleet_toyota_avanza,
            alt = "Toyota Avanza di kawasan wisata Kota Batu Malang",
            title = "Mobilitas Keluarga & Bisnis",
            location = "Kota Wisata Batu"
        ),
        GalleryPhoto(
            id = "gal-6",
            imageRes = R.drawable.img_fleet_honda_brio,
            alt = "Honda Brio RS di area hotel pusat kota Malang",
            title = "City Tour & Agenda Harian",
            location = "Pusat Kota Malang"
        )
    )
}
