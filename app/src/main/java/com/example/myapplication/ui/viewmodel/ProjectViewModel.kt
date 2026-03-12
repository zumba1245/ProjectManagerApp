package com.example.myapplication.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.database.AppDatabase
import com.example.myapplication.data.model.Project
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class ProjectViewModel(application: Application) : AndroidViewModel(application) {

    // Inicialización de la base de datos y el DAO
    private val projectDao = AppDatabase.getDatabase(application).projectDao()

    // Estado interno y flujo de datos expuesto a la UI
    private val _projects = MutableStateFlow<List<Project>>(emptyList())
    val projects: StateFlow<List<Project>> get() = _projects

    init {
        // Observa la base de datos automáticamente al iniciar el ViewModel
        viewModelScope.launch {
            projectDao.getAllProjects().collect { list ->
                _projects.value = list
            }
        }
    }

    // Funciones CRUD ejecutadas de forma asíncrona
    fun addProject(project: Project) = viewModelScope.launch {
        projectDao.insertProject(project)
    }

    fun updateProject(project: Project) = viewModelScope.launch {
        projectDao.updateProject(project)
    }

    fun deleteProject(project: Project) = viewModelScope.launch {
        projectDao.deleteProject(project)
    }

    // Consulta específica por ID
    suspend fun getProjectById(id: Int): Project? {
        return projectDao.getProjectById(id)
    }
}