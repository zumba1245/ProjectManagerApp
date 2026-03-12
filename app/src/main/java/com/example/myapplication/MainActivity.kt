package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.ui.screens.AddEditProjectScreen
import com.example.myapplication.ui.screens.ProjectListScreen
import com.example.myapplication.ui.screens.TaskListScreen
import com.example.myapplication.ui.viewmodel.ProjectViewModel
import com.example.myapplication.ui.viewmodel.TaskViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inicializamos los ViewModels para gestionar Proyectos y Tareas (Arquitectura MVVM)
        val projectViewModel = ProjectViewModel(application)
        val taskViewModel = TaskViewModel(application)

        setContent {
            MyApplicationTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "project_list"
                    ) {

                        // --- 1. PANTALLA PRINCIPAL: LISTA DE PROYECTOS ---
                        composable(route = "project_list") {
                            ProjectListScreen(
                                viewModel = projectViewModel,
                                onAddProject = {
                                    navController.navigate("add_edit_project")
                                },
                                onProjectClick = { id ->
                                    navController.navigate("project_tasks/$id")
                                },
                                // Esta línea conecta el botón de editar (lápiz) con el formulario
                                onEditProject = { id ->
                                    navController.navigate("add_edit_project/$id")
                                }
                            )
                        }

                        // --- 2. PANTALLA: FORMULARIO PARA AGREGAR PROYECTO ---
                        composable(route = "add_edit_project") {
                            AddEditProjectScreen(
                                navController = navController,
                                viewModel = projectViewModel
                            )
                        }

                        // --- 3. PANTALLA: FORMULARIO PARA EDITAR PROYECTO (CRUD - Update) ---
                        composable(
                            route = "add_edit_project/{projectId}",
                            arguments = listOf(
                                navArgument("projectId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val projectId = backStackEntry.arguments?.getInt("projectId")
                            AddEditProjectScreen(
                                navController = navController,
                                viewModel = projectViewModel,
                                projectId = projectId
                            )
                        }

                        // --- 4. PANTALLA: LISTA DE TAREAS (Entidad Relacionada) ---
                        composable(
                            route = "project_tasks/{projectId}",
                            arguments = listOf(
                                navArgument("projectId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0
                            TaskListScreen(
                                projectId = projectId,
                                viewModel = taskViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}