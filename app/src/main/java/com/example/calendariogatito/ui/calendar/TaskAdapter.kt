package com.example.calendariogatito.ui.calendar

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.calendariogatito.R
import com.example.calendariogatito.databinding.ItemTaskBinding
import com.example.calendariogatito.model.Task
import com.example.calendariogatito.model.TaskImportance
import java.text.SimpleDateFormat
import java.util.*

class TaskAdapter(
    private val onTaskClick: (Task) -> Unit,
    private val onCompleteClick: (Int) -> Unit,
    private val onDeleteClick: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class TaskViewHolder(
        private val binding: ItemTaskBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(task: Task) {
            binding.apply {
                // Título y descripción
                taskTitleTextView.text = task.title
                taskDescriptionTextView.text = task.description
                
                // Checkbox
                taskCheckBox.isChecked = task.isCompleted
                
                // Estilo tachado si está completada
                if (task.isCompleted) {
                    taskTitleTextView.paintFlags = 
                        taskTitleTextView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                    taskDescriptionTextView.paintFlags = 
                        taskDescriptionTextView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                } else {
                    taskTitleTextView.paintFlags = 
                        taskTitleTextView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    taskDescriptionTextView.paintFlags = 
                        taskDescriptionTextView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                }
                
                // Formatear hora
                val dateFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
                taskTimeTextView.text = dateFormat.format(Date(task.date))
                
                // Configurar importancia
                val importanceColor = getImportanceColor(task.importance)
                importanceIndicator.setBackgroundColor(importanceColor)
                
                importanceTagTextView.apply {
                    text = getImportanceText(task.importance)
                    setBackgroundColor(importanceColor)
                }
                
                // Listeners
                root.setOnClickListener { 
                    if (!task.isCompleted) {
                        onTaskClick(task)
                    }
                }
                
                taskCheckBox.setOnClickListener { 
                    if (!task.isCompleted) {
                        onCompleteClick(task.id)
                    }
                }
                
                deleteButton.setOnClickListener { 
                    onDeleteClick(task)
                }
            }
        }
        
        private fun getImportanceColor(importance: TaskImportance): Int {
            val context = binding.root.context
            return when (importance) {
                TaskImportance.BAJA -> ContextCompat.getColor(context, R.color.importance_low)
                TaskImportance.MEDIA -> ContextCompat.getColor(context, R.color.importance_medium)
                TaskImportance.ALTA -> ContextCompat.getColor(context, R.color.importance_high)
                TaskImportance.URGENTE -> ContextCompat.getColor(context, R.color.importance_urgent)
            }
        }
        
        private fun getImportanceText(importance: TaskImportance): String {
            return when (importance) {
                TaskImportance.BAJA -> "Baja"
                TaskImportance.MEDIA -> "Media"
                TaskImportance.ALTA -> "Alta"
                TaskImportance.URGENTE -> "Urgente"
            }
        }
    }
    
    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
}
