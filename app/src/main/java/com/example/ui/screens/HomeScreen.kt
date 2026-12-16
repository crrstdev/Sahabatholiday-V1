package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.PersonPin
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ServicesRepository
import com.example.data.SiteConfig
import com.example.data.TestimonialsRepository
import com.example.data.VehiclesRepository
import com.example.ui.components.BookingFormCard
import com.example.ui.components.FaqAccordionList
import com.example.ui.components.VehicleCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyDark
import com.example.ui.theme.NavyHover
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
fun HomeScreen(
    onNavigateToFleet: () -> Unit,
    onNavigateToVehicleDetail: (String) -> Unit,
    onNavigateToMap: () -> Unit,
    onNavigateToServices: (String?) -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToContact: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedExplorerSlug by remember { mutableStateOf(VehiclesRepository.vehicles.first().slug) }
    val activeVehicle = remember(selectedExplorerSlug) {
        VehiclesRepository.getBySlug(selectedExplorerSlug) ?: VehiclesRepository.vehicles.first()
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .testTag("home_screen_list")
    ) {
        // 1. Hero Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyDark)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_rental_malang),
                    contentDescription = "Armada rental mobil dan travel Malang melintasi jalur pegunungan Bromo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    NavyDark.copy(alpha = 0.88f),
                                    NavyPrimary.copy(alpha = 0.78f),
                                    NavyDark.copy(alpha = 0.88f)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(top = 28.dp, bottom = 58.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "${SiteConfig.COMPANY_NAME} · ${SiteConfig.CITY}",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldAccent
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = SiteConfig.TAGLINE,
                        style = MaterialTheme.typography.displaySmall,
                        color = SurfaceWhite
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "${SiteConfig.COMPANY_NAME} menghadirkan layanan rental mobil dan travel profesional di Malang Raya, Kota Wisata Batu, Gunung Bromo, hingga antar jemput Bandara Juanda. Tersedia Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long yang bersih serta siap jalan.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Slate200
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {
                                WhatsAppHelper.openWhatsApp(
                                    context,
                                    WhatsAppHelper.generateVehicleInquiryMessage(
                                        vehicleName = "Rental Mobil & Travel Malang"
                                    )
                                )
                            },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("hero_whatsapp_button"),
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
                                text = "Booking WhatsApp",
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedButton(
                            onClick = onNavigateToFleet,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("hero_fleet_button"),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, SurfaceWhite.copy(alpha = 0.5f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = SurfaceWhite.copy(alpha = 0.12f),
                                contentColor = SurfaceWhite
                            )
                        ) {
                            Text(text = "Lihat Armada", fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "${SiteConfig.PRICE_NOTICE_TITLE} · ${SiteConfig.PRICE_NOTICE_DESCRIPTION}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Slate300
                    )
                }

                // Organic curved wave transition to white
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                        .align(Alignment.BottomCenter)
                ) {
                    val w = size.width
                    val h = size.height
                    val path = Path().apply {
                        moveTo(0f, h * 0.44f)
                        cubicTo(
                            w * 0.22f, h * 1.05f,
                            w * 0.52f, h * 0.15f,
                            w, h * 0.62f
                        )
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    }
                    drawPath(path = path, color = SurfaceWhite)
                }
            }
        }

        // 2. Operational Info Strip
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                InfoStripItem(
                    icon = Icons.Filled.AccessTime,
                    iconBg = NavyPrimary.copy(alpha = 0.08f),
                    title = "Jam Operasional Layanan",
                    highlight = SiteConfig.OPERATING_HOURS,
                    detail = SiteConfig.OPERATING_HOURS_DETAIL
                )
                InfoStripItem(
                    icon = Icons.Filled.Phone,
                    iconBg = GoldAccent.copy(alpha = 0.22f),
                    title = "Informasi & Reservasi Cepat",
                    highlight = "WhatsApp: ${SiteConfig.WHATSAPP_DISPLAY}",
                    detail = "${SiteConfig.PRICE_NOTICE_TITLE} · ${SiteConfig.PRICE_NOTICE_DESCRIPTION}"
                )
                HorizontalDivider(color = Slate200)
            }
        }

        // 3. Interactive Route & Fleet Explorer
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Panduan Rute & Pemilihan Unit",
                    style = MaterialTheme.typography.labelMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Pilih Armada Sesuai Rute Perjalanan Anda",
                    style = MaterialTheme.typography.headlineMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Pilih kategori kendaraan di bawah untuk melihat kapasitas penumpang, rute populer di Malang & Jawa Timur, serta ketersediaan via WhatsApp.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600
                )
                Spacer(modifier = Modifier.height(14.dp))

                // 4 Vehicle Selector Tabs (2x2 grid on phones)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    VehiclesRepository.vehicles.chunked(2).forEach { rowVehicles ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowVehicles.forEach { vehicle ->
                                val isSelected = vehicle.slug == activeVehicle.slug
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) NavyPrimary else Slate100)
                                        .clickable { selectedExplorerSlug = vehicle.slug }
                                        .padding(horizontal = 12.dp, vertical = 10.dp)
                                        .testTag("explorer_tab_${vehicle.id}"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = vehicle.name,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) SurfaceWhite else Slate700,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Active Vehicle Summary Card
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceBlue),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = activeVehicle.mainImageRes),
                                contentDescription = activeVehicle.mainImageAlt,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(width = 112.dp, height = 84.dp)
                                    .clip(RoundedCornerShape(10.dp))
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${activeVehicle.category} · ${activeVehicle.capacity}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate500
                                )
                                Text(
                                    text = activeVehicle.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = NavyPrimary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = activeVehicle.shortDescription,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Slate600,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = Slate200)
                        Spacer(modifier = Modifier.height(10.dp))

                        activeVehicle.facilities.take(4).forEach { facility ->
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
                                    text = facility,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Slate700
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onNavigateToVehicleDetail(activeVehicle.slug) },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("explorer_detail_button"),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Slate300),
                                colors = ButtonDefaults.outlinedButtonColors(containerColor = SurfaceWhite)
                            ) {
                                Text("Detail", color = NavyPrimary, fontWeight = FontWeight.SemiBold)
                            }
                            Button(
                                onClick = {
                                    WhatsAppHelper.openWhatsApp(
                                        context,
                                        WhatsAppHelper.generateVehicleInquiryMessage(
                                            vehicleName = activeVehicle.name
                                        )
                                    )
                                },
                                modifier = Modifier
                                    .weight(1.4f)
                                    .heightIn(min = 48.dp)
                                    .testTag("explorer_booking_button"),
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
                                Text("Booking WhatsApp", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Route Highlights & CTA to Interactive Map
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceBlue),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Cakupan Wilayah & Rute",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NavyPrimary
                                )
                                Text(
                                    text = "Rute Populer · ${activeVehicle.name}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = NavyPrimary
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Group,
                                    contentDescription = null,
                                    tint = GoldAccent,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = activeVehicle.capacity,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NavyPrimary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(SurfaceWhite)
                                .border(1.dp, Slate200, RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.Top) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(NavyPrimary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Navigation,
                                        contentDescription = null,
                                        tint = GoldAccent,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "Titik Keberangkatan Fleksibel di Malang Raya",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = NavyPrimary
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = "Penjemputan langsung dari Bandara Abdulrachman Saleh, Bandara Juanda Surabaya, Stasiun Malang, hotel, maupun alamat rumah Anda.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Slate600
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        activeVehicle.idealRoutes.forEachIndexed { idx, route ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(SurfaceWhite)
                                    .border(1.dp, Slate200, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "0${idx + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NavyPrimary.copy(alpha = 0.65f)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = route,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NavyPrimary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = onNavigateToMap,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("home_open_tourism_map_button"),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NavyPrimary,
                                contentColor = SurfaceWhite
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Map,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Buka Peta Wisata Interaktif Malang Raya")
                        }
                    }
                }
            }
        }

        // 4. Fleet Showcase Band (Navy curved section)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyPrimary)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(28.dp)
                        .background(SurfaceWhite)
                ) {
                    val w = size.width
                    val h = size.height
                    val path = Path().apply {
                        moveTo(0f, h * 0.85f)
                        cubicTo(w * 0.25f, 0f, w * 0.75f, 0f, w, h * 0.85f)
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    }
                    drawPath(path = path, color = NavyPrimary)
                }

                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Armada Resmi & Terawat",
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldAccent
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Pilihan Kendaraan Unggulan Kami",
                                style = MaterialTheme.typography.headlineMedium,
                                color = SurfaceWhite
                            )
                        }
                        TextButton(
                            onClick = onNavigateToFleet,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text("Semua", color = GoldAccent, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Empat kategori armada andalan yang siap melayani kebutuhan perjalanan pribadi, keluarga, dinas perusahaan, hingga rombongan wisata.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Slate300
                    )
                }

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(VehiclesRepository.vehicles, key = { it.id }) { vehicle ->
                        VehicleCard(
                            vehicle = vehicle,
                            isDarkBand = true,
                            onOpenDetail = onNavigateToVehicleDetail,
                            modifier = Modifier.width(296.dp)
                        )
                    }
                }

                // Quick Services Strip
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
                    val quickItems = listOf(
                        Triple("Antar Jemput Bandara", "antar-jemput-bandara", Icons.Filled.Flight),
                        Triple("Wisata Bromo & Batu", "perjalanan-wisata", Icons.Filled.Landscape),
                        Triple("Rental Dengan Sopir", "dengan-sopir", Icons.Filled.PersonPin),
                        Triple("Sewa Rombongan", "sewa-rombongan", Icons.Filled.Groups)
                    )
                    quickItems.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowItems.forEach { (label, serviceId, icon) ->
                                Row(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(SurfaceWhite.copy(alpha = 0.08f))
                                        .clickable { onNavigateToServices(serviceId) }
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = GoldAccent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SurfaceWhite,
                                        maxLines = 2
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(NavyDark)
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "${SiteConfig.PRICE_NOTICE_TITLE}: ${SiteConfig.PRICE_NOTICE_DESCRIPTION}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate200,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // 5. Advantages & Services Summary
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "Mengapa Memilih Kami",
                    style = MaterialTheme.typography.labelMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Standar Pelayanan untuk Setiap Perjalanan Anda",
                    style = MaterialTheme.typography.headlineMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = Slate200)
                ServicesRepository.advantages.forEach { adv ->
                    Column(modifier = Modifier.padding(vertical = 12.dp)) {
                        Text(
                            text = "${adv.number}. ${adv.title}",
                            style = MaterialTheme.typography.titleMedium,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = adv.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate600
                        )
                    }
                    HorizontalDivider(color = Slate200)
                }

                Spacer(modifier = Modifier.height(22.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Cakupan Layanan",
                            style = MaterialTheme.typography.labelMedium,
                            color = NavyPrimary
                        )
                        Text(
                            text = "Layanan Rental & Travel",
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                    }
                    TextButton(
                        onClick = { onNavigateToServices(null) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text("Semua 8 Layanan", color = NavyPrimary, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                ServicesRepository.services.take(6).forEachIndexed { idx, service ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .clickable { onNavigateToServices(service.id) },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (idx == 0) SurfaceBlue else SurfaceWhite
                        ),
                        border = BorderStroke(1.dp, Slate200)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = service.number,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NavyPrimary.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = service.recommendedVehicles.take(2).joinToString(" · "),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Slate500
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = service.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = NavyPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = service.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate600
                            )
                        }
                    }
                }
            }
        }

        // 6. Booking Form Section
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceBlue)
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "Pemesanan Praktis",
                    style = MaterialTheme.typography.labelMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Pesan Armada Pilihan Anda Langsung via WhatsApp",
                    style = MaterialTheme.typography.headlineMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                listOf(
                    "Konfirmasi ketersediaan unit secara langsung",
                    "Pilihan durasi harian, mingguan, hingga bulanan",
                    SiteConfig.PRICE_NOTICE_TITLE
                ).forEach { point ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = NavyPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = point,
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate700
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                BookingFormCard()
            }
        }

        // 7. Galeri Perjalanan
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "Dokumentasi Armada & Rute",
                        style = MaterialTheme.typography.labelMedium,
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Galeri Perjalanan & Kondisi Armada",
                        style = MaterialTheme.typography.headlineMedium,
                        color = NavyPrimary
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(TestimonialsRepository.travelGallery, key = { it.id }) { photo ->
                        Card(
                            modifier = Modifier.width(240.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                            border = BorderStroke(1.dp, Slate200)
                        ) {
                            Column {
                                Image(
                                    painter = painterResource(id = photo.imageRes),
                                    contentDescription = photo.alt,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(4f / 3f)
                                )
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = photo.location,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Slate500
                                    )
                                    Text(
                                        text = photo.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = NavyPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 8. Testimonials (Dark Navy)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyPrimary)
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "Pengalaman Pelanggan",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAccent
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Dipercaya Pelanggan Keluarga, Wisatawan, dan Korporat",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.height(14.dp))

                TestimonialsRepository.testimonials.forEach { item ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(SurfaceWhite.copy(alpha = 0.07f))
                            .border(1.dp, SurfaceWhite.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "${item.vehicleUsed} · ${item.tripRoute}",
                            style = MaterialTheme.typography.labelSmall,
                            color = GoldAccent
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "“${item.quote}”",
                            style = MaterialTheme.typography.bodyMedium,
                            fontStyle = FontStyle.Italic,
                            color = Slate200
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = SurfaceWhite.copy(alpha = 0.12f))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.titleSmall,
                            color = SurfaceWhite
                        )
                        Text(
                            text = "${item.role} · ${item.organization}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Slate300
                        )
                    }
                }
            }
        }

        // 9. FAQ Accordion
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "Pertanyaan Umum",
                    style = MaterialTheme.typography.labelMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Informasi Penting Sebelum Memesan",
                    style = MaterialTheme.typography.headlineMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(12.dp))
                FaqAccordionList(items = TestimonialsRepository.faqs)
            }
        }

        // 10. Cakupan Wilayah Layanan
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceBlue)
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "Jangkauan Layanan Resmi · ${SiteConfig.COMPANY_NAME}",
                    style = MaterialTheme.typography.labelMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Cakupan Wilayah Layanan Malang Raya & Jawa Timur",
                    style = MaterialTheme.typography.headlineMedium,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(12.dp))

                ServicesRepository.coverageAreas.forEach { area ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        border = BorderStroke(1.dp, Slate200)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.LocationOn,
                                    contentDescription = null,
                                    tint = GoldAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = area.region,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = NavyPrimary
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = area.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate600
                            )
                        }
                    }
                }
            }
        }

        // 11. Final CTA & Quick Profile Links
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyDark)
                    .padding(horizontal = 20.dp, vertical = 26.dp)
            ) {
                Text(
                    text = "Siap Merencanakan Perjalanan Anda di Malang & Jawa Timur?",
                    style = MaterialTheme.typography.headlineSmall,
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${SiteConfig.PRICE_NOTICE_TITLE}. ${SiteConfig.PRICE_NOTICE_DESCRIPTION}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate300
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        WhatsAppHelper.openWhatsApp(
                            context,
                            WhatsAppHelper.generateVehicleInquiryMessage(
                                vehicleName = "Konsultasi Rental Mobil & Travel Malang"
                            )
                        )
                    },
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
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Booking via WhatsApp", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onNavigateToAbout,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, SurfaceWhite.copy(alpha = 0.35f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = SurfaceWhite)
                    ) {
                        Text("Tentang Kami")
                    }
                    OutlinedButton(
                        onClick = onNavigateToContact,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, SurfaceWhite.copy(alpha = 0.35f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = SurfaceWhite)
                    ) {
                        Text("Kontak & Pool")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "${SiteConfig.COMPANY_NAME} · ${SiteConfig.ADDRESS}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Slate300
                )
            }
        }
    }
}

@Composable
private fun InfoStripItem(
    icon: ImageVector,
    iconBg: Color,
    title: String,
    highlight: String,
    detail: String
) {
    Row(verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NavyPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall, color = NavyPrimary)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = highlight, style = MaterialTheme.typography.labelLarge, color = NavyPrimary)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = detail, style = MaterialTheme.typography.bodySmall, color = Slate600)
        }
    }
}
