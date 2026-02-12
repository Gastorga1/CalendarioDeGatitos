package com.example.calendariogatito.ui.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.calendariogatito.model.Task
import com.example.calendariogatito.model.TaskImportance
import com.example.calendariogatito.model.CatCustomization
import com.example.calendariogatito.repository.AppRepository
import com.example.calendariogatito.notifications.NotificationScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

class CalendarViewModel(
    private val repository: AppRepository,
    private val notificationScheduler: NotificationScheduler)
    : ViewModel() {

    private val _selectedDate = MutableStateFlow(Calendar.getInstance())
    val selectedDate: StateFlow<Calendar> = _selectedDate.asStateFlow()
    
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()
    
    private val _catCustomization = MutableStateFlow<CatCustomization?>(null)
    val catCustomization: StateFlow<CatCustomization?> = _catCustomization.asStateFlow()
    
    init {
        loadTasksForSelectedDate()
        loadCatCustomization()
    }
    
    private fun loadTasksForSelectedDate() {
        viewModelScope.launch {
            repository.getTasksByDate(_selectedDate.value).collect { taskList ->
                _tasks.value = taskList
            }
        }
    }
    
    private fun loadCatCustomization() {
        viewModelScope.launch {
            repository.getCatCustomization().collect { cat ->
                _catCustomization.value = cat
            }
        }
    }
    
    fun selectDate(date: Calendar) {
        _selectedDate.value = date
        loadTasksForSelectedDate()
    }
    
    fun addTask(
        title: String,
        description: String,
        date: Long,
        importance: TaskImportance
    ) {
        viewModelScope.launch {
            val task = Task(
                title = title,
                description = description,
                date = date,
                importance = importance
            )
            val taskId = repository.insertTask(task)
            
            // Schedule notifications
            notificationScheduler.scheduleNotifications(
                task.copy(id = taskId.toInt())
            )
        }
    }
    
    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task)
            notificationScheduler.scheduleNotifications(task)
        }
    }
    
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
            notificationScheduler.cancelNotifications(task.id)
        }
    }
    
    fun completeTask(taskId: Int) {
        viewModelScope.launch {
            repository.completeTask(taskId)
            notificationScheduler.cancelNotifications(taskId)
        }
    }
    
    fun ignoreTask(taskId: Int) {
        viewModelScope.launch {
            repository.ignoreTask(taskId)
            notificationScheduler.cancelNotifications(taskId)
        }
    }
}

class CalendarViewModelFactory(
    private val repository: AppRepository,
    private val notificationScheduler: NotificationScheduler
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalendarViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CalendarViewModel(repository, notificationScheduler) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
