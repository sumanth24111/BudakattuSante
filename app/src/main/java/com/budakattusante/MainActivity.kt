package com.budakattusante

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.budakattusante.presentation.ui.BudakattuNavGraph
import com.budakattusante.presentation.ui.components.OfflineBanner
import com.budakattusante.presentation.ui.theme.BudakattuSanteTheme
import com.budakattusante.utils.NetworkMonitor
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import androidx.activity.viewModels

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var networkMonitor: NetworkMonitor
    private val authViewModel: com.budakattusante.presentation.ui.auth.AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BudakattuSanteTheme {
                val navController = rememberNavController()
                val isOnline by networkMonitor.isOnline.collectAsStateWithLifecycle(initialValue = true)


                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        OfflineBanner(isOffline = isOnline.not())
                        Box(modifier = Modifier.weight(1f)) {
                            BudakattuNavGraph(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
