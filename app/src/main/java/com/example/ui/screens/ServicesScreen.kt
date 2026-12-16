package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.PersonPin
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ServicesRepository
import com.example.data.SiteConfig
import com.example.model.ServiceIconType
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.SurfaceBlue
import com.example.ui.theme.SurfaceWhite
import com.example.util.WhatsAppHelper

@Composable
fun ServicesScreen(
    highlightServiceId: String? = null,
    onNavigateToFleet: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()

    LaunchedEffect(highlightServiceId) {
        if (!highlightServiceId.isNullOrBlank()) {
            val idx = ServicesRepository.services.indexOfFirst { it.id == highlightServiceId }
            if (idx >= 0) {
                listState.animateScrollToItem(idx + 2)
            }
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .testTag("services_screen")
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
                    text = "Layanan Transportasi · ${SiteConfig.CITY}",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAccent
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Layanan Rental Mobil & Travel untuk Setiap Kebutuhan",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Mulai dari kebutuhan perjalanan harian, kontrak kendaraan perusahaan, antar jemput bandara, hingga paket perjalanan wisata rombongan di Malang Raya dan Jawa Timur.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate300
                )
            }
        }

        // Price Notice Banner
        item {
            Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceBlue)
                        .border(1.dp, Slate200, RoundedCornerShape(12.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        text = SiteConfig.PRICE_NOTICE_TITLE,
                        style = MaterialTheme.typography.titleSmall,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = SiteConfig.PRICE_NOTICE_DESCRIPTION,
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate600
                    )
                }
            }
        }

        // All 8 Services
        items(ServicesRepository.services, key = { it.id }) { service ->
            val isHighlighted = service.id == highlightServiceId
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp)
                    .testTag("service_card_${service.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                border = BorderStroke(
                    width = if (isHighlighted) 2.dp else 1.dp,
                    color = if (isHighlighted) GoldAccent else Slate200
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(NavyPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = serviceIcon(service.iconType),
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Text(
                            text = service.number,
                            style = MaterialTheme.typography.labelLarge,
                            color = Slate500
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = service.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = service.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate600
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = Slate200)
                    Spacer(modifier = Modifier.height(10.dp))

                    service.highlights.forEach { item ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null,
                                tint = NavyPrimary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = item,
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate700
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Rekomendasi unit: ${service.recommendedVehicles.joinToString(" · ")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate500
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = Slate200)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = SiteConfig.PRICE_NOTICE_TITLE,
                            style = MaterialTheme.typography.labelSmall,
                            color = NavyPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = {
                                WhatsAppHelper.openWhatsApp(
                                    context,
                                    WhatsAppHelper.generateServiceInquiryMessage(service.title)
                                )
                            },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("service_inquiry_btn_${service.id}"),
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
                            Text("Hubungi Kami", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Bottom CTA to Fleet
        item {
            Box(modifier = Modifier.padding(20.dp)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(NavyPrimary)
                        .padding(18.dp)
                ) {
                    Text(
                        text = "Ingin Melihat Spesifikasi Masing-Masing Armada?",
                        style = MaterialTheme.typography.titleLarge,
                        color = SurfaceWhite
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Bandingkan kapasitas Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate300
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = onNavigateToFleet,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceWhite,
                            contentColor = NavyPrimary
                        )
                    ) {
                        Text("Lihat Katalog Armada", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

private fun serviceIcon(type: ServiceIconType): ImageVector = when (type) {
    ServiceIconType.CLOCK -> Icons.Filled.AccessTime
    ServiceIconType.CALENDAR_DAYS -> Icons.Filled.CalendarMonth
    ServiceIconType.BUILDING -> Icons.Filled.Apartment
    ServiceIconType.USER_CHECK -> Icons.Filled.PersonPin
    ServiceIconType.KEY_ROUND -> Icons.Filled.Key
    ServiceIconType.PLANE -> Icons.Filled.Flight
    ServiceIconType.MOUNTAIN -> Icons.Filled.Landscape
    ServiceIconType.USERS -> Icons.Filled.Groups
}
