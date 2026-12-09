
package com.example.ternakku.ui.screen.katalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormHewanDialog(
    hewan: Hewan? = null,
    onDismiss: () -> Unit,
    onSave: (HewanRequest) -> Unit
) {
    val pilihanJenis = listOf(
        "Sapi Limousin",
        "Sapi Simmental",
        "Sapi Brahman",
        "Sapi Brangus",
        "Sapi Charolais",
        "Sapi Kurban"
    )

    val pilihanStatus = listOf(
        "tersedia" to "Tersedia",
        "terjual" to "Terjual"
    )

    var nama by remember(hewan?.id) { mutableStateOf(hewan?.nama ?: "") }
    var jenis by remember(hewan?.id) { mutableStateOf(hewan?.jenis ?: "") }
    var tanggalLahir by remember(hewan?.id) { mutableStateOf(hewan?.tanggalLahir ?: "") }
    var harga by remember(hewan?.id) { mutableStateOf(hewan?.harga?.toString() ?: "") }
    var status by remember(hewan?.id) { mutableStateOf(hewan?.status ?: "tersedia") }

    var jenisExpanded by remember { mutableStateOf(false) }
    var statusExpanded by remember { mutableStateOf(false) }
    var tampilKalender by remember { mutableStateOf(false) }
    var pesanError by remember { mutableStateOf("") }

    val formatter = remember {
        SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
            isLenient = false
        }
    }

    val tanggalAwal = remember(hewan?.id) {
        try {
            if (tanggalLahir.isNotBlank()) formatter.parse(tanggalLahir)?.time else null
        } catch (e: Exception) {
            null
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = tanggalAwal
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (hewan == null) "Tambah Hewan 🐄" else "Edit Hewan 🐄")
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 430.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it; pesanError = "" },
                    label = { Text("Nama Hewan") },
                    placeholder = { Text("Contoh: Sapi Limousin 01") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = jenis,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Jenis Sapi") },
                        placeholder = { Text("Pilih jenis sapi") },
                        trailingIcon = {
                            TextButton(onClick = { jenisExpanded = !jenisExpanded }) {
                                Text("▼")
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    DropdownMenu(
                        expanded = jenisExpanded,
                        onDismissRequest = { jenisExpanded = false }
                    ) {
                        pilihanJenis.forEach { pilihan ->
                            DropdownMenuItem(
                                text = { Text(pilihan) },
                                onClick = {
                                    jenis = pilihan
                                    jenisExpanded = false
                                    pesanError = ""
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = tanggalLahir,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tanggal Lahir") },
                    placeholder = { Text("Pilih tanggal lahir") },
                    trailingIcon = {
                        TextButton(onClick = { tampilKalender = true }) {
                            Text("📅")
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = harga,
                    onValueChange = {
                        harga = it.filter { c -> c.isDigit() }
                        pesanError = ""
                    },
                    label = { Text("Harga (Rp)") },
                    placeholder = { Text("Contoh: 15000000") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = pilihanStatus.firstOrNull { it.first == status }?.second
                            ?: "Tersedia",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status Hewan") },
                        trailingIcon = {
                            TextButton(onClick = { statusExpanded = !statusExpanded }) {
                                Text("▼")
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    DropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = { statusExpanded = false }
                    ) {
                        pilihanStatus.forEach { pilihan ->
                            DropdownMenuItem(
                                text = { Text(pilihan.second) },
                                onClick = {
                                    status = pilihan.first
                                    statusExpanded = false
                                    pesanError = ""
                                }
                            )
                        }
                    }
                }

                if (pesanError.isNotEmpty()) {
                    Text(
                        pesanError,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val hargaAngka = harga.toLongOrNull()

                    if (
                        nama.isBlank() ||
                        jenis.isBlank() ||
                        tanggalLahir.isBlank() ||
                        hargaAngka == null ||
                        hargaAngka < 0 ||
                        status !in pilihanStatus.map { it.first }
                    ) {
                        pesanError = "Lengkapi semua data dengan benar."
                    } else {
                        onSave(
                            HewanRequest(
                                nama = nama.trim(),
                                jenis = jenis,
                                tanggalLahir = tanggalLahir,
                                harga = hargaAngka,
                                status = status
                            )
                        )
                    }
                }
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )

    if (tampilKalender) {
        DatePickerDialog(
            onDismissRequest = { tampilKalender = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            tanggalLahir = formatter.format(Date(it))
                            pesanError = ""
                        }
                        tampilKalender = false
                    }
                ) {
                    Text("Pilih")
                }
            },
            dismissButton = {
                TextButton(onClick = { tampilKalender = false }) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
        }
    }
}
