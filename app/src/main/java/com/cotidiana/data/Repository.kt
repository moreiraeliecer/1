package com.cotidiana.data

import com.cotidiana.data.dao.ChecklistDao
import com.cotidiana.data.dao.ExpenseDao
import com.cotidiana.data.dao.NoteDao
import com.cotidiana.data.dao.ReminderDao
import com.cotidiana.data.dao.SavingsGoalDao
import com.cotidiana.data.entities.ChecklistItem
import com.cotidiana.data.entities.Expense
import com.cotidiana.data.entities.Note
import com.cotidiana.data.entities.Reminder
import com.cotidiana.data.entities.SavingsGoal
import kotlinx.coroutines.flow.Flow

class Repository(
    private val checklistDao: ChecklistDao,
    private val reminderDao: ReminderDao,
    private val noteDao: NoteDao,
    private val expenseDao: ExpenseDao,
    private val savingsGoalDao: SavingsGoalDao
) {
    // Checklist
    fun obtenerChecklist(): Flow<List<ChecklistItem>> = checklistDao.obtenerTodos()
    suspend fun agregarItemChecklist(item: ChecklistItem) = checklistDao.insertar(item)
    suspend fun actualizarItemChecklist(item: ChecklistItem) = checklistDao.actualizar(item)
    suspend fun eliminarItemChecklist(item: ChecklistItem) = checklistDao.eliminar(item)

    // Recordatorios
    fun obtenerRecordatorios(): Flow<List<Reminder>> = reminderDao.obtenerTodos()
    suspend fun agregarRecordatorio(reminder: Reminder): Long = reminderDao.insertar(reminder)
    suspend fun actualizarRecordatorio(reminder: Reminder) = reminderDao.actualizar(reminder)
    suspend fun eliminarRecordatorio(reminder: Reminder) = reminderDao.eliminar(reminder)

    // Notas
    fun obtenerNotas(): Flow<List<Note>> = noteDao.obtenerTodas()
    fun obtenerCarpetas(): Flow<List<String>> = noteDao.obtenerCarpetas()
    suspend fun agregarNota(note: Note) = noteDao.insertar(note)
    suspend fun actualizarNota(note: Note) = noteDao.actualizar(note)
    suspend fun eliminarNota(note: Note) = noteDao.eliminar(note)

    // Gastos
    fun obtenerGastos(): Flow<List<Expense>> = expenseDao.obtenerTodos()
    suspend fun agregarGasto(expense: Expense) = expenseDao.insertar(expense)
    suspend fun eliminarGasto(expense: Expense) = expenseDao.eliminar(expense)

    // Meta de ahorro
    fun obtenerMetaAhorro(): Flow<SavingsGoal?> = savingsGoalDao.obtenerMeta()
    suspend fun guardarMetaAhorro(goal: SavingsGoal) = savingsGoalDao.guardar(goal)
}
