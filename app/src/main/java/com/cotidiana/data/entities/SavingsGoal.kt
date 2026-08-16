package com.cotidiana.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Guardamos una sola meta general de ahorro (fila única, id fijo = 1)
@Entity(tableName = "savings_goal")
data class SavingsGoal(
    @PrimaryKey val id: Int = 1,
    val nombre: String = "Mi meta de ahorro",
    val montoObjetivo: Double = 0.0,
    val montoAhorrado: Double = 0.0,
    val ultimoHitoAlcanzado: Int = 0 // último porcentaje (múltiplo de 5) ya celebrado en la racha
)
