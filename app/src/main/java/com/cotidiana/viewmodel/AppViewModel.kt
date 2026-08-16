package com.cotidiana.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.cotidiana.data.AppDatabase
import com.cotidiana.data.Repository
import com.cotidiana.data.entities.ChecklistItem
import com.cotidiana.data.entities.Expense
import com.cotidiana.data.entities.Note
import com.cotidiana.data.entities.Reminder
import com.cotidiana.data.entities.SavingsGoal
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.obtenerInstancia(application)
    private val repository = Repository(
        db.checklistDao(),
        db.reminderDao(),
        db.noteDao(),
        db.expenseDao(),
        db.savingsGoalDao()
    )

    val checklist: StateFlow<List<ChecklistItem>> = repository.obtenerChecklist()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recordatorios: StateFlow<List<Reminder>> = repository.obtenerRecordatorios()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notas: StateFlow<List<Note>> = repository.obtenerNotas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val carpetasNotas: StateFlow<List<String>> = repository.obtenerCarpetas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), listOf("General"))

    val gastos: StateFlow<List<Expense>> = repository.obtenerGastos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val metaAhorro: StateFlow<SavingsGoal?> = repository.obtenerMetaAhorro()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // ---- Checklist ----
    fun agregarTarea(texto: String) = viewModelScope.launch {
        repository.agregarItemChecklist(ChecklistItem(texto = texto))
    }

    fun alternarCompletado(item: ChecklistItem) = viewModelScope.launch {
        repository.actualizarItemChecklist(item.copy(completado = !item.completado))
    }

    fun eliminarTarea(item: ChecklistItem) = viewModelScope.launch {
        repository.eliminarItemChecklist(item)
    }

    // ---- Recordatorios ----
    fun agregarRecordatorio(titulo: String, descripcion: String, fechaHora: Long, onCreado: (Long) -> Unit) =
        viewModelScope.launch {
            val id = repository.agregarRecordatorio(
                Reminder(titulo = titulo, descripcion = descripcion, fechaHora = fechaHora)
            )
            onCreado(id)
        }

    fun eliminarRecordatorio(reminder: Reminder) = viewModelScope.launch {
        repository.eliminarRecordatorio(reminder)
    }

    // ---- Notas ----
    fun agregarNota(titulo: String, contenido: String, carpeta: String) = viewModelScope.launch {
        repository.agregarNota(Note(titulo = titulo, contenido = contenido, carpeta = carpeta.ifBlank { "General" }))
    }

    fun actualizarNota(note: Note) = viewModelScope.launch {
        repository.actualizarNota(note.copy(fechaModificacion = System.currentTimeMillis()))
    }

    fun eliminarNota(note: Note) = viewModelScope.launch {
        repository.eliminarNota(note)
    }

    // ---- Gastos ----
    fun agregarGasto(monto: Double, categoria: String, fecha: Long, nota: String) = viewModelScope.launch {
        repository.agregarGasto(Expense(monto = monto, categoria = categoria, fecha = fecha, nota = nota))
    }

    fun eliminarGasto(expense: Expense) = viewModelScope.launch {
        repository.eliminarGasto(expense)
    }

    // ---- Meta y racha de ahorro ----
    fun definirMeta(nombre: String, montoObjetivo: Double) = viewModelScope.launch {
        val actual = metaAhorro.value ?: SavingsGoal()
        repository.guardarMetaAhorro(
            actual.copy(nombre = nombre.ifBlank { "Mi meta de ahorro" }, montoObjetivo = montoObjetivo)
        )
    }

    /**
     * Registra un aporte de ahorro. Devuelve la lista de nuevos hitos de 5% alcanzados
     * (para poder mostrar una celebración en pantalla si corresponde).
     */
    fun registrarAhorro(monto: Double, onNuevosHitos: (List<Int>) -> Unit) = viewModelScope.launch {
        val actual = metaAhorro.value ?: SavingsGoal()
        if (actual.montoObjetivo <= 0.0) return@launch

        val nuevoMontoAhorrado = actual.montoAhorrado + monto
        val porcentajeActual = ((nuevoMontoAhorrado / actual.montoObjetivo) * 100).toInt().coerceAtMost(100)
        val nuevosHitos = mutableListOf<Int>()

        var hito = actual.ultimoHitoAlcanzado
        while (hito + 5 <= porcentajeActual) {
            hito += 5
            nuevosHitos.add(hito)
        }

        repository.guardarMetaAhorro(
            actual.copy(montoAhorrado = nuevoMontoAhorrado, ultimoHitoAlcanzado = hito)
        )
        onNuevosHitos(nuevosHitos)
    }
}
