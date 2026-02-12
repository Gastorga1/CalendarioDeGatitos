package com.example.calendariogatito.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.calendariogatito.model.Task
import com.example.calendariogatito.model.TaskImportance

class NotificationScheduler(private val context: Context) {
    
    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    
    fun scheduleNotifications(task: Task) {
        if (task.isCompleted || task.ignored) {
            cancelNotifications(task.id)
            return
        }
        
        val interval = task.importance.notificationIntervalMinutes * 60 * 1000L
        val startTime = task.date
        
        // Schedule first notification at task time
        scheduleNotification(task, startTime)
        
        // Schedule repeating notifications based on importance
        val now = System.currentTimeMillis()
        if (startTime > now) {
            // If task is in the future, start repeating after task time
            scheduleRepeatingNotifications(task, startTime, interval)
        } else {
            // If task is now or in the past, start repeating immediately
            scheduleRepeatingNotifications(task, now, interval)
        }
    }
    
    private fun scheduleNotification(task: Task, triggerTime: Long) {
        val intent = Intent(context, TaskNotificationReceiver::class.java).apply {
            putExtra("TASK_ID", task.id)
            putExtra("TASK_TITLE", task.title)
            putExtra("IMPORTANCE", task.importance.name)
        }
        
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            task.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerTime,
            pendingIntent
        )
    }
    
    private fun scheduleRepeatingNotifications(task: Task, startTime: Long, interval: Long) {
        val intent = Intent(context, TaskNotificationReceiver::class.java).apply {
            putExtra("TASK_ID", task.id)
            putExtra("TASK_TITLE", task.title)
            putExtra("IMPORTANCE", task.importance.name)
        }
        
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            task.id + 10000, // Different request code for repeating
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            startTime,
            interval,
            pendingIntent
        )
    }
    
    fun cancelNotifications(taskId: Int) {
        // Cancel single notification
        val intent = Intent(context, TaskNotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            taskId,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
        
        // Cancel repeating notification
        val repeatingIntent = Intent(context, TaskNotificationReceiver::class.java)
        val repeatingPendingIntent = PendingIntent.getBroadcast(
            context,
            taskId + 10000,
            repeatingIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(repeatingPendingIntent)
    }
    
    fun rescheduleAllTasks(tasks: List<Task>) {
        tasks.forEach { task ->
            if (!task.isCompleted && !task.ignored) {
                scheduleNotifications(task)
            }
        }
    }
}
