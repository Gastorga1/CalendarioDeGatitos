package com.example.calendariogatito.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.repository.AppRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == "android.intent.action.QUICKBOOT_POWERON") {
            
            // Reprogramar todas las notificaciones de tareas incompletas
            val database = AppDatabase.getDatabase(context)
            val repository = AppRepository(database)
            val scheduler = NotificationScheduler(context)
            
            CoroutineScope(Dispatchers.IO).launch {
                val tasks = repository.getIncompleteTasks().first()
                scheduler.rescheduleAllTasks(tasks)
            }
        }
    }
}
