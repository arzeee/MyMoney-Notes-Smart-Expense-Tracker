package com.example.mymoneynotessmartexpensetracker.model

import java.util.UUID
import java.time.LocalDateTime // Ubah ini

enum class TransactionType {
    PEMASUKAN, PENGELUARAN
}

data class Transaction(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val dateTime: LocalDateTime = LocalDateTime.now() // Ubah nama dan tipe data
)