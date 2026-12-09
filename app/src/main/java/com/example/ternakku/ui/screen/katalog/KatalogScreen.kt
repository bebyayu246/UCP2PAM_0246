
package com.example.ternakku.ui.screen.katalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.viewmodel.HewanViewModel

private fun statusHewan(status: String): String {
    return if (
        status.equals("terjual", ignoreCase = true) ||
        status.equals("sold", ignoreCase = true) ||
        status.equals("tidak tersedia", ignoreCase = true)
    ) {
        "Terjual"
    } else {
        "Tersedia"
    }
}

@Composable
private fun StatusHewanBadge(status: String) {
    val tersedia = statusHewan(status) == "Tersedia"

    Surface(
        shape = RoundedCornerShape(50.dp),
        color = if (tersedia) Color(0xFFE2F0E7) else Color(0xFFFCE8E6)
    ) {
        Text(
            text = statusHewan(status),
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 5.dp
            ),
            color = if (tersedia) Color(0xFF286344) else Color(0xFFB3261E),
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun KatalogScreen(
    onBack: () -> Unit,
    hewanViewModel: HewanViewModel = viewModel()
) {
    var hewanDipilih by remember {
        mutableStateOf<Hewan?>(null)
    }

    var tampilForm by remember {
        mutableStateOf(false)
    }

    var tampilDetail by remember {
        mutableStateOf(false)
    }

    var tampilKonfirmasiHapus by remember {
        mutableStateOf(false)
    }

    var hewanDiedit by remember {
        mutableStateOf<Hewan?>(null)
    }

    LaunchedEffect(Unit) {
        hewanViewModel.loadHewan()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("‹ Kembali")
        }

        Text(
            text = "Katalog Hewan 🐄",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Kelola seluruh data hewan ternakmu",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                hewanDiedit = null
                tampilForm = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Tambah Hewan")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (hewanViewModel.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth()
            )
        }

        hewanViewModel.errorMessage?.let { pesan ->
            Text(
                text = pesan,
                color = MaterialTheme.colorScheme.error
            )

            TextButton(
                onClick = {
                    hewanViewModel.loadHewan()
                }
            ) {
                Text("Coba Lagi")
            }
        }

        if (
            !hewanViewModel.isLoading &&
            hewanViewModel.daftarHewan.isEmpty()
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(25.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🐄",
                        style = MaterialTheme.typography.displayMedium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Belum Ada Data Hewan",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text("Tambahkan hewan ternak pertamamu")
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = hewanViewModel.daftarHewan,
                key = { it.id }
            ) { hewan ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = hewan.nama,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text("Jenis: ${hewan.jenis}")
                        Text("Tanggal lahir: ${hewan.tanggalLahir}")
                        Text("Harga: Rp ${hewan.harga}")

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("Status:")
                            StatusHewanBadge(hewan.status)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    hewanDipilih = hewan
                                    tampilDetail = true
                                }
                            ) {
                                Text("Detail")
                            }

                            OutlinedButton(
                                onClick = {
                                    hewanDiedit = hewan
                                    tampilForm = true
                                }
                            ) {
                                Text("Edit")
                            }

                            OutlinedButton(
                                onClick = {
                                    hewanDipilih = hewan
                                    tampilKonfirmasiHapus = true
                                }
                            ) {
                                Text("Hapus")
                            }
                        }
                    }
                }
            }
        }
    }

    // Form tambah dan edit
    if (tampilForm) {
        FormHewanDialog(
            hewan = hewanDiedit,
            onDismiss = {
                tampilForm = false
                hewanDiedit = null
            },
            onSave = { data ->
                val dataEdit = hewanDiedit

                if (dataEdit == null) {
                    hewanViewModel.tambahHewan(data)
                } else {
                    hewanViewModel.updateHewan(
                        dataEdit.id,
                        data
                    )
                }

                tampilForm = false
                hewanDiedit = null
            }
        )
    }

    // Detail hewan
    if (tampilDetail && hewanDipilih != null) {
        val hewan = hewanDipilih!!

        AlertDialog(
            onDismissRequest = {
                tampilDetail = false
            },
            title = {
                Text("Detail Hewan 🐄")
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Nama: ${hewan.nama}")
                    Text("Jenis: ${hewan.jenis}")
                    Text("Tanggal lahir: ${hewan.tanggalLahir}")
                    Text("Harga: Rp ${hewan.harga}")

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Status:")
                        StatusHewanBadge(hewan.status)
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        tampilDetail = false
                    }
                ) {
                    Text("Tutup")
                }
            }
        )
    }

    // Konfirmasi hapus
    if (tampilKonfirmasiHapus && hewanDipilih != null) {
        AlertDialog(
            onDismissRequest = {
                tampilKonfirmasiHapus = false
            },
            title = {
                Text("Hapus Hewan?")
            },
            text = {
                Text(
                    "Apakah kamu yakin ingin menghapus data ${hewanDipilih!!.nama}?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        hewanViewModel.hapusHewan(hewanDipilih!!.id)
                        tampilKonfirmasiHapus = false
                        hewanDipilih = null
                    }
                ) {
                    Text("Ya, Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilKonfirmasiHapus = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}
