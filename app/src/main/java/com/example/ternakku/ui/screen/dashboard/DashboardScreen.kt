
package com.example.ternakku.ui.screen.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.theme.*
import com.example.ternakku.viewmodel.HewanViewModel

@Composable
fun DashboardScreen(
    onOpenKatalog: () -> Unit = {},
    onLogout: () -> Unit = {},
    hewanViewModel: HewanViewModel = viewModel()
) {
    // Memuat data hewan dari backend
    LaunchedEffect(Unit) {
        hewanViewModel.loadHewan()
    }

    val daftarHewan = hewanViewModel.daftarHewan

    // Menghitung jumlah sapi
    val totalSapi = daftarHewan.size

    val totalTersedia = daftarHewan.count {
        it.status.equals("tersedia", ignoreCase = true)
    }

    val totalTerjual = daftarHewan.count {
        it.status.equals("terjual", ignoreCase = true) ||
                it.status.equals("sold", ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Halo, Selamat Datang! 👋",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen
                )

                Text(
                    text = "Kelola peternakanmu hari ini",
                    color = GrayText,
                    fontSize = 14.sp
                )
            }

            TextButton(onClick = onLogout) {
                Text(
                    text = "Keluar",
                    color = ForestGreen
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Kartu sambutan
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = LightSage
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Selamat datang di TernakKU 🐄",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Pantau dan kelola data hewan ternakmu dengan mudah.",
                    color = DarkText,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Ringkasan Peternakan",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Kartu Total Sapi
        DashboardCard(
            title = "Total Sapi 🐄",
            value = if (hewanViewModel.isLoading) {
                "..."
            } else {
                totalSapi.toString()
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Kartu Tersedia dan Terjual
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashboardCard(
                title = "Tersedia",
                value = if (hewanViewModel.isLoading) {
                    "..."
                } else {
                    totalTersedia.toString()
                },
                modifier = Modifier.weight(1f)
            )

            DashboardCard(
                title = "Terjual",
                value = if (hewanViewModel.isLoading) {
                    "..."
                } else {
                    totalTerjual.toString()
                },
                modifier = Modifier.weight(1f)
            )
        }

        // Pesan error jika data gagal dimuat
        hewanViewModel.errorMessage?.let { pesan ->
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = pesan,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )

            TextButton(
                onClick = {
                    hewanViewModel.loadHewan()
                }
            ) {
                Text("Muat Ulang Data")
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Menu Utama",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Menu katalog
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onOpenKatalog()
                },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = White
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🐄",
                    fontSize = 35.sp
                )

                Spacer(modifier = Modifier.width(15.dp))

                Column {
                    Text(
                        text = "Katalog Hewan",
                        fontWeight = FontWeight.Bold,
                        color = ForestGreen
                    )

                    Text(
                        text = "Lihat dan kelola data hewan",
                        fontSize = 12.sp,
                        color = GrayText
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Cream
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 13.sp,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = ForestGreen
            )
        }
    }
}
