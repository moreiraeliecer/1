package com.cotidiana.data.dao

import androidx.room.*
import com.cotidiana.data.entities.Reminder
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminders ORDER BY fechaHora ASC")
    fun obtenerTodos(): Flow<List<Reminder>>

    @Insert
    suspend fun insertar(reminder: Reminder): Long

    @Update
    suspend fun actualizar(reminder: Reminder)

    @Delete
    suspend fun eliminar(reminder: Reminder)

    @Query("SELECT * FROM reminders WHERE id = :id")
    suspend fun obtenerPorId(id: Long): Reminder?
}
