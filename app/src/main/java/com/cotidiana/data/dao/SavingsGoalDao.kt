package com.cotidiana.data.dao

import androidx.room.*
import com.cotidiana.data.entities.SavingsGoal
import kotlinx.coroutines.flow.Flow

@Dao
interface SavingsGoalDao {
    @Query("SELECT * FROM savings_goal WHERE id = 1")
    fun obtenerMeta(): Flow<SavingsGoal?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(goal: SavingsGoal)
}
