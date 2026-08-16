package com.cotidiana.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.cotidiana.util.ReminderScheduler
import com.cotidiana.viewmodel.AppViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoreScreen(viewModel: AppViewModel) {
    val context = LocalContext.current
    val recordatorios by viewModel.recordatorios.collectAsState()
    val meta by viewModel.metaAhorro.collectAsState()

    var mostrarDialogoRecordatorio by remember { mutableStateOf(false) }
    var mostrarDialogoMeta by remember { mutableStateOf(false) }
    var mostrarDialogoAhorro by remember { mutableStateOf(false) }

    val formatoFechaHora = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ---- Meta y racha de ahorro ----
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Meta de ahorro", style = MaterialTheme.typography.titleMedium)
                    if (meta != null && meta!!.montoObjetivo > 0) {
                        Text(meta!!.nombre, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "₡${"%.2f".format(meta!!.montoAhorrado)} de ₡${"%.2f".format(meta!!.montoObjetivo)}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            "Racha: ${meta!!.ultimoHitoAlcanzado}% de hitos alcanzados",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { mostrarDialogoMeta = true }) { Text("Editar meta") }
                            Button(onClick = { mostrarDialogoAhorro = true }) { Text("Registrar ahorro") }
                        }
                    } else {
                        Text("Todavía no definiste una meta de ahorro.", style = MaterialTheme.typography.bodyMedium)
                        Button(onClick = { mostrarDialogoMeta = true }) { Text("Definir meta") }
                    }
                }
            }
        }

        item { Divider() }

        // ---- Recordatorios ----
        item {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("Recordatorios", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                IconButton(onClick = { mostrarDialogoRecordatorio = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Nuevo recordatorio")
                }
            }
        }

        if (recordatorios.isEmpty()) {
            item { Text("No hay recordatorios programados.", style = MaterialTheme.typography.bodyMedium) }
        }

        items(recordatorios, key = { it.id }) { recordatorio ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(recordatorio.titulo, style = MaterialTheme.typography.titleMedium)
                        if (recordatorio.descripcion.isNotBlank()) {
                            Text(recordatorio.descripcion, style = MaterialTheme.typography.bodyMedium)
                        }
                        Text(formatoFechaHora.format(Date(recordatorio.fechaHora)), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                    }
                    IconButton(onClick = {
                        ReminderScheduler.cancelar(context, recordatorio.id)
                        viewModel.eliminarRecordatorio(recordatorio)
                    }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(40.dp)) }
    }

    // ---- Diálogo: nuevo recordatorio ----
    if (mostrarDialogoRecordatorio) {
        var titulo by remember { mutableStateOf("") }
        var descripcion by remember { mutableStateOf("") }
        val calendar = remember { Calendar.getInstance() }
        var fechaHoraTexto by remember { mutableStateOf("Elegir fecha y hora") }
        var fechaHoraMillis by remember { mutableStateOf<Long?>(null) }

        AlertDialog(
            onDismissRequest = { mostrarDialogoRecordatorio = false },
            title = { Text("Nuevo recordatorio") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") }, singleLine = true)
                    OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción (opcional)") })
                    Button(onClick = {
                        DatePickerDialog(context, { _, year, month, day ->
                            calendar.set(Calendar.YEAR, year)
                            calendar.set(Calendar.MONTH, month)
                            calendar.set(Calendar.DAY_OF_MONTH, day)
                            TimePickerDialog(context, { _, hour, minute ->
                                calendar.set(Calendar.HOUR_OF_DAY, hour)
                                calendar.set(Calendar.MINUTE, minute)
                                calendar.set(Calendar.SECOND, 0)
                                fechaHoraMillis = calendar.timeInMillis
                                fechaHoraTexto = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(calendar.time)
                            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
                        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
                    }) { Text(fechaHoraTexto) }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val fecha = fechaHoraMillis
                    if (titulo.isNotBlank() && fecha != null) {
                        viewModel.agregarRecordatorio(titulo.trim(), descripcion.trim(), fecha) { id ->
                            ReminderScheduler.programar(context, id, titulo.trim(), descripcion.trim(), fecha)
                        }
                        mostrarDialogoRecordatorio = false
                    } else {
                        Toast.makeText(context, "Completá título y fecha", Toast.LENGTH_SHORT).show()
                    }
                }) { Text("Guardar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoRecordatorio = false }) { Text("Cancelar") }
            }
        )
    }

    // ---- Diálogo: definir/editar meta ----
    if (mostrarDialogoMeta) {
        var nombre by remember { mutableStateOf(meta?.nombre ?: "") }
        var montoObjetivo by remember { mutableStateOf(if ((meta?.montoObjetivo ?: 0.0) > 0) meta!!.montoObjetivo.toString() else "") }

        AlertDialog(
            onDismissRequest = { mostrarDialogoMeta = false },
            title = { Text("Meta de ahorro") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre de la meta") }, singleLine = true)
                    OutlinedTextField(value = montoObjetivo, onValueChange = { montoObjetivo = it }, label = { Text("Monto objetivo") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val monto = montoObjetivo.replace(",", ".").toDoubleOrNull()
                    if (monto != null && monto > 0) {
                        viewModel.definirMeta(nombre.trim(), monto)
                        mostrarDialogoMeta = false
                    }
                }) { Text("Guardar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoMeta = false }) { Text("Cancelar") }
            }
        )
    }

    // ---- Diálogo: registrar ahorro ----
    if (mostrarDialogoAhorro) {
        var monto by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { mostrarDialogoAhorro = false },
            title = { Text("Registrar ahorro") },
            text = {
                OutlinedTextField(value = monto, onValueChange = { monto = it }, label = { Text("Monto ahorrado") }, singleLine = true)
            },
            confirmButton = {
                TextButton(onClick = {
                    val montoDouble = monto.replace(",", ".").toDoubleOrNull()
                    if (montoDouble != null && montoDouble > 0) {
                        viewModel.registrarAhorro(montoDouble) { nuevosHitos ->
                            if (nuevosHitos.isNotEmpty()) {
                                Toast.makeText(
                                    context,
                                    "¡Nuevo hito alcanzado: ${nuevosHitos.last()}%! 🎉",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                        mostrarDialogoAhorro = false
                    }
                }) { Text("Guardar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoAhorro = false }) { Text("Cancelar") }
            }
        )
    }
}
