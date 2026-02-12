# Guía de Implementación - Código Adicional Necesario

## Componentes que necesitas implementar

### 1. MainActivity.kt

```kotlin
package com.example.calendariogatito.ui.calendar

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.calendariogatito.databinding.ActivityMainBinding
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.repository.AppRepository
import com.example.calendariogatito.notifications.NotificationScheduler
import com.example.calendariogatito.ui.store.StoreActivity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: CalendarViewModel
    private lateinit var taskAdapter: TaskAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupViewModel()
        setupRecyclerView()
        setupListeners()
        observeData()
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
                // Mostrar diálogo para editar
            },
            onCompleteClick = { taskId ->
                viewModel.completeTask(taskId)
            },
            onDeleteClick = { task ->
                viewModel.deleteTask(task)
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
                    // Actualizar imagen del gatito según personalización
                }
            }
        }
    }
    
    private fun showAddTaskDialog() {
        // Implementar diálogo para agregar tarea
        // Usar AddTaskDialogFragment o AlertDialog con layout personalizado
    }
}
```

### 2. TaskAdapter.kt (RecyclerView Adapter)

```kotlin
package com.example.calendariogatito.ui.calendar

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
                taskTitleTextView.text = task.title
                taskDescriptionTextView.text = task.description
                taskCheckBox.isChecked = task.isCompleted
                
                // Formatear hora
                val dateFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
                taskTimeTextView.text = dateFormat.format(Date(task.date))
                
                // Configurar importancia
                val importanceColor = getImportanceColor(task.importance)
                importanceIndicator.setBackgroundColor(importanceColor)
                importanceTagTextView.apply {
                    text = task.importance.name
                    setBackgroundColor(importanceColor)
                }
                
                // Listeners
                root.setOnClickListener { onTaskClick(task) }
                taskCheckBox.setOnClickListener { onCompleteClick(task.id) }
                deleteButton.setOnClickListener { onDeleteClick(task) }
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
```

### 3. StoreActivity.kt

```kotlin
package com.example.calendariogatito.ui.store

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.calendariogatito.databinding.ActivityStoreBinding
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.repository.AppRepository
import com.example.calendariogatito.model.ItemType
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class StoreActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityStoreBinding
    private lateinit var viewModel: StoreViewModel
    private lateinit var storeAdapter: StoreAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStoreBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupViewModel()
        setupToolbar()
        setupRecyclerView()
        setupTabs()
        observeData()
    }
    
    private fun setupViewModel() {
        val database = AppDatabase.getDatabase(this)
        val repository = AppRepository(database)
        val factory = StoreViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[StoreViewModel::class.java]
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        storeAdapter = StoreAdapter(
            onItemClick = { item ->
                if (viewModel.isItemUnlocked(item.id, item.type.name)) {
                    viewModel.equipItem(item.id, item.type.name)
                } else {
                    viewModel.purchaseItem(item)
                }
            }
        )
        
        binding.itemsRecyclerView.apply {
            layoutManager = GridLayoutManager(this@StoreActivity, 2)
            adapter = storeAdapter
        }
    }
    
    private fun setupTabs() {
        binding.categoryTabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> storeAdapter.submitList(viewModel.skins)
                    1 -> storeAdapter.submitList(viewModel.hats)
                    2 -> storeAdapter.submitList(viewModel.accessories)
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
        
        // Mostrar pieles por defecto
        storeAdapter.submitList(viewModel.skins)
    }
    
    private fun observeData() {
        lifecycleScope.launch {
            viewModel.catCustomization.collect { cat ->
                cat?.let {
                    binding.pointsTextView.text = it.points.toString()
                    updateCatPreview(it)
                }
            }
        }
        
        lifecycleScope.launch {
            viewModel.purchaseResult.collect { result ->
                result?.let {
                    when (it) {
                        is PurchaseResult.Success -> {
                            Snackbar.make(
                                binding.root,
                                "¡${it.item.name} desbloqueado! 🎉",
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                        is PurchaseResult.InsufficientPoints -> {
                            Snackbar.make(
                                binding.root,
                                "No tienes suficientes puntos 😿",
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                    }
                    viewModel.clearPurchaseResult()
                }
            }
        }
    }
    
    private fun updateCatPreview(cat: CatCustomization) {
        // Actualizar las imágenes del gatito según la personalización
        // binding.catSkinImageView.setImageResource(...)
        // etc.
    }
}
```

## Recursos Gráficos Básicos

Para empezar rápidamente, puedes usar iconos de Material Icons:
- https://fonts.google.com/icons

Para las imágenes del gatito, puedes:
1. Usar placeholder temporales
2. Crear sprites simples en GIMP/Photoshop
3. Usar servicios como Freepik o Flaticon para iconos de gatos
4. Contratar a un diseñador para sprites profesionales

## Próximos Pasos

1. Implementar las Activities y Adapters mostrados arriba
2. Crear los drawables básicos (puedes usar formas simples XML para empezar)
3. Probar la funcionalidad básica
4. Agregar las imágenes del gatito
5. Pulir animaciones y transiciones

¡Buena suerte con tu app! 🐱
