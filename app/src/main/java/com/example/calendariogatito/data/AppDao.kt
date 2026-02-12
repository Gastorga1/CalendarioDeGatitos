package com.example.calendariogatito.data

import androidx.room.*
import com.example.calendariogatito.model.Task
import com.example.calendariogatito.model.CatCustomization
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY date ASC")
    fun getAllTasks(): Flow<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE date >= :startDate AND date < :endDate ORDER BY date ASC")
    fun getTasksByDate(startDate: Long, endDate: Long): Flow<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE isCompleted = 0 ORDER BY date ASC")
    fun getIncompleteTasks(): Flow<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: Int): Task?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long
    
    @Update
    suspend fun updateTask(task: Task)
    
    @Delete
    suspend fun deleteTask(task: Task)
    
    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTaskById(taskId: Int)
}

@Dao
interface CatCustomizationDao {
    @Query("SELECT * FROM cat_customization WHERE id = 1")
    fun getCatCustomization(): Flow<CatCustomization?>
    
    @Query("SELECT * FROM cat_customization WHERE id = 1")
    suspend fun getCatCustomizationSync(): CatCustomization?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCatCustomization(catCustomization: CatCustomization)
    
    @Update
    suspend fun updateCatCustomization(catCustomization: CatCustomization)
    
    @Query("UPDATE cat_customization SET points = points + :pointsToAdd WHERE id = 1")
    suspend fun addPoints(pointsToAdd: Int)
    
    @Query("UPDATE cat_customization SET points = points - :pointsToSpend WHERE id = 1")
    suspend fun spendPoints(pointsToSpend: Int)
}
