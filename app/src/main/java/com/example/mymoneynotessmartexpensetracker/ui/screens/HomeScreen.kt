package com.example.mymoneynotessmartexpensetracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mymoneynotessmartexpensetracker.model.Transaction
import com.example.mymoneynotessmartexpensetracker.model.TransactionType
import com.example.mymoneynotessmartexpensetracker.viewmodel.MoneyViewModel
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import java.text.NumberFormat
import java.util.Locale
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape

fun formatRupiah(number: Double): String {
    val localeID = Locale("id", "ID")
    val formatter = NumberFormat.getNumberInstance(localeID)
    return "Rp ${formatter.format(number)}"
}

fun formatDateTime(dateTime: java.time.LocalDateTime): String {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")
    return dateTime.format(formatter)
}

@Composable
fun ExpensePieChart(transactions: List<Transaction>) {
    val totalIncome = transactions.filter { it.type == TransactionType.PEMASUKAN }.sumOf { it.amount }
    val totalExpense = transactions.filter { it.type == TransactionType.PENGELUARAN }.sumOf { it.amount }
    val total = totalIncome + totalExpense

    val incomeRatio = if (total == 0.0) 0.5f else (totalIncome / total).toFloat()
    val expenseRatio = if (total == 0.0) 0.5f else (totalExpense / total).toFloat()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Canvas untuk Lingkaran Penuh (Pie Chart)
            Canvas(modifier = Modifier.size(100.dp)) {
                // Bagian Pemasukan (Hijau)
                drawArc(
                    color = Color(0xFF4CAF50),
                    startAngle = -90f,
                    sweepAngle = incomeRatio * 360f,
                    useCenter = true // Mengisi sampai ke pusat lingkaran
                )
                // Bagian Pengeluaran (Merah)
                drawArc(
                    color = Color(0xFFE53935),
                    startAngle = -90f + (incomeRatio * 360f),
                    sweepAngle = expenseRatio * 360f,
                    useCenter = true // Mengisi sampai ke pusat lingkaran
                )
            }

            Spacer(modifier = Modifier.width(24.dp))

            Column {
                Text(text = "Ringkasan", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(12.dp).padding(end = 4.dp)) {
                        Canvas(modifier = Modifier.fillMaxSize()) { drawCircle(Color(0xFF4CAF50)) }
                    }
                    Text(text = "Masuk: ${formatRupiah(totalIncome)}", fontSize = 12.sp, color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(12.dp).padding(end = 4.dp)) {
                        Canvas(modifier = Modifier.fillMaxSize()) { drawCircle(Color(0xFFE53935)) }
                    }
                    Text(text = "Keluar: ${formatRupiah(totalExpense)}", fontSize = 12.sp, color = Color(0xFFE53935), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    viewModel: MoneyViewModel,
    onNavigateToAdd: () -> Unit // Parameter baru untuk navigasi
) {
    val transactions by viewModel.transactions.collectAsState()
    val totalBalance = viewModel.getTotalBalance()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToAdd) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Tambah Transaksi")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Menghindari tumpang tindih dengan FAB
                .padding(16.dp)
        ) {
            Text(text = "Total Saldo", fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground)
            Text(
                text = formatRupiah(totalBalance),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            ExpensePieChart(transactions = transactions)
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Riwayat Transaksi", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(transactions) { transaction ->
                    TransactionItem(transaction = transaction)
                }
            }
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Kolom Kiri: Judul dan Kategori
            Column {
                Text(
                    text = transaction.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${transaction.category} • ${formatDateTime(transaction.dateTime)}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Kolom Kanan: Nominal (Warna Dinamis)
            val isIncome = transaction.type == TransactionType.PEMASUKAN
            // Hijau untuk Pemasukan, Merah untuk Pengeluaran
            val amountColor = if (isIncome) Color(0xFF4CAF50) else Color(0xFFE53935)
            val sign = if (isIncome) "+" else "-"

            Surface(
                shape = RoundedCornerShape(8.dp), // Ujung melengkung
                border = BorderStroke(1.dp, amountColor),
                color = amountColor.copy(alpha = 0.1f)
            ) {
                Text(
                    text = "$sign ${formatRupiah(transaction.amount)}",
                    fontWeight = FontWeight.Bold,
                    color = amountColor,
                    fontSize = 14.sp, // Disesuaikan agar pas di dalam bingkai
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp) // Jarak teks ke garis outline
                )
            }
        }
    }
}