package com.cotidiana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cotidiana.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(viewModel: AppViewModel) {
    val notas by viewModel.notas.collectAsState()
    val carpetas by viewModel.carpetasNotas.collectAsState()
    var carpetaSeleccionada by remember { mutableStateOf<String?>(null) }
    var mostrarDialogo by remember { mutableStateOf(false) }

    val notasFiltradas = if (carpetaSeleccionada == null) notas
        else notas.filter { it.carpeta == carpetaSeleccionada }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Nueva nota")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (carpetas.isNotEmpty()) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = carpetaSeleccionada == null,
                            onClick = { carpetaSeleccionada = null },
                            label = { Text("Todas") }
                        )
                    }
                    items(carpetas) { carpeta ->
                        FilterChip(
                            selected = carpetaSeleccionada == carpeta,
                            onClick = { carpetaSeleccionada = carpeta },
                            label = { Text(carpeta) }
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (notasFiltradas.isEmpty()) {
                    item {
                        Text(
                            "No hay notas en esta carpeta todavía.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                }
                items(notasFiltradas, key = { it.id }) { nota ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row {
                                Text(nota.titulo, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                                Text(nota.carpeta, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            }
                            Text(
                                nota.contenido,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (mostrarDialogo) {
        var titulo by remember { mutableStateOf("") }
        var contenido by remember { mutableStateOf("") }
        var carpeta by remember { mutableStateOf(carpetaSeleccionada ?: "") }

        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Nueva nota") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") }, singleLine = true)
                    OutlinedTextField(value = contenido, onValueChange = { contenido = it }, label = { Text("Contenido") })
                    OutlinedTextField(value = carpeta, onValueChange = { carpeta = it }, label = { Text("Carpeta (opcional)") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (titulo.isNotBlank()) {
                        viewModel.agregarNota(titulo.trim(), contenido.trim(), carpeta.trim())
                        mostrarDialogo = false
                    }
                }) { Text("Guardar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogo = false }) { Text("Cancelar") }
            }
        )
    }
}
