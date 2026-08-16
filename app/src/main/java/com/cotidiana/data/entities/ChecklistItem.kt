package com.cotidiana.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checklist_items")
data class ChecklistItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val texto: String,
    val completado: Boolean = false,
    val fechaCreacion: Long = System.currentTimeMillis(),
    val orden: Int = 0
)
