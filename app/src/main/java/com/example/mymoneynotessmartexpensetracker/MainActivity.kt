package com.example.mymoneynotessmartexpensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mymoneynotessmartexpensetracker.ui.screens.AddTransactionScreen
import com.example.mymoneynotessmartexpensetracker.ui.screens.HomeScreen
import com.example.mymoneynotessmartexpensetracker.ui.theme.MyMoneyNotesSmartExpenseTrackerTheme
import com.example.mymoneynotessmartexpensetracker.viewmodel.MoneyViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MoneyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyMoneyNotesSmartExpenseTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Membuat pengontrol navigasi
                    val navController = rememberNavController()

                    // Menyiapkan rute layar
                    NavHost(navController = navController, startDestination = "home") {
                        // Rute untuk HomeScreen
                        composable("home") {
                            HomeScreen(
                                viewModel = viewModel,
                                onNavigateToAdd = {
                                    navController.navigate("add_transaction") // Pindah ke halaman tambah
                                }
                            )
                        }

                        // Rute untuk AddTransactionScreen
                        composable("add_transaction") {
                            AddTransactionScreen(
                                viewModel = viewModel,
                                onNavigateBack = {
                                    navController.popBackStack() // Kembali ke halaman sebelumnya
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}