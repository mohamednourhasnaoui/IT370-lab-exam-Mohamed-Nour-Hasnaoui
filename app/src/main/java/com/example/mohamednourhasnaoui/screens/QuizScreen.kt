package com.example.mohamednourhasnaoui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mohamednourhasnaoui.data.Question
import com.example.mohamednourhasnaoui.viewmodel.QuizViewModel
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onQuizFinished: () -> Unit,
    onBackClick: () -> Unit
) {
    val questions by viewModel.quizQuestions.collectAsState()
    val currentIndex by viewModel.currentQuestionIndex.collectAsState()
    val score by viewModel.score.collectAsState()
    val timerEnabled by viewModel.timerEnabled.collectAsState()

    var timeLeft by remember(currentIndex) {
        mutableIntStateOf(15)
    }

    var selectedAnswer by remember(currentIndex) {
        mutableStateOf<String?>(null)
    }

    var showFeedback by remember(currentIndex) {
        mutableStateOf(false)
    }

    val currentQuestion = questions.getOrNull(currentIndex)

    LaunchedEffect(currentIndex, timerEnabled, showFeedback) {
        if (timerEnabled && !showFeedback) {
            timeLeft = 15

            while (timeLeft > 0 && !showFeedback) {
                delay(1000)
                timeLeft--
            }

            if (timeLeft == 0 && currentQuestion != null && !showFeedback) {
                selectedAnswer = ""
                showFeedback = true
            }
        }
    }

    if (currentQuestion == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF4E1C1)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No questions available for this selection.",
                color = Color(0xFF063B5B),
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF4E1C1))
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Button(
                onClick = onBackClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF063B5B)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = "← Back",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Question ${currentIndex + 1}/${questions.size}",
                    color = Color(0xFF063B5B),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Score: $score",
                    color = Color(0xFFE76F51),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = {
                    if (questions.isNotEmpty()) {
                        (currentIndex + 1).toFloat() / questions.size.toFloat()
                    } else {
                        0f
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = Color(0xFFE76F51),
                trackColor = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (timerEnabled) {
                Text(
                    text = "⏱ Time left: $timeLeft s",
                    color = if (timeLeft <= 5) Color(0xFFC0392B) else Color(0xFF063B5B),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            MonumentImagePlaceholder(currentQuestion)

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Identify this Tunisian heritage site:",
                color = Color(0xFF063B5B),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(14.dp))

            currentQuestion.options.forEach { option ->
                AnswerOptionCard(
                    option = option,
                    enabled = !showFeedback,
                    onClick = {
                        if (!showFeedback) {
                            selectedAnswer = option
                            showFeedback = true
                        }
                    }
                )
            }

            if (showFeedback && selectedAnswer != null) {
                Spacer(modifier = Modifier.height(12.dp))

                AnswerFeedbackCard(
                    question = currentQuestion,
                    selectedAnswer = selectedAnswer!!,
                    isLastQuestion = currentIndex == questions.lastIndex,
                    onContinue = {
                        viewModel.answerQuestion(selectedAnswer!!)

                        if (viewModel.isQuizFinished()) {
                            onQuizFinished()
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.9f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Text(
                        text = "Hint / Key Fact",
                        color = Color(0xFFE76F51),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = currentQuestion.keyFact,
                        color = Color(0xFF5A4632),
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun MonumentImagePlaceholder(
    question: Question
) {
    val context = LocalContext.current

    val imageResourceId = context.resources.getIdentifier(
        question.imageName,
        "drawable",
        context.packageName
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        shape = RoundedCornerShape(26.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        if (imageResourceId != 0) {
            Image(
                painter = painterResource(id = imageResourceId),
                contentDescription = question.monumentName,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF063B5B)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Image not found",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = question.imageName,
                        color = Color(0xFFE9C46A),
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
fun AnswerOptionCard(
    option: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable(enabled = enabled) {
                onClick()
            },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (enabled) Color.White else Color(0xFFEFEFEF)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Text(
            text = option,
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            color = Color(0xFF063B5B),
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun AnswerFeedbackCard(
    question: Question,
    selectedAnswer: String,
    isLastQuestion: Boolean,
    onContinue: () -> Unit
) {
    val isCorrect = selectedAnswer == question.correctAnswer

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCorrect) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isCorrect) "✓ Correct! +10 points" else "✕ Incorrect!",
                color = if (isCorrect) Color(0xFF2E7D32) else Color(0xFFC62828),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            if (!isCorrect) {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Correct answer: ${question.correctAnswer}",
                    color = Color(0xFF063B5B),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = question.keyFact,
                color = Color(0xFF3E2F1C),
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF063B5B)
                )
            ) {
                Text(
                    text = if (isLastQuestion) "View Results" else "Continue",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}