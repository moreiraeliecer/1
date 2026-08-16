package com.cotidiana.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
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

@Database(
    entities = [ChecklistItem::class, Reminder::class, Note::class, Expense::class, SavingsGoal::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun checklistDao(): ChecklistDao
    abstract fun reminderDao(): ReminderDao
    abstract fun noteDao(): NoteDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun savingsGoalDao(): SavingsGoalDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerInstancia(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cotidiana_db"
                ).build()
                INSTANCE = instancia
                instancia
            }
        }
    }
}
