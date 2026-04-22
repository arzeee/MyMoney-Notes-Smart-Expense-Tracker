package com.example.mymoneynotessmartexpensetracker.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mymoneynotessmartexpensetracker.model.Transaction
import com.example.mymoneynotessmartexpensetracker.model.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MoneyViewModel : ViewModel() {
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    init {
        addTransaction(Transaction(title = "Beli Kopi", amount = 25000.0, type = TransactionType.PENGELUARAN, category = "Makanan & Minuman"))
        addTransaction(Transaction(title = "Honor Asdos", amount = 1200000.0, type = TransactionType.PEMASUKAN, category = "Gaji"))
    }

    fun addTransaction(transaction: Transaction) {
        _transactions.update { currentList ->
            listOf(transaction) + currentList
        }
    }

    fun getTotalBalance(): Double {
        return _transactions.value.sumOf {
            if (it.type == TransactionType.PEMASUKAN) it.amount else -it.amount
        }
    }
}