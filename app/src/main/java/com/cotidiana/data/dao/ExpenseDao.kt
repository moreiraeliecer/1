package com.cotidiana.data.dao

import androidx.room.*
import com.cotidiana.data.entities.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY fecha DESC")
    fun obtenerTodos(): Flow<List<Expense>>

    @Query("SELECT COALESCE(SUM(monto), 0.0) FROM expenses WHERE fecha BETWEEN :inicio AND :fin")
    fun obtenerTotalEntreFechas(inicio: Long, fin: Long): Flow<Double>

    @Insert
    suspend fun insertar(expense: Expense): Long

    @Update
    suspend fun actualizar(expense: Expense)

    @Delete
    suspend fun eliminar(expense: Expense)
}
