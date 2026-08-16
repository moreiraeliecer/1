package com.cotidiana.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val monto: Double,
    val categoria: String,
    val fecha: Long,
    val nota: String = ""
)
