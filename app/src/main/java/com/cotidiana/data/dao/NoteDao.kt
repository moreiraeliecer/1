package com.cotidiana.data.dao

import androidx.room.*
import com.cotidiana.data.entities.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY fechaModificacion DESC")
    fun obtenerTodas(): Flow<List<Note>>

    @Query("SELECT DISTINCT carpeta FROM notes ORDER BY carpeta ASC")
    fun obtenerCarpetas(): Flow<List<String>>

    @Insert
    suspend fun insertar(note: Note): Long

    @Update
    suspend fun actualizar(note: Note)

    @Delete
    suspend fun eliminar(note: Note)
}
