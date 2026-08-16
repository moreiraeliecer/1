package com.cotidiana.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Notes
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Pantalla(val ruta: String, val etiqueta: String, val icono: ImageVector) {
    object Inicio : Pantalla("inicio", "Inicio", Icons.Filled.Home)
    object Checklist : Pantalla("checklist", "Checklist", Icons.Filled.CheckCircle)
    object Notas : Pantalla("notas", "Notas", Icons.Filled.Notes)
    object Gastos : Pantalla("gastos", "Gastos", Icons.Filled.List)
    object Mas : Pantalla("mas", "Más", Icons.Filled.MoreHoriz)
}

val itemsNavegacion = listOf(
    Pantalla.Inicio,
    Pantalla.Checklist,
    Pantalla.Notas,
    Pantalla.Gastos,
    Pantalla.Mas
)
