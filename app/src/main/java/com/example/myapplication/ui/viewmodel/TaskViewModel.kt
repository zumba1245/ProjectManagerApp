package com.example.myapplication.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.database.AppDatabase
import com.example.myapplication.data.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    // Inicialización del DAO a través de la base de datos
    private val taskDao = AppDatabase.getDatabase(application).taskDao()

    // Estado reactivo para la lista de tareas
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> get() = _tasks

    /**
     * Carga las tareas filtradas por el ID del proyecto.
     * Al usar collect, la UI se actualizará automáticamente ante cualquier cambio.
     */
    fun loadTasksByProject(projectId: Int) = viewModelScope.launch {
        taskDao.getTasksByProject(projectId).collect { list ->
            _tasks.value = list
        }
    }

    // Operaciones CRUD básicas ejecutadas en hilos secundarios

    fun addTask(task: Task) = viewModelScope.launch {
        taskDao.insertTask(task)
    }

    fun updateTask(task: Task) = viewModelScope.launch {
        taskDao.updateTask(task)
    }

    fun deleteTask(task: Task) = viewModelScope.launch {
        taskDao.deleteTask(task)
    }
}