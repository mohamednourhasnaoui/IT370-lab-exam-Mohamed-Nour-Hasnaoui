package com.example.mohamednourhasnaoui.repository

import com.example.mohamednourhasnaoui.data.Category
import com.example.mohamednourhasnaoui.data.Question
import com.example.mohamednourhasnaoui.data.QuizData

class QuizRepository {

    fun getCategories(): List<Category> {
        return QuizData.categories
    }

    fun getQuestionsByCategoryAndDifficulty(
        categoryName: String,
        difficulty: String
    ): List<Question> {
        val filteredQuestions = QuizData.questions.filter {
            it.category == categoryName && it.difficulty == difficulty
        }

        return if (filteredQuestions.isNotEmpty()) {
            filteredQuestions
        } else {
            QuizData.questions.filter {
                it.category == categoryName
            }
        }
    }
}