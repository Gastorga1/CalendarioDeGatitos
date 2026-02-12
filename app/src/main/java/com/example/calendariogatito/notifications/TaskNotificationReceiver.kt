package com.example.calendariogatito.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.calendariogatito.R
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.repository.AppRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TaskNotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra("TASK_ID", -1)
        val taskTitle = intent.getStringExtra("TASK_TITLE") ?: "Tarea"
        val importance = intent.getStringExtra("IMPORTANCE") ?: "MEDIA"
        
        if (taskId != -1) {
            showNotification(context, taskId, taskTitle, importance)
        }
    }
    
    private fun showNotification(context: Context, taskId: Int, taskTitle: String, importance: String) {
        createNotificationChannel(context)
        
        // Intent para completar la tarea
        val completeIntent = Intent(context, TaskActionReceiver::class.java).apply {
            action = "COMPLETE_TASK"
            putExtra("TASK_ID", taskId)
        }
        val completePendingIntent = PendingIntent.getBroadcast(
            context,
            taskId * 2,
            completeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        // Intent para ignorar la tarea
        val ignoreIntent = Intent(context, TaskActionReceiver::class.java).apply {
            action = "IGNORE_TASK"
            putExtra("TASK_ID", taskId)
        }
        val ignorePendingIntent = PendingIntent.getBroadcast(
            context,
            taskId * 2 + 1,
            ignoreIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val catMessage = getCatMessage(importance)
        
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_cat_notification)
            .setContentTitle("🐱 $catMessage")
            .setContentText(taskTitle)
            .setPriority(getNotificationPriority(importance))
            .setAutoCancel(true)
            .addAction(R.drawable.ic_check, "Completar", completePendingIntent)
            .addAction(R.drawable.ic_close, "Ignorar", ignorePendingIntent)
            .build()
        
        with(NotificationManagerCompat.from(context)) {
            notify(taskId, notification)
        }
    }
    
    private fun getCatMessage(importance: String): String {
        return when (importance) {
            "BAJA" -> "Miau~ Tienes una tarea pendiente"
            "MEDIA" -> "Miau miau! No olvides tu tarea"
            "ALTA" -> "¡MIAU! ¡Esta tarea es importante!"
            "URGENTE" -> "¡¡MIAU MIAU!! ¡¡URGENTE!!"
            else -> "Miau~ Recordatorio"
        }
    }
    
    private fun getNotificationPriority(importance: String): Int {
        return when (importance) {
            "BAJA" -> NotificationCompat.PRIORITY_LOW
            "MEDIA" -> NotificationCompat.PRIORITY_DEFAULT
            "ALTA" -> NotificationCompat.PRIORITY_HIGH
            "URGENTE" -> NotificationCompat.PRIORITY_MAX
            else -> NotificationCompat.PRIORITY_DEFAULT
        }
    }
    
    private fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Recordatorios de Gatito"
            val descriptionText = "Notificaciones de tareas pendientes"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    companion object {
        const val CHANNEL_ID = "task_notifications"
    }
}

class TaskActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra("TASK_ID", -1)
        
        if (taskId == -1) return
        
        val database = AppDatabase.getDatabase(context)
        val repository = AppRepository(database)
        
        CoroutineScope(Dispatchers.IO).launch {
            when (intent.action) {
                "COMPLETE_TASK" -> {
                    repository.completeTask(taskId)
                }
                "IGNORE_TASK" -> {
                    repository.ignoreTask(taskId)
                }
            }
            
            // Cancelar la notificación
            NotificationManagerCompat.from(context).cancel(taskId)
        }
    }
}
