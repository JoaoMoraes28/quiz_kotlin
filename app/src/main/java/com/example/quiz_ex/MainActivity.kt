package com.example.quiz_ex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quiz_ex.screens.MainScreen
import com.example.quiz_ex.screens.ScreenResult
import com.example.quiz_ex.screens.question.QuestionScreen
import com.example.quiz_ex.screens.question.QuestionScreenViewModel
import com.example.quiz_ex.ui.theme.Quiz_ExTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Quiz_ExTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    val questionScreenViewModel = QuestionScreenViewModel()

                    NavHost(
                        navController = navController,
                        startDestination = "main",
                    ) {
                        composable(
                            route = "main"
                        ) {
                            MainScreen(
                                navController = navController,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        composable(
                            route = "quiz"
                        ) {
                            QuestionScreen(
                                navController = navController,
                                modifier = Modifier.padding(innerPadding),
                                questionScreenViewModel = questionScreenViewModel
                            )
                        }
                        composable(
                            route = "result"
                        ) {
                            ScreenResult(
                                navController = navController,
                                modifier = Modifier.padding(innerPadding),
                                questionScreenViewModel = questionScreenViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}