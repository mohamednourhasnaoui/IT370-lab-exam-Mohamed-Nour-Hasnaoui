package com.example.mohamednourhasnaoui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mohamednourhasnaoui.data.Category
import com.example.mohamednourhasnaoui.data.Question
import com.example.mohamednourhasnaoui.data.QuizData
import com.example.mohamednourhasnaoui.repository.QuizRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.flow.asStateFlow

class QuizViewModel : ViewModel() {
    private val repository = QuizRepository()

    private val _selectedCategory = MutableStateFlow<Category?>(null)
    val selectedCategory: StateFlow<Category?> = _selectedCategory.asStateFlow()

    private val _selectedDifficulty = MutableStateFlow("Easy")
    val selectedDifficulty: StateFlow<String> = _selectedDifficulty.asStateFlow()

    private val _timerEnabled = MutableStateFlow(true)
    val timerEnabled: StateFlow<Boolean> = _timerEnabled.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()

    private val _answeredQuestions = MutableStateFlow(0)
    val answeredQuestions: StateFlow<Int> = _answeredQuestions.asStateFlow()
    private val _categoryProgress = MutableStateFlow<Map<String, Int>>(emptyMap())
    val categoryProgress: StateFlow<Map<String, Int>> = _categoryProgress.asStateFlow()
    private val _quizQuestions = MutableStateFlow<List<Question>>(emptyList())
    val quizQuestions: StateFlow<List<Question>> = _quizQuestions.asStateFlow()

    fun selectCategory(category: Category) {
        _selectedCategory.value = category
    }

    fun selectDifficulty(difficulty: String) {
        _selectedDifficulty.value = difficulty
    }

    fun setTimerEnabled(enabled: Boolean) {
        _timerEnabled.value = enabled
    }

    fun startQuiz() {
        val category = _selectedCategory.value?.name ?: "Roman Heritage"
        val difficulty = _selectedDifficulty.value

        _quizQuestions.value = repository.getQuestionsByCategoryAndDifficulty(
            categoryName = category,
            difficulty = difficulty
        )

        _currentQuestionIndex.value = 0
        _score.value = 0
        _answeredQuestions.value = 0
    }

    fun answerQuestion(selectedAnswer: String) {
        val currentQuestion = _quizQuestions.value.getOrNull(_currentQuestionIndex.value)

        if (currentQuestion != null) {
            if (selectedAnswer == currentQuestion.correctAnswer) {
                _score.value += 10
            }

            _answeredQuestions.value += 1
            val categoryName = currentQuestion.category
            val oldProgress = _categoryProgress.value[categoryName] ?: 0

            _categoryProgress.value = _categoryProgress.value.toMutableMap().apply {
                put(categoryName, (oldProgress + 1).coerceAtMost(15))
            }

            if (_currentQuestionIndex.value < _quizQuestions.value.lastIndex) {
                _currentQuestionIndex.value += 1
            }
        }
    }

    fun isQuizFinished(): Boolean {
        return _answeredQuestions.value >= _quizQuestions.value.size &&
                _quizQuestions.value.isNotEmpty()
    }

    fun getPercentage(): Int {
        val total = _quizQuestions.value.size
        if (total == 0) return 0

        val maxScore = total * 10
        return ((_score.value.toDouble() / maxScore) * 100).toInt()
    }

    fun getPerformanceMessage(): String {
        val percentage = getPercentage()

        return when {
            percentage >= 80 -> "Excellent! You are a Tunisia heritage expert!"
            percentage >= 50 -> "Good job! You know many Tunisian heritage sites."
            else -> "Keep learning! Tunisia has a rich history to discover."
        }
    }
}