package com.example.calendariogatito.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val date: Long, // Timestamp
    val importance: TaskImportance,
    val isCompleted: Boolean = false,
    val completedDate: Long? = null,
    val notificationCount: Int = 0,
    val ignored: Boolean = false
)

enum class TaskImportance(val level: Int, val points: Int, val notificationIntervalMinutes: Int) {
    BAJA(1, 10, 120),      // Notifica cada 2 horas
    MEDIA(2, 25, 60),      // Notifica cada 1 hora
    ALTA(3, 50, 30),       // Notifica cada 30 minutos
    URGENTE(4, 100, 15)    // Notifica cada 15 minutos
}
