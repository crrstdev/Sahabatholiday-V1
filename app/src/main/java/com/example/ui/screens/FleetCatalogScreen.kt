package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import com.example.data.SiteConfig
import com.example.data.VehiclesRepository
import com.example.model.VehicleCategoryId
import com.example.ui.components.VehicleCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate700
import com.example.ui.theme.SurfaceWhite
import com.example.util.WhatsAppHelper

@Composable
fun FleetCatalogScreen(
    onOpenVehicleDetail: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedCategory by remember { mutableStateOf(VehicleCategoryId.ALL) }

    val filteredVehicles = remember(selectedCategory) {
        if (selectedCategory == VehicleCategoryId.ALL) {
            VehiclesRepository.vehicles
        } else {
            VehiclesRepository.vehicles.filter { it.categoryId == selectedCategory }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .testTag("fleet_catalog_screen")
    ) {
        // Navy Page Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyPrimary)
                    .padding(20.dp)
            ) {
                Text(
                    text = "Katalog Armada · ${SiteConfig.CITY}",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAccent
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Pilihan Armada Rental Mobil & Travel Malang",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Pilih unit sesuai jumlah penumpang dan rencana rute Anda—mulai dari city car Honda Brio, MPV keluarga Toyota Avanza, minibus eksekutif Toyota Hiace, hingga microbus rombongan Isuzu Elf Long.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate300
                )

                Spacer(modifier = Modifier.height(16.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceWhite.copy(alpha = 0.07f))
                        .border(1.dp, SurfaceWhite.copy(alpha = 0.16f), RoundedCornerShape(12.dp))
                        .padding(14.dp)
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
                        color = Slate300
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            WhatsAppHelper.openWhatsApp(
                                context,
                                WhatsAppHelper.generateVehicleInquiryMessage(
                                    vehicleName = "Konsultasi Pilihan Armada"
                                )
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("fleet_header_consult_button"),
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
                        Text("Tanya Ketersediaan & Harga", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Filter Chips + Count
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(VehiclesRepository.categories, key = { it.id }) { category ->
                        val isActive = selectedCategory == category
                        Box(
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isActive) NavyPrimary else Slate100)
                                .clickable { selectedCategory = category }
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                                .testTag("fleet_filter_${category.id}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isActive) SurfaceWhite else Slate700
                            )
                        }
                    }
                }

                Text(
                    text = "Menampilkan ${filteredVehicles.size} unit armada tersedia",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate500,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(color = Slate200)
            }
        }

        // Vehicle Cards
        items(filteredVehicles, key = { it.id }) { vehicle ->
            Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                VehicleCard(
                    vehicle = vehicle,
                    isDarkBand = false,
                    onOpenDetail = onOpenVehicleDetail
                )
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
