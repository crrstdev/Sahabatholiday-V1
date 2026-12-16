package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ServicesRepository
import com.example.data.SiteConfig
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.SurfaceBlue
import com.example.ui.theme.SurfaceWhite
import com.example.util.WhatsAppHelper

@Composable
fun AboutScreen(
    onBack: () -> Unit,
    onNavigateToFleet: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .testTag("about_screen")
    ) {
        // Back row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceBlue)
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("about_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Kembali",
                        tint = NavyPrimary
                    )
                }
                Text(
                    text = "Tentang Perusahaan",
                    style = MaterialTheme.typography.titleSmall,
                    color = NavyPrimary
                )
            }
        }

        // Navy Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyPrimary)
                    .padding(20.dp)
            ) {
                Text(
                    text = "Tentang Perusahaan",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAccent
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Mitra Perjalanan Resmi & Terpercaya di Malang Raya",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${SiteConfig.COMPANY_NAME} hadir melayani kebutuhan transportasi darat bagi wisatawan, keluarga, instansi pemerintah, maupun korporat di Kota Malang, Kota Batu, dan seluruh Jawa Timur.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate300
                )
            }
        }

        // Profile & Cabin Image
        item {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Profil Perusahaan",
                    style = MaterialTheme.typography.headlineSmall,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Berbasis di kawasan Soekarno-Hatta Kota Malang, ${SiteConfig.COMPANY_NAME} fokus menyediakan layanan sewa kendaraan yang aman, bersih, dan tepat waktu. Kami mengelola armada terpadu mulai dari Honda Brio untuk mobilitas perkotaan, Toyota Avanza untuk keluarga, hingga Toyota Hiace dan Isuzu Elf Long untuk perjalanan rombongan wisata maupun acara dinas.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate600
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Seluruh proses konsultasi jadwal, penyesuaian rute, hingga konfirmasi armada kami rancang agar mudah diakses langsung melalui WhatsApp tanpa sistem registrasi yang menyulitkan pelanggan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Slate600
                )
                Spacer(modifier = Modifier.height(16.dp))
                Image(
                    painter = painterResource(id = R.drawable.img_travel_cabin_interior),
                    contentDescription = "Interior kabin bersih dan nyaman armada Sahabat Holiday Malang Raya",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 10f)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, Slate200, RoundedCornerShape(14.dp))
                )
            }
        }

        // Visi & Misi
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceBlue),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(NavyPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Explore,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Visi Kami",
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Menjadi penyedia layanan rental mobil dan travel pilihan utama di Malang dan Jawa Timur yang dikenal akan standar keselamatan armada, ketepatan jadwal, dan keramahan pelayanan.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Slate600
                        )
                    }
                }

                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceBlue),
                    border = BorderStroke(1.dp, Slate200)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(NavyPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Misi Kami",
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "1. Menjaga kondisi teknis dan kebersihan interior setiap unit secara berkala.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate600
                            )
                            Text(
                                text = "2. Menghadirkan pengemudi yang sopan, berpengalaman, dan menguasai rute wisata.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate600
                            )
                            Text(
                                text = "3. Memberikan kemudahan komunikasi dan pemesanan langsung via WhatsApp.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Slate600
                            )
                        }
                    }
                }
            }
        }

        // Komitmen Pelayanan & Advantages
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                HorizontalDivider(color = Slate200)
                Spacer(modifier = Modifier.height(18.dp))

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(GoldAccent.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Handshake,
                        contentDescription = null,
                        tint = NavyPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Komitmen Pelayanan Kami",
                    style = MaterialTheme.typography.headlineSmall,
                    color = NavyPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Kami memahami bahwa ketenangan selama perjalanan dimulai dari kendaraan yang andal dan koordinasi yang jujur sejak awal. Setiap penawaran disesuaikan secara terbuka berdasarkan tujuan perjalanan, durasi pemakaian, dan kebutuhan pelanggan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Slate600
                )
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
                                    vehicleName = "Informasi Perusahaan & Kerja Sama"
                                )
                            )
                        },
                        modifier = Modifier
                            .weight(1.3f)
                            .heightIn(min = 48.dp)
                            .testTag("about_whatsapp_button"),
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
                        Text("Hubungi Tim Kami", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = onNavigateToFleet,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Slate300)
                    ) {
                        Text("Lihat Armada", color = NavyPrimary, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                ServicesRepository.advantages.forEach { adv ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        border = BorderStroke(1.dp, Slate200)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = adv.number,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Slate500
                                )
                                Icon(
                                    imageVector = Icons.Filled.VerifiedUser,
                                    contentDescription = null,
                                    tint = NavyPrimary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = adv.title,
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
                    }
                }
            }
        }
    }
}
