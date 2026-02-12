package com.example.calendariogatito.ui.calendar

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.calendariogatito.databinding.ActivityMainBinding
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.repository.AppRepository
import com.example.calendariogatito.notifications.NotificationScheduler
import com.example.calendariogatito.ui.store.StoreActivity
import kotlinx.coroutines.launch
import java.util.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: CalendarViewModel
    private lateinit var taskAdapter: TaskAdapter
    
    // Request permission launcher
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            Toast.makeText(this, "Notificaciones habilitadas ✓", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Necesitas habilitar notificaciones para recordatorios", Toast.LENGTH_LONG).show()
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        requestNotificationPermission()
        setupViewModel()
        setupRecyclerView()
        setupListeners()
        observeData()
    }
    
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> {
                    // Permission already granted
                }
                else -> {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        }
    }
    
    private fun setupViewModel() {
        val database = AppDatabase.getDatabase(this)
        val repository = AppRepository(database)
        val notificationScheduler = NotificationScheduler(this)
        val factory = CalendarViewModelFactory(repository, notificationScheduler)
        viewModel = ViewModelProvider(this, factory)[CalendarViewModel::class.java]
    }
    
    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onTaskClick = { task -> 
                showEditTaskDialog(task)
            },
            onCompleteClick = { taskId ->
                viewModel.completeTask(taskId)
                Toast.makeText(this, "¡Tarea completada! 🎉", Toast.LENGTH_SHORT).show()
            },
            onDeleteClick = { task ->
                viewModel.deleteTask(task)
                Toast.makeText(this, "Tarea eliminada", Toast.LENGTH_SHORT).show()
            }
        )
        
        binding.tasksRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = taskAdapter
        }
    }
    
    private fun setupListeners() {
        binding.addTaskButton.setOnClickListener {
            showAddTaskDialog()
        }
        
        binding.storeButton.setOnClickListener {
            startActivity(Intent(this, StoreActivity::class.java))
        }
        
        binding.calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            viewModel.selectDate(calendar)
        }
    }
    
    private fun observeData() {
        lifecycleScope.launch {
            viewModel.tasks.collect { tasks ->
                taskAdapter.submitList(tasks)
                binding.emptyTextView.visibility = 
                    if (tasks.isEmpty()) View.VISIBLE else View.GONE
            }
        }
        
        lifecycleScope.launch {
            viewModel.catCustomization.collect { cat ->
                cat?.let {
                    binding.pointsTextView.text = it.points.toString()
                    // Aquí puedes actualizar la imagen del gatito según personalización
                    // binding.catImageView.setImageResource(getCatImageResource(it.selectedSkin))
                }
            }
        }
    }
    
    private fun showAddTaskDialog() {
        val dialog = AddTaskDialog()
        dialog.show(supportFragmentManager, "AddTaskDialog")
    }
    
    private fun showEditTaskDialog(task: com.example.calendariogatito.model.Task) {
        val dialog = AddTaskDialog.newInstance(task)
        dialog.show(supportFragmentManager, "EditTaskDialog")
    }
}
