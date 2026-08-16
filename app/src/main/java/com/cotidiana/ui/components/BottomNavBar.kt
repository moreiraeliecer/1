package com.cotidiana.ui.components

import androidx.compose.material3.Icon
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.cotidiana.ui.navigation.itemsNavegacion

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar {
        itemsNavegacion.forEach { pantalla ->
            val seleccionado = currentDestination?.hierarchy?.any { it.route == pantalla.ruta } == true
            NavigationBarItem(
                selected = seleccionado,
                onClick = {
                    navController.navigate(pantalla.ruta) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(pantalla.icono, contentDescription = pantalla.etiqueta) },
                label = { Text(pantalla.etiqueta) }
            )
        }
    }
}
