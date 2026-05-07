package com.example.mohamednourhasnaoui


import com.example.mohamednourhasnaoui.data.QuizData
import com.example.mohamednourhasnaoui.viewmodel.QuizViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizViewModelTest {

    @Test
    fun selectingCategoryAndStartingQuizLoadsQuestions() {
        val viewModel = QuizViewModel()

        val category = QuizData.categories.first {
            it.name == "Roman Heritage"
        }

        viewModel.selectCategory(category)
        viewModel.selectDifficulty("Easy")
        viewModel.startQuiz()

        assertTrue(viewModel.quizQuestions.value.isNotEmpty())
        assertEquals("Roman Heritage", viewModel.quizQuestions.value.first().category)
    }

    @Test
    fun correctAnswerIncreasesScoreByTen() {
        val viewModel = QuizViewModel()

        val category = QuizData.categories.first {
            it.name == "Roman Heritage"
        }

        viewModel.selectCategory(category)
        viewModel.selectDifficulty("Easy")
        viewModel.startQuiz()

        val correctAnswer = viewModel.quizQuestions.value.first().correctAnswer

        viewModel.answerQuestion(correctAnswer)

        assertEquals(10, viewModel.score.value)
    }

    @Test
    fun wrongAnswerDoesNotIncreaseScore() {
        val viewModel = QuizViewModel()

        val category = QuizData.categories.first {
            it.name == "Roman Heritage"
        }

        viewModel.selectCategory(category)
        viewModel.selectDifficulty("Easy")
        viewModel.startQuiz()

        viewModel.answerQuestion("Wrong Answer")

        assertEquals(0, viewModel.score.value)
    }

    @Test
    fun percentageIsCalculatedCorrectly() {
        val viewModel = QuizViewModel()

        val category = QuizData.categories.first {
            it.name == "Roman Heritage"
        }

        viewModel.selectCategory(category)
        viewModel.selectDifficulty("Easy")
        viewModel.startQuiz()

        val correctAnswer = viewModel.quizQuestions.value.first().correctAnswer

        viewModel.answerQuestion(correctAnswer)

        assertEquals(100, viewModel.getPercentage())
    }
}