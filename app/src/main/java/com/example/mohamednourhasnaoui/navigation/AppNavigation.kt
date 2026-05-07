package com.example.mohamednourhasnaoui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mohamednourhasnaoui.screens.CategoryScreen
import com.example.mohamednourhasnaoui.screens.DifficultyScreen
import com.example.mohamednourhasnaoui.screens.MainMenuScreen
import com.example.mohamednourhasnaoui.screens.QuizScreen
import com.example.mohamednourhasnaoui.screens.ResultScreen
import com.example.mohamednourhasnaoui.screens.SplashScreen
import com.example.mohamednourhasnaoui.viewmodel.QuizViewModel

object Routes {
    const val SPLASH = "splash"
    const val MAIN_MENU = "main_menu"
    const val CATEGORY = "category"
    const val DIFFICULTY = "difficulty"
    const val QUIZ = "quiz"
    const val RESULT = "result"
}

@Composable
fun AppNavigation(
    navController: NavHostController
) {
    val quizViewModel: QuizViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Routes.MAIN_MENU) {
                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.MAIN_MENU) {
            MainMenuScreen(
                onStartClick = {
                    navController.navigate(Routes.CATEGORY)
                }
            )
        }

        composable(Routes.CATEGORY) {
            CategoryScreen(
                viewModel = quizViewModel,
                onCategorySelected = { category ->
                    quizViewModel.selectCategory(category)
                    navController.navigate(Routes.DIFFICULTY)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.DIFFICULTY) {
            DifficultyScreen(
                viewModel = quizViewModel,
                onStartQuiz = {
                    quizViewModel.startQuiz()
                    navController.navigate(Routes.QUIZ)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.QUIZ) {
            QuizScreen(
                viewModel = quizViewModel,
                onQuizFinished = {
                    navController.navigate(Routes.RESULT) {
                        popUpTo(Routes.QUIZ) {
                            inclusive = true
                        }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.RESULT) {
            ResultScreen(
                viewModel = quizViewModel,
                onPlayAgain = {
                    navController.navigate(Routes.CATEGORY) {
                        popUpTo(Routes.MAIN_MENU) {
                            inclusive = false
                        }
                    }
                },
                onBackToMenu = {
                    navController.navigate(Routes.MAIN_MENU) {
                        popUpTo(Routes.MAIN_MENU) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}