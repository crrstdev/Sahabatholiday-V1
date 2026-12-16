package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.SiteConfig

data class BookingFormInput(
    val fullName: String = "",
    val whatsapp: String = "",
    val vehicle: String = "Toyota Hiace",
    val departureDate: String = "",
    val returnDate: String = "",
    val pickupLocation: String = "",
    val destination: String = "",
    val passengers: String = "",
    val notes: String = ""
)

data class ContactFormInput(
    val name: String = "",
    val whatsapp: String = "",
    val subject: String = "",
    val message: String = ""
)

object WhatsAppHelper {
    fun sanitizeWhatsAppNumber(rawNumber: String): String {
        val digits = rawNumber.filter { it.isDigit() }
        return if (digits.startsWith("0")) "62${digits.drop(1)}" else digits
    }

    fun isValidIndonesianPhone(rawPhone: String): Boolean {
        val digits = rawPhone.filter { it.isDigit() }
        return digits.length in 9..15
    }

    fun buildWhatsAppUrl(
        message: String,
        phoneNumber: String = SiteConfig.WHATSAPP_NUMBER
    ): String {
        val cleanNumber = sanitizeWhatsAppNumber(phoneNumber)
        return "https://wa.me/$cleanNumber?text=${Uri.encode(message)}"
    }

    fun generateVehicleInquiryMessage(
        vehicleName: String,
        fullName: String = "",
        departureDate: String = "",
        returnDate: String = "",
        pickupLocation: String = "",
        destination: String = "",
        passengers: String = "",
        notes: String = ""
    ): String {
        val lines = mutableListOf(
            "Halo, saya ingin menanyakan informasi rental kendaraan.",
            "Kendaraan: ${vehicleName.trim()}",
            "Nama: ${fullName.trim()}",
            "Tanggal penggunaan: ${departureDate.trim()}",
            "Tanggal pengembalian: ${returnDate.trim()}",
            "Lokasi penjemputan: ${pickupLocation.trim()}",
            "Tujuan perjalanan: ${destination.trim()}",
            "Jumlah penumpang: ${passengers.trim()}"
        )
        if (notes.trim().isNotEmpty()) {
            lines.add("Catatan tambahan: ${notes.trim()}")
        }
        lines.add("Mohon informasi ketersediaan kendaraan dan harga rental. Terima kasih.")
        return lines.joinToString("\n")
    }

    fun generateServiceInquiryMessage(serviceTitle: String): String =
        listOf(
            "Halo, saya ingin menanyakan informasi layanan rental mobil & travel.",
            "Layanan yang diminati: ${serviceTitle.trim()}",
            "Mohon informasi ketersediaan jadwal dan estimasi biaya sesuai kebutuhan perjalanan kami. Terima kasih."
        ).joinToString("\n")

    fun generateTourismTripMessage(
        vehicle: String,
        travelDate: String,
        passengers: String,
        pickupLocation: String,
        destinations: List<String>
    ): String {
        val destinationLines = if (destinations.isNotEmpty()) {
            destinations.mapIndexed { idx, name -> "${idx + 1}. $name" }.joinToString("\n")
        } else {
            "1. Konsultasi Rute Wisata Malang Raya"
        }

        return listOf(
            "Halo, saya ingin memesan kendaraan untuk wisata Malang Raya.",
            "",
            "Kendaraan: ${vehicle.trim()}",
            "Tanggal perjalanan: ${travelDate.trim()}",
            "Jumlah penumpang: ${passengers.trim()}",
            "Lokasi penjemputan: ${pickupLocation.trim()}",
            "",
            "Daftar destinasi:",
            "",
            destinationLines,
            "",
            "Mohon informasi ketersediaan kendaraan dan penawaran harga."
        ).joinToString("\n")
    }

    fun generateContactMessage(input: ContactFormInput): String =
        listOf(
            "Halo Admin ${SiteConfig.COMPANY_NAME}, saya ingin menghubungi melalui halaman Kontak.",
            "Nama: ${input.name.trim()}",
            "Nomor WhatsApp: ${input.whatsapp.trim()}",
            "Keperluan: ${input.subject.trim()}",
            "Pesan: ${input.message.trim()}"
        ).joinToString("\n")

    fun validateBookingForm(input: BookingFormInput): Map<String, String> {
        val errors = mutableMapOf<String, String>()
        if (input.fullName.trim().length < 2) {
            errors["fullName"] = "Mohon masukkan nama lengkap Anda (minimal 2 karakter)."
        }
        if (input.whatsapp.trim().isEmpty()) {
            errors["whatsapp"] = "Nomor WhatsApp wajib diisi."
        } else if (!isValidIndonesianPhone(input.whatsapp)) {
            errors["whatsapp"] = "Masukkan nomor WhatsApp yang valid (9–15 digit angka)."
        }
        if (input.vehicle.trim().isEmpty()) {
            errors["vehicle"] = "Pilih kendaraan yang ingin Anda gunakan."
        }
        if (input.departureDate.trim().isEmpty()) {
            errors["departureDate"] = "Tanggal keberangkatan wajib dipilih."
        }
        if (input.returnDate.trim().isEmpty()) {
            errors["returnDate"] = "Tanggal pengembalian wajib dipilih."
        } else if (input.departureDate.isNotEmpty() && input.returnDate < input.departureDate) {
            errors["returnDate"] = "Tanggal pengembalian tidak boleh sebelum tanggal keberangkatan."
        }
        if (input.pickupLocation.trim().isEmpty()) {
            errors["pickupLocation"] = "Lokasi penjemputan wajib diisi."
        }
        if (input.destination.trim().isEmpty()) {
            errors["destination"] = "Tujuan perjalanan wajib diisi."
        }
        val passengerCount = input.passengers.trim().toIntOrNull()
        if (passengerCount == null || passengerCount < 1 || passengerCount > 30) {
            errors["passengers"] = "Masukkan jumlah penumpang yang valid (1–30 orang)."
        }
        return errors
    }

    fun validateContactForm(input: ContactFormInput): Map<String, String> {
        val errors = mutableMapOf<String, String>()
        if (input.name.trim().length < 2) {
            errors["name"] = "Nama wajib diisi (minimal 2 karakter)."
        }
        if (input.whatsapp.trim().isEmpty()) {
            errors["whatsapp"] = "Nomor WhatsApp wajib diisi."
        } else if (!isValidIndonesianPhone(input.whatsapp)) {
            errors["whatsapp"] = "Masukkan nomor WhatsApp yang valid (9–15 digit angka)."
        }
        if (input.subject.trim().isEmpty()) {
            errors["subject"] = "Topik pertanyaan wajib diisi."
        }
        if (input.message.trim().length < 8) {
            errors["message"] = "Mohon tuliskan detail pesan Anda (minimal 8 karakter)."
        }
        return errors
    }

    fun openExternalUrl(context: Context, url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(
                context,
                "Tidak dapat membuka tautan eksternal pada perangkat ini.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun openWhatsApp(context: Context, message: String) {
        openExternalUrl(context, buildWhatsAppUrl(message))
    }

    fun openEmail(context: Context, email: String) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "Aplikasi email tidak tersedia.", Toast.LENGTH_SHORT).show()
        }
    }
}
