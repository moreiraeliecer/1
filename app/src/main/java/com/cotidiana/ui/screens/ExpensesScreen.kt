package com.cotidiana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpensesScreen(viewModel: AppViewModel) {
    val gastos by viewModel.gastos.collectAsState()
    var mostrarDialogo by remember { mutableStateOf(false) }
    val formatoFecha = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar gasto")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (gastos.isEmpty()) {
                item {
                    Text(
                        "No has registrado gastos todavía.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            items(gastos, key = { it.id }) { gasto ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("₡${"%.2f".format(gasto.monto)} — ${gasto.categoria}", style = MaterialTheme.typography.titleMedium)
                            Text(formatoFecha.format(Date(gasto.fecha)), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                            if (gasto.nota.isNotBlank()) {
                                Text(gasto.nota, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        IconButton(onClick = { viewModel.eliminarGasto(gasto) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            }
        }
    }

    if (mostrarDialogo) {
        var monto by remember { mutableStateOf("") }
        var categoria by remember { mutableStateOf("") }
        var nota by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Nuevo gasto") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = monto, onValueChange = { monto = it }, label = { Text("Monto") }, singleLine = true)
                    OutlinedTextField(value = categoria, onValueChange = { categoria = it }, label = { Text("Categoría") }, singleLine = true)
                    OutlinedTextField(value = nota, onValueChange = { nota = it }, label = { Text("Nota (opcional)") })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val montoDouble = monto.replace(",", ".").toDoubleOrNull()
                    if (montoDouble != null && categoria.isNotBlank()) {
                        viewModel.agregarGasto(montoDouble, categoria.trim(), System.currentTimeMillis(), nota.trim())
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
