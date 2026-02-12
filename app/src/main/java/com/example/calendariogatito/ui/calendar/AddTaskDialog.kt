package com.example.calendariogatito.ui.calendar

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.ViewModelProvider
import com.example.calendariogatito.R
import com.example.calendariogatito.databinding.DialogAddTaskBinding
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.model.Task
import com.example.calendariogatito.model.TaskImportance
import com.example.calendariogatito.repository.AppRepository
import com.example.calendariogatito.notifications.NotificationScheduler
import java.text.SimpleDateFormat
import java.util.*

class AddTaskDialog : DialogFragment() {
    
    private var _binding: DialogAddTaskBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: CalendarViewModel
    private var selectedDate: Calendar = Calendar.getInstance()
    private var editingTask: Task? = null
    
    companion object {
        private const val ARG_TASK = "task"
        
        fun newInstance(task: Task): AddTaskDialog {
            val fragment = AddTaskDialog()
            val args = Bundle()
            args.putSerializable(ARG_TASK, task as java.io.Serializable)
            fragment.arguments = args
            return fragment
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.Theme_CalendarioGatito)
        
        arguments?.let {
            @Suppress("DEPRECATION")
            editingTask = it.getSerializable(ARG_TASK) as? Task
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddTaskBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViewModel()
        setupViews()
        setupListeners()
        
        editingTask?.let { task ->
            populateTaskData(task)
        }
    }
    
    private fun setupViewModel() {
        val database = AppDatabase.getDatabase(requireContext())
        val repository = AppRepository(database)
        val notificationScheduler = NotificationScheduler(requireContext())
        val factory = CalendarViewModelFactory(repository, notificationScheduler)
        viewModel = ViewModelProvider(requireActivity(), factory)[CalendarViewModel::class.java]
    }
    
    private fun setupViews() {
        val title = if (editingTask != null) "Editar Tarea" else "Nueva Tarea"
        binding.dialogTitleTextView.text = title
        
        updateDateButton()
        updateTimeButton()
    }
    
    private fun setupListeners() {
        binding.dateButton.setOnClickListener {
            showDatePicker()
        }
        
        binding.timeButton.setOnClickListener {
            showTimePicker()
        }
        
        binding.saveButton.setOnClickListener {
            saveTask()
        }
        
        binding.cancelButton.setOnClickListener {
            dismiss()
        }
    }
    
    private fun showDatePicker() {
        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                selectedDate.set(Calendar.YEAR, year)
                selectedDate.set(Calendar.MONTH, month)
                selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                updateDateButton()
            },
            selectedDate.get(Calendar.YEAR),
            selectedDate.get(Calendar.MONTH),
            selectedDate.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.datePicker.minDate = System.currentTimeMillis()
        datePickerDialog.show()
    }
    
    private fun showTimePicker() {
        TimePickerDialog(
            requireContext(),
            { _, hourOfDay, minute ->
                selectedDate.set(Calendar.HOUR_OF_DAY, hourOfDay)
                selectedDate.set(Calendar.MINUTE, minute)
                updateTimeButton()
            },
            selectedDate.get(Calendar.HOUR_OF_DAY),
            selectedDate.get(Calendar.MINUTE),
            false
        ).show()
    }
    
    private fun updateDateButton() {
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        binding.dateButton.text = dateFormat.format(selectedDate.time)
    }
    
    private fun updateTimeButton() {
        val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
        binding.timeButton.text = timeFormat.format(selectedDate.time)
    }
    
    private fun saveTask() {
        val title = binding.titleEditText.text.toString().trim()
        val description = binding.descriptionEditText.text.toString().trim()
        
        if (title.isEmpty()) {
            Toast.makeText(requireContext(), "El título es obligatorio", Toast.LENGTH_SHORT).show()
            return
        }
        
        val importance = when (binding.importanceRadioGroup.checkedRadioButtonId) {
            R.id.radioLow -> TaskImportance.BAJA
            R.id.radioMedium -> TaskImportance.MEDIA
            R.id.radioHigh -> TaskImportance.ALTA
            R.id.radioUrgent -> TaskImportance.URGENTE
            else -> TaskImportance.MEDIA
        }
        
        if (editingTask != null) {
            // Actualizar tarea existente
            val updatedTask = editingTask!!.copy(
                title = title,
                description = description,
                date = selectedDate.timeInMillis,
                importance = importance
            )
            viewModel.updateTask(updatedTask)
            Toast.makeText(requireContext(), "Tarea actualizada", Toast.LENGTH_SHORT).show()
        } else {
            // Crear nueva tarea
            viewModel.addTask(
                title = title,
                description = description,
                date = selectedDate.timeInMillis,
                importance = importance
            )
            Toast.makeText(requireContext(), "Tarea creada 🎉", Toast.LENGTH_SHORT).show()
        }
        
        dismiss()
    }
    
    private fun populateTaskData(task: Task) {
        binding.titleEditText.setText(task.title)
        binding.descriptionEditText.setText(task.description)
        
        selectedDate.timeInMillis = task.date
        updateDateButton()
        updateTimeButton()
        
        when (task.importance) {
            TaskImportance.BAJA -> binding.radioLow.isChecked = true
            TaskImportance.MEDIA -> binding.radioMedium.isChecked = true
            TaskImportance.ALTA -> binding.radioHigh.isChecked = true
            TaskImportance.URGENTE -> binding.radioUrgent.isChecked = true
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    
    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
}
