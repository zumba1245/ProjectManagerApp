package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.data.model.Project
import com.example.myapplication.ui.viewmodel.ProjectViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditProjectScreen(
    navController: NavController,
    viewModel: ProjectViewModel,
    projectId: Int? = null
) {
    val isEditing = projectId != null
    val scope = rememberCoroutineScope()

    // Estados de los campos del formulario
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isActive by remember { mutableStateOf(true) }

    // Efecto para cargar datos si se está editando un proyecto existente
    LaunchedEffect(projectId) {
        if (isEditing) {
            projectId?.let { id ->
                val project = viewModel.getProjectById(id)
                project?.let { p ->
                    name = p.name
                    description = p.description
                    isActive = p.isActive
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = if (isEditing) "Editar Proyecto" else "Agregar Proyecto")
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(text = "Nombre del Proyecto") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text(text = "Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Activo")
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = isActive,
                    onCheckedChange = { isActive = it }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (name.isBlank() || description.isBlank()) {
                        return@Button
                    }

                    val project = Project(
                        id = projectId ?: 0,
                        name = name,
                        description = description,
                        startDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
                        isActive = isActive
                    )

                    scope.launch {
                        if (isEditing) {
                            viewModel.updateProject(project)
                        } else {
                            viewModel.addProject(project)
                        }
                        navController.popBackStack()
                    }
                }
            ) {
                Text(text = if (isEditing) "Guardar Cambios" else "Agregar Proyecto")
            }
        }
    }
}