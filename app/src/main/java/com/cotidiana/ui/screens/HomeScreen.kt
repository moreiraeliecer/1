package com.cotidiana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.cotidiana.data.Quotes
import com.cotidiana.viewmodel.AppViewModel

@Composable
fun HomeScreen(viewModel: AppViewModel) {
    val frase = Quotes.fraseDelDia()
    val checklist by viewModel.checklist.collectAsState()
    val meta by viewModel.metaAhorro.collectAsState()

    val tareasPendientes = checklist.count { !it.completado }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "\u201C${frase.texto}\u201D",
                    style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic)
                )
                Text(
                    text = "\u2014 ${frase.autor}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Tareas pendientes hoy", style = MaterialTheme.typography.titleMedium)
                Text("$tareasPendientes tarea(s) por completar", style = MaterialTheme.typography.bodyMedium)
            }
        }

        if (meta != null && meta!!.montoObjetivo > 0) {
            val progreso = (meta!!.montoAhorrado / meta!!.montoObjetivo).toFloat().coerceIn(0f, 1f)
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(meta!!.nombre, style = MaterialTheme.typography.titleMedium)
                    LinearProgressIndicator(
                        progress = { progreso },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        "${(progreso * 100).toInt()}% de la meta alcanzado",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
