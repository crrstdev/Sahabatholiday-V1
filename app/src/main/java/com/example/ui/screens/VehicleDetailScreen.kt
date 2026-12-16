package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.SiteConfig
import com.example.data.VehiclesRepository
import com.example.ui.components.BookingFormCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.SurfaceBlue
import com.example.ui.theme.SurfaceWhite
import com.example.util.WhatsAppHelper

@Composable
fun VehicleDetailScreen(
    slug: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val vehicle = remember(slug) {
        VehiclesRepository.getBySlug(slug) ?: VehiclesRepository.vehicles.first()
    }
    var activePhotoIndex by remember(slug) { mutableIntStateOf(0) }
    val activePhoto = vehicle.gallery.getOrElse(activePhotoIndex) { vehicle.gallery.first() }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .testTag("vehicle_detail_screen")
    ) {
        // Top Back Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceBlue)
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("vehicle_detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Kembali ke Daftar Armada",
                        tint = NavyPrimary
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Kembali ke Daftar Armada",
                        style = MaterialTheme.typography.titleSmall,
                        color = NavyPrimary
                    )
                    Text(
                        text = "Armada · ${vehicle.category} · ${vehicle.name}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500
                    )
                }
            }
        }

        // Photo Gallery
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                Image(
                    painter = painterResource(id = activePhoto.imageRes),
                    contentDescription = activePhoto.alt,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 10f)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, Slate200, RoundedCornerShape(14.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = activePhoto.caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    vehicle.gallery.forEachIndexed { idx, item ->
                        val isSelected = idx == activePhotoIndex
                        Image(
                            painter = painterResource(id = item.imageRes),
                            contentDescription = item.caption,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(4f / 3f)
                                .clip(RoundedCornerShape(10.dp))
                                .border(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = if (isSelected) GoldAccent else Slate200,
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .clickable { activePhotoIndex = idx }
                                .testTag("gallery_thumb_$idx")
                        )
                    }
                }
            }
        }

        // Specs, No-Price Box, and CTAs
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Text(
                    text = "${vehicle.category} · ${SiteConfig.CITY}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Slate500
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = vehicle.name,
                    style = MaterialTheme.typography.headlineLarge,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = vehicle.shortDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate600
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Slate200)
                Spacer(modifier = Modifier.height(14.dp))

                // 2x2 Key Specs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DetailSpecTile(
                        icon = Icons.Filled.Group,
                        label = "Kapasitas",
                        value = vehicle.capacity,
                        modifier = Modifier.weight(1f)
                    )
                    DetailSpecTile(
                        icon = Icons.Filled.Settings,
                        label = "Transmisi",
                        value = vehicle.transmission,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DetailSpecTile(
                        icon = Icons.Filled.LocalGasStation,
                        label = "Bahan Bakar",
                        value = vehicle.fuel,
                        modifier = Modifier.weight(1f)
                    )
                    DetailSpecTile(
                        icon = Icons.Filled.Luggage,
                        label = "Bagasi",
                        value = vehicle.luggage,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = Slate200)
                Spacer(modifier = Modifier.height(14.dp))

                // Strict No-Price Navy Box
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(NavyPrimary)
                        .padding(16.dp)
                ) {
                    Text(
                        text = SiteConfig.PRICE_NOTICE_TITLE,
                        style = MaterialTheme.typography.titleSmall,
                        color = GoldAccent
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = SiteConfig.PRICE_NOTICE_DESCRIPTION,
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate200
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            WhatsAppHelper.openWhatsApp(
                                context,
                                WhatsAppHelper.generateVehicleInquiryMessage(
                                    vehicleName = vehicle.name
                                )
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("detail_booking_whatsapp"),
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
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Booking WA", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = {
                            WhatsAppHelper.openWhatsApp(
                                context,
                                "Halo admin ${SiteConfig.COMPANY_NAME}, saya ingin bertanya lebih lanjut mengenai ketersediaan unit ${vehicle.name}. Terima kasih."
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("detail_contact_whatsapp"),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Slate300)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Phone,
                            contentDescription = null,
                            tint = NavyPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Hubungi Kami", color = NavyPrimary, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // Description & Ideal Routes
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column {
                    Text(
                        text = "Deskripsi Kendaraan",
                        style = MaterialTheme.typography.titleLarge,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = vehicle.fullDescription,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Slate600
                    )
                }

                Column {
                    Text(
                        text = "Rute Populer & Penggunaan Ideal",
                        style = MaterialTheme.typography.titleLarge,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    vehicle.idealRoutes.forEach { route ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Slate100)
                                .border(1.dp, Slate200, RoundedCornerShape(10.dp))
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = route,
                                style = MaterialTheme.typography.labelMedium,
                                color = NavyPrimary
                            )
                        }
                    }
                }

                // Facilities Card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceBlue)
                        .border(1.dp, Slate200, RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Fasilitas Kendaraan",
                        style = MaterialTheme.typography.titleMedium,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    vehicle.facilities.forEach { facility ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null,
                                tint = NavyPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = facility,
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate700
                            )
                        }
                    }
                }

                // Terms Card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceWhite)
                        .border(1.dp, Slate200, RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.VerifiedUser,
                            contentDescription = null,
                            tint = NavyPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Ketentuan Rental",
                            style = MaterialTheme.typography.titleMedium,
                            color = NavyPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    vehicle.terms.forEach { term ->
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 6.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(GoldAccent)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = term,
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate600
                            )
                        }
                    }
                }
            }
        }

        // Pre-selected Booking Form
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceBlue)
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                BookingFormCard(defaultVehicle = vehicle.name)
            }
        }
    }
}

@Composable
private fun DetailSpecTile(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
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
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = Slate500)
            Text(text = value, style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
        }
    }
}
