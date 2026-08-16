package com.cotidiana.data.dao

import androidx.room.*
import com.cotidiana.data.entities.ChecklistItem
import kotlinx.coroutines.flow.Flow

@Dao
interface ChecklistDao {
    @Query("SELECT * FROM checklist_items ORDER BY completado ASC, orden ASC, fechaCreacion DESC")
    fun obtenerTodos(): Flow<List<ChecklistItem>>

    @Insert
    suspend fun insertar(item: ChecklistItem): Long

    @Update
    suspend fun actualizar(item: ChecklistItem)

    @Delete
    suspend fun eliminar(item: ChecklistItem)
}
