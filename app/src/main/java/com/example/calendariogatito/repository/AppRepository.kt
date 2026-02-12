package com.example.calendariogatito.repository

import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.model.Task
import com.example.calendariogatito.model.CatCustomization
import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class AppRepository(private val database: AppDatabase) {
    
    // Task operations
    fun getAllTasks(): Flow<List<Task>> = database.taskDao().getAllTasks()
    
    fun getTasksByDate(date: Calendar): Flow<List<Task>> {
        val startOfDay = date.clone() as Calendar
        startOfDay.set(Calendar.HOUR_OF_DAY, 0)
        startOfDay.set(Calendar.MINUTE, 0)
        startOfDay.set(Calendar.SECOND, 0)
        
        val endOfDay = date.clone() as Calendar
        endOfDay.set(Calendar.HOUR_OF_DAY, 23)
        endOfDay.set(Calendar.MINUTE, 59)
        endOfDay.set(Calendar.SECOND, 59)
        
        return database.taskDao().getTasksByDate(
            startOfDay.timeInMillis,
            endOfDay.timeInMillis
        )
    }
    
    fun getIncompleteTasks(): Flow<List<Task>> = 
        database.taskDao().getIncompleteTasks()
    
    suspend fun getTaskById(taskId: Int): Task? = 
        database.taskDao().getTaskById(taskId)
    
    suspend fun insertTask(task: Task): Long = 
        database.taskDao().insertTask(task)
    
    suspend fun updateTask(task: Task) = 
        database.taskDao().updateTask(task)
    
    suspend fun deleteTask(task: Task) = 
        database.taskDao().deleteTask(task)
    
    suspend fun completeTask(taskId: Int) {
        val task = database.taskDao().getTaskById(taskId)
        task?.let {
            val updatedTask = it.copy(
                isCompleted = true,
                completedDate = System.currentTimeMillis()
            )
            database.taskDao().updateTask(updatedTask)
            
            // Award points
            if (!it.ignored) {
                database.catCustomizationDao().addPoints(it.importance.points)
            }
        }
    }
    
    suspend fun ignoreTask(taskId: Int) {
        val task = database.taskDao().getTaskById(taskId)
        task?.let {
            val updatedTask = it.copy(ignored = true)
            database.taskDao().updateTask(updatedTask)
        }
    }
    
    // Cat customization operations
    fun getCatCustomization(): Flow<CatCustomization?> = 
        database.catCustomizationDao().getCatCustomization()
    
    suspend fun getCatCustomizationSync(): CatCustomization {
        var cat = database.catCustomizationDao().getCatCustomizationSync()
        if (cat == null) {
            cat = CatCustomization()
            database.catCustomizationDao().insertCatCustomization(cat)
        }
        return cat
    }
    
    suspend fun unlockItem(itemId: String, itemType: String, cost: Int): Boolean {
        val cat = getCatCustomizationSync()
        
        if (cat.points < cost) {
            return false
        }
        
        val updatedCat = when (itemType) {
            "SKIN" -> cat.copy(
                points = cat.points - cost,
                unlockedSkins = cat.unlockedSkins + itemId
            )
            "HAT" -> cat.copy(
                points = cat.points - cost,
                unlockedHats = cat.unlockedHats + itemId
            )
            "ACCESSORY" -> cat.copy(
                points = cat.points - cost,
                unlockedAccessories = cat.unlockedAccessories + itemId
            )
            else -> return false
        }
        
        database.catCustomizationDao().updateCatCustomization(updatedCat)
        return true
    }
    
    suspend fun equipItem(itemId: String?, itemType: String) {
        val cat = getCatCustomizationSync()
        
        val updatedCat = when (itemType) {
            "SKIN" -> cat.copy(selectedSkin = itemId ?: "default")
            "HAT" -> cat.copy(selectedHat = itemId)
            "ACCESSORY" -> cat.copy(selectedAccessory = itemId)
            else -> return
        }
        
        database.catCustomizationDao().updateCatCustomization(updatedCat)
    }
}
