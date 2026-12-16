package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.SiteConfig
import com.example.ui.components.BookingTextField
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.SurfaceBlue
import com.example.ui.theme.SurfaceWhite
import com.example.util.ContactFormInput
import com.example.util.WhatsAppHelper

@Composable
fun ContactScreen(
    onNavigateToAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var form by remember { mutableStateOf(ContactFormInput()) }
    var errors by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var submittedUrl by remember { mutableStateOf<String?>(null) }

    fun updateField(field: String, updater: (ContactFormInput) -> ContactFormInput) {
        form = updater(form)
        if (errors.containsKey(field)) {
            errors = errors - field
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceBlue)
            .testTag("contact_screen")
    ) {
        // Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyPrimary)
                    .padding(20.dp)
            ) {
                Text(
                    text = "Kontak & Lokasi Kantor",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAccent
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Hubungi Tim Reservasi ${SiteConfig.COMPANY_NAME}",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Konsultasikan jadwal penjemputan, pilihan armada, dan rute perjalanan Anda secara langsung melalui WhatsApp atau kunjungi kantor kami di Kota Malang.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate300
                )
            }
        }

        // Official Contact Information Card
        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Informasi Kontak Resmi",
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        ContactInfoRow(
                            icon = Icons.Filled.Phone,
                            label = "Nomor WhatsApp",
                            value = SiteConfig.WHATSAPP_DISPLAY,
                            onClick = {
                                WhatsAppHelper.openWhatsApp(
                                    context,
                                    WhatsAppHelper.generateVehicleInquiryMessage(
                                        vehicleName = "Informasi & Reservasi Kantor"
                                    )
                                )
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        ContactInfoRow(
                            icon = Icons.Filled.Email,
                            label = "Email",
                            value = SiteConfig.EMAIL,
                            onClick = { WhatsAppHelper.openEmail(context, SiteConfig.EMAIL) }
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        ContactInfoRow(
                            icon = Icons.Filled.LocationOn,
                            label = "Alamat Kantor",
                            value = SiteConfig.ADDRESS
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        ContactInfoRow(
                            icon = Icons.Filled.AccessTime,
                            label = "Jam Operasional",
                            value = SiteConfig.OPERATING_HOURS,
                            subValue = SiteConfig.OPERATING_HOURS_DETAIL
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                WhatsAppHelper.openWhatsApp(
                                    context,
                                    WhatsAppHelper.generateVehicleInquiryMessage(
                                        vehicleName = "Informasi & Reservasi Kantor"
                                    )
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("contact_direct_wa_button"),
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
                            Text("Chat Langsung via WhatsApp", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Pool Location & Maps Card
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Lokasi Pool & Kantor Malang",
                            style = MaterialTheme.typography.titleMedium,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = SiteConfig.ADDRESS,
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate600
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = {
                                WhatsAppHelper.openExternalUrl(context, SiteConfig.GOOGLE_MAPS_URL)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("contact_open_maps_button"),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Slate300)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.OpenInNew,
                                contentDescription = null,
                                tint = NavyPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Buka Lokasi di Google Maps", color = NavyPrimary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                // About Company Quick Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onNavigateToAbout)
                        .testTag("contact_about_link_card"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Business,
                                contentDescription = null,
                                tint = NavyPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Profil & Tentang Sahabat Holiday",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = NavyPrimary
                                )
                                Text(
                                    text = "Visi, misi, dan standar layanan kami",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Slate500
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Buka Tentang Kami",
                            tint = NavyPrimary
                        )
                    }
                }

                // Contact Form Card
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Hubungi Kami",
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Kirimkan pertanyaan mengenai ketersediaan armada, jadwal antar jemput, atau kebutuhan rombongan langsung ke WhatsApp admin kami.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate600
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        BookingTextField(
                            label = "Nama Lengkap *",
                            value = form.name,
                            placeholder = "Contoh: Hendra Wijaya",
                            error = errors["name"],
                            testTag = "contact_name_input",
                            onValueChange = { v -> updateField("name") { it.copy(name = v) } }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        BookingTextField(
                            label = "Nomor WhatsApp *",
                            value = form.whatsapp,
                            placeholder = "Contoh: 082343717712",
                            error = errors["whatsapp"],
                            keyboardType = KeyboardType.Phone,
                            testTag = "contact_whatsapp_input",
                            onValueChange = { v -> updateField("whatsapp") { it.copy(whatsapp = v) } }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        BookingTextField(
                            label = "Topik Keperluan *",
                            value = form.subject,
                            placeholder = "Contoh: Tanya Sewa Toyota Hiace Wisata Bromo",
                            error = errors["subject"],
                            testTag = "contact_subject_input",
                            onValueChange = { v -> updateField("subject") { it.copy(subject = v) } }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        BookingTextField(
                            label = "Pesan Anda *",
                            value = form.message,
                            placeholder = "Tuliskan tanggal rencana perjalanan, jumlah penumpang, dan rute tujuan...",
                            error = errors["message"],
                            singleLine = false,
                            minLines = 3,
                            testTag = "contact_message_input",
                            onValueChange = { v -> updateField("message") { it.copy(message = v) } }
                        )

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = SiteConfig.PRICE_NOTICE_TITLE,
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate500
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                val validationErrors = WhatsAppHelper.validateContactForm(form)
                                if (validationErrors.isNotEmpty()) {
                                    errors = validationErrors
                                    submittedUrl = null
                                } else {
                                    val msg = WhatsAppHelper.generateContactMessage(form)
                                    val url = WhatsAppHelper.buildWhatsAppUrl(msg)
                                    errors = emptyMap()
                                    submittedUrl = url
                                    WhatsAppHelper.openExternalUrl(context, url)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("contact_submit_button"),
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
                            Text("Kirim Pesan via WhatsApp", fontWeight = FontWeight.Bold)
                        }

                        if (submittedUrl != null) {
                            Spacer(modifier = Modifier.height(14.dp))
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
                                        text = "Pesan Siap Dikirim ke WhatsApp",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Emerald700
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { WhatsAppHelper.openExternalUrl(context, submittedUrl!!) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp),
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = GoldAccent,
                                        contentColor = NavyPrimary
                                    )
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Chat,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Buka WhatsApp Sekarang", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactInfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    subValue: String? = null,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .let { if (onClick != null) it.clickable(onClick = onClick) else it },
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = NavyPrimary,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(18.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Slate500
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (onClick != null) FontWeight.SemiBold else FontWeight.Normal,
                color = if (onClick != null) NavyPrimary else Slate700
            )
            if (!subValue.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subValue,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600
                )
            }
        }
    }
}
