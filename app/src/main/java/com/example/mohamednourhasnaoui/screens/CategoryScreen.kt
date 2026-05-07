package com.example.mohamednourhasnaoui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mohamednourhasnaoui.data.Category
import com.example.mohamednourhasnaoui.data.QuizData
import com.example.mohamednourhasnaoui.viewmodel.QuizViewModel

@Composable
fun CategoryScreen(
    viewModel: QuizViewModel,
    onCategorySelected: (Category) -> Unit,
    onBackClick: () -> Unit
) {
    val progressMap by viewModel.categoryProgress.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4E1C1))
            .padding(20.dp)
    ) {
        Text(
            text = "Choose a Category",
            color = Color(0xFF063B5B),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "The game has 6 heritage categories. Select one to begin.",
            color = Color(0xFF5A4632),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = onBackClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF063B5B)
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "← Back to Menu",
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(QuizData.categories) { category ->
                CategoryCard(
                    category = category,
                    progress = progressMap[category.name] ?: 0,
                    totalQuestions = 15,
                    onClick = { onCategorySelected(category) }
                )
            }
        }
    }
}

@Composable
fun CategoryCard(
    category: Category,
    progress: Int,
    totalQuestions: Int,
    onClick: () -> Unit
) {
    val progressValue = progress.toFloat() / totalQuestions.toFloat()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = when (category.id) {
                        1 -> "🏛"
                        2 -> "🕌"
                        3 -> "⚓"
                        4 -> "🇹🇳"
                        5 -> "🌿"
                        else -> "🏙"
                    },
                    fontSize = 38.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "$progress/$totalQuestions",
                    color = Color(0xFFE76F51),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
            ) {
                Text(
                    text = category.name,
                    color = Color(0xFF063B5B),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = category.description,
                    color = Color(0xFF5A4632),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = category.questionCount,
                    color = Color(0xFFE76F51),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { progressValue },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = Color(0xFFE76F51),
                    trackColor = Color(0xFFEDE0C8)
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = if (progress == totalQuestions) {
                        "Completed"
                    } else {
                        "Progress: $progress of $totalQuestions answered"
                    },
                    color = if (progress == totalQuestions) Color(0xFF2E7D32) else Color(0xFF5A4632),
                    fontSize = 12.sp,
                    fontWeight = if (progress == totalQuestions) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}