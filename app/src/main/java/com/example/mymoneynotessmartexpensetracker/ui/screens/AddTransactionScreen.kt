package com.example.mymoneynotessmartexpensetracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mymoneynotessmartexpensetracker.model.Transaction
import com.example.mymoneynotessmartexpensetracker.model.TransactionType
import com.example.mymoneynotessmartexpensetracker.viewmodel.MoneyViewModel
import java.time.LocalDateTime

@Composable
fun AddTransactionScreen(
    viewModel: MoneyViewModel,
    onNavigateBack: () -> Unit // Fungsi navigasi kembalinya kita panggil di tombol Batal
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(TransactionType.PENGELUARAN) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // --- HEADER BARU DENGAN TOMBOL BACK ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Kembali ke Beranda"
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text("Tambah Transaksi", style = MaterialTheme.typography.titleLarge)
        }

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Judul Transaksi") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Nominal (Rp)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Kategori (Cth: Makan, Gaji)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row {
            RadioButton(
                selected = type == TransactionType.PENGELUARAN,
                onClick = { type = TransactionType.PENGELUARAN }
            )
            Text("Pengeluaran", modifier = Modifier.padding(top = 12.dp, end = 16.dp))

            RadioButton(
                selected = type == TransactionType.PEMASUKAN,
                onClick = { type = TransactionType.PEMASUKAN }
            )
            Text("Pemasukan", modifier = Modifier.padding(top = 12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp) // Jarak antar tombol
        ) {
            // Tombol Batal
            OutlinedButton(
                onClick = onNavigateBack,
                modifier = Modifier.weight(1f) // weight(1f) membuat ukurannya seimbang (50:50)
            ) {
                Text("Batal")
            }

            // Tombol Simpan
            Button(
                onClick = {
                    val amountDouble = amount.toDoubleOrNull() ?: 0.0
                    if (title.isNotBlank() && amountDouble > 0) {
                        viewModel.addTransaction(
                            Transaction(
                                title = title,
                                amount = amountDouble,
                                type = type,
                                category = category,
                                dateTime = LocalDateTime.now()
                            )
                        )
                        onNavigateBack()
                    }
                },
                modifier = Modifier.weight(1f) // weight(1f) membuat ukurannya seimbang (50:50)
            ) {
                Text("Simpan")
            }
        }
    }
}