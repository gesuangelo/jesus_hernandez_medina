package com.tvrep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tvrep.app.ui.screens.DiagnosticScreen
import com.tvrep.app.ui.screens.HomeScreen
import com.tvrep.app.ui.screens.ResultScreen
import com.tvrep.app.ui.theme.TVREPTheme
import com.tvrep.app.ui.viewmodel.DiagnosticViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: DiagnosticViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            TVREPTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "home"
                    ) {
                        composable("home") {
                            HomeScreen(
                                viewModel = viewModel,
                                onNavigateToDiagnostic = {
                                    navController.navigate("diagnostic")
                                }
                            )
                        }
                        
                        composable("diagnostic") {
                            DiagnosticScreen(
                                viewModel = viewModel,
                                onNavigateBackToHome = {
                                    navController.navigate("home") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                },
                                onNavigateToResult = {
                                    navController.navigate("result")
                                }
                            )
                        }

                        composable("result") {
                            ResultScreen(
                                viewModel = viewModel,
                                onNavigateBackToHome = {
                                    navController.navigate("home") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
