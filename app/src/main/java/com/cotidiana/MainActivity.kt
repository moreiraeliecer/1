package com.cotidiana

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cotidiana.ui.components.BottomNavBar
import com.cotidiana.ui.navigation.Pantalla
import com.cotidiana.ui.screens.ChecklistScreen
import com.cotidiana.ui.screens.ExpensesScreen
import com.cotidiana.ui.screens.HomeScreen
import com.cotidiana.ui.screens.MoreScreen
import com.cotidiana.ui.screens.NotesScreen
import com.cotidiana.ui.theme.CotidianaTheme
import com.cotidiana.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: AppViewModel by viewModels()

    private val solicitarPermisoNotificaciones = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* resultado no bloqueante */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                solicitarPermisoNotificaciones.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        setContent {
            CotidianaTheme {
                CotidianaApp(viewModel)
            }
        }
    }
}

@Composable
fun CotidianaApp(viewModel: AppViewModel) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Pantalla.Inicio.ruta,
            modifier = Modifier.padding(padding)
        ) {
            composable(Pantalla.Inicio.ruta) { HomeScreen(viewModel) }
            composable(Pantalla.Checklist.ruta) { ChecklistScreen(viewModel) }
            composable(Pantalla.Notas.ruta) { NotesScreen(viewModel) }
            composable(Pantalla.Gastos.ruta) { ExpensesScreen(viewModel) }
            composable(Pantalla.Mas.ruta) { MoreScreen(viewModel) }
        }
    }
}
