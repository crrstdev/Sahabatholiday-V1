package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.SiteConfig
import com.example.data.VehiclesRepository
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.RedError
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.ui.theme.SurfaceWhite
import com.example.util.BookingFormInput
import com.example.util.WhatsAppHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingFormCard(
    defaultVehicle: String = "Toyota Hiace",
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var form by remember(defaultVehicle) {
        mutableStateOf(BookingFormInput(vehicle = defaultVehicle))
    }
    var errors by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var submittedMessage by remember { mutableStateOf<String?>(null) }
    var submittedUrl by remember { mutableStateOf<String?>(null) }

    var vehicleMenuExpanded by remember { mutableStateOf(false) }
    var showDepartureDatePicker by remember { mutableStateOf(false) }
    var showReturnDatePicker by remember { mutableStateOf(false) }

    fun updateField(field: String, updater: (BookingFormInput) -> BookingFormInput) {
        form = updater(form)
        if (errors.containsKey(field)) {
            errors = errors - field
        }
    }

    if (showDepartureDatePicker) {
        val pickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDepartureDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let { millis ->
                            updateField("departureDate") {
                                it.copy(departureDate = formatUtcMillisToIsoDate(millis))
                            }
                        }
                        showDepartureDatePicker = false
                    }
                ) { Text("Pilih") }
            },
            dismissButton = {
                TextButton(onClick = { showDepartureDatePicker = false }) { Text("Batal") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    if (showReturnDatePicker) {
        val pickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showReturnDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let { millis ->
                            updateField("returnDate") {
                                it.copy(returnDate = formatUtcMillisToIsoDate(millis))
                            }
                        }
                        showReturnDatePicker = false
                    }
                ) { Text("Pilih") }
            },
            dismissButton = {
                TextButton(onClick = { showReturnDatePicker = false }) { Text("Batal") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, Slate200)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Reservasi Tanpa Login",
                style = MaterialTheme.typography.labelMedium,
                color = NavyPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Formulir Permintaan Booking WhatsApp",
                style = MaterialTheme.typography.headlineSmall,
                color = NavyPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Lengkapi rencana perjalanan Anda di bawah ini. Pesan booking otomatis akan dibuat dan diarahkan langsung ke WhatsApp admin kami.",
                style = MaterialTheme.typography.bodySmall,
                color = Slate600
            )

            Spacer(modifier = Modifier.height(16.dp))

            BookingTextField(
                label = "Nama Lengkap *",
                value = form.fullName,
                placeholder = "Contoh: Budi Santoso",
                error = errors["fullName"],
                testTag = "booking_fullname_input",
                onValueChange = { v -> updateField("fullName") { it.copy(fullName = v) } }
            )

            Spacer(modifier = Modifier.height(12.dp))

            BookingTextField(
                label = "Nomor WhatsApp *",
                value = form.whatsapp,
                placeholder = "Contoh: 082343717712",
                error = errors["whatsapp"],
                keyboardType = KeyboardType.Phone,
                testTag = "booking_whatsapp_input",
                onValueChange = { v -> updateField("whatsapp") { it.copy(whatsapp = v) } }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Vehicle dropdown
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Pilihan Kendaraan *",
                    style = MaterialTheme.typography.labelMedium,
                    color = Slate700
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Slate300, RoundedCornerShape(10.dp))
                            .clickable { vehicleMenuExpanded = true }
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                            .testTag("booking_vehicle_selector"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        val selectedVehicle = VehiclesRepository.vehicles.find { it.name == form.vehicle }
                        Text(
                            text = if (selectedVehicle != null) {
                                "${selectedVehicle.name} (${selectedVehicle.capacity})"
                            } else form.vehicle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Slate900
                        )
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Pilih kendaraan",
                            tint = Slate600
                        )
                    }
                    DropdownMenu(
                        expanded = vehicleMenuExpanded,
                        onDismissRequest = { vehicleMenuExpanded = false }
                    ) {
                        VehiclesRepository.vehicles.forEach { v ->
                            DropdownMenuItem(
                                text = { Text("${v.name} (${v.capacity})") },
                                onClick = {
                                    updateField("vehicle") { it.copy(vehicle = v.name) }
                                    vehicleMenuExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            BookingTextField(
                label = "Jumlah Penumpang *",
                value = form.passengers,
                placeholder = "Contoh: 10",
                error = errors["passengers"],
                keyboardType = KeyboardType.Number,
                testTag = "booking_passengers_input",
                onValueChange = { v -> updateField("passengers") { it.copy(passengers = v) } }
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DateSelectField(
                    label = "Tgl Berangkat *",
                    value = form.departureDate,
                    placeholder = "YYYY-MM-DD",
                    error = errors["departureDate"],
                    modifier = Modifier.weight(1f),
                    testTag = "booking_departure_date",
                    onClick = { showDepartureDatePicker = true }
                )
                DateSelectField(
                    label = "Tgl Kembali *",
                    value = form.returnDate,
                    placeholder = "YYYY-MM-DD",
                    error = errors["returnDate"],
                    modifier = Modifier.weight(1f),
                    testTag = "booking_return_date",
                    onClick = { showReturnDatePicker = true }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            BookingTextField(
                label = "Lokasi Penjemputan *",
                value = form.pickupLocation,
                placeholder = "Stasiun Malang / Hotel / Bandara Juanda",
                error = errors["pickupLocation"],
                testTag = "booking_pickup_input",
                onValueChange = { v -> updateField("pickupLocation") { it.copy(pickupLocation = v) } }
            )

            Spacer(modifier = Modifier.height(12.dp))

            BookingTextField(
                label = "Tujuan Perjalanan *",
                value = form.destination,
                placeholder = "Contoh: Gunung Bromo & Kota Wisata Batu",
                error = errors["destination"],
                testTag = "booking_destination_input",
                onValueChange = { v -> updateField("destination") { it.copy(destination = v) } }
            )

            Spacer(modifier = Modifier.height(12.dp))

            BookingTextField(
                label = "Catatan Tambahan (Opsional)",
                value = form.notes,
                placeholder = "Jam penjemputan, baby seat, atau itinerary singkat",
                singleLine = false,
                minLines = 2,
                testTag = "booking_notes_input",
                onValueChange = { v -> updateField("notes") { it.copy(notes = v) } }
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "${SiteConfig.PRICE_NOTICE_TITLE} · ${SiteConfig.PRICE_NOTICE_DESCRIPTION}",
                style = MaterialTheme.typography.bodySmall,
                color = Slate500
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = {
                    val validationErrors = WhatsAppHelper.validateBookingForm(form)
                    if (validationErrors.isNotEmpty()) {
                        errors = validationErrors
                        submittedMessage = null
                        submittedUrl = null
                    } else {
                        val msg = WhatsAppHelper.generateVehicleInquiryMessage(
                            vehicleName = form.vehicle,
                            fullName = form.fullName,
                            departureDate = form.departureDate,
                            returnDate = form.returnDate,
                            pickupLocation = form.pickupLocation,
                            destination = form.destination,
                            passengers = form.passengers,
                            notes = form.notes
                        )
                        val url = WhatsAppHelper.buildWhatsAppUrl(msg)
                        errors = emptyMap()
                        submittedMessage = msg
                        submittedUrl = url
                        WhatsAppHelper.openExternalUrl(context, url)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("booking_submit_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NavyPrimary,
                    contentColor = SurfaceWhite
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Chat,
                    contentDescription = null,
                    tint = GoldAccent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Kirim Permintaan Booking",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            if (submittedMessage != null && submittedUrl != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Emerald50)
                        .border(1.dp, Emerald200, RoundedCornerShape(12.dp))
                        .padding(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = Emerald700,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Pesan Booking WhatsApp Siap Dikirim",
                            style = MaterialTheme.typography.titleSmall,
                            color = Emerald700
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Jika WhatsApp belum terbuka otomatis, klik tombol di bawah untuk mengirim pesan langsung ke admin kami (${SiteConfig.WHATSAPP_DISPLAY}).",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate700
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(SurfaceWhite)
                            .border(1.dp, Emerald200, RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = submittedMessage.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate900
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { WhatsAppHelper.openExternalUrl(context, submittedUrl!!) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("booking_continue_whatsapp_button"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldAccent,
                            contentColor = NavyPrimary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Chat,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Lanjutkan ke WhatsApp Admin",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BookingTextField(
    label: String,
    value: String,
    placeholder: String,
    error: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    testTag: String,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Slate700
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate500
                )
            },
            isError = error != null,
            singleLine = singleLine,
            minLines = minLines,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NavyPrimary,
                unfocusedBorderColor = Slate300,
                errorBorderColor = RedError,
                focusedTextColor = Slate900,
                unfocusedTextColor = Slate900
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
        )
        if (error != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.ErrorOutline,
                    contentDescription = null,
                    tint = RedError,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = error,
                    style = MaterialTheme.typography.bodySmall,
                    color = RedError
                )
            }
        }
    }
}

@Composable
fun DateSelectField(
    label: String,
    value: String,
    placeholder: String,
    error: String? = null,
    modifier: Modifier = Modifier,
    testTag: String,
    onClick: () -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Slate700
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .clip(RoundedCornerShape(10.dp))
                .border(
                    width = 1.dp,
                    color = if (error != null) RedError else Slate300,
                    shape = RoundedCornerShape(10.dp)
                )
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp, vertical = 12.dp)
                .testTag(testTag),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = value.ifBlank { placeholder },
                style = MaterialTheme.typography.bodyMedium,
                color = if (value.isBlank()) Slate500 else Slate900
            )
            Icon(
                imageVector = Icons.Filled.CalendarMonth,
                contentDescription = "Pilih tanggal",
                tint = NavyPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
        if (error != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = error,
                style = MaterialTheme.typography.bodySmall,
                color = RedError
            )
        }
    }
}

fun formatUtcMillisToIsoDate(millis: Long): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return formatter.format(Date(millis))
}
