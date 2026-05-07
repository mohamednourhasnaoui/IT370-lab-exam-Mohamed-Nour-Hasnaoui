package com.example.mohamednourhasnaoui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.example.mohamednourhasnaoui.viewmodel.QuizViewModel

@Composable
fun DifficultyScreen(
    viewModel: QuizViewModel,
    onStartQuiz: () -> Unit,
    onBackClick: () -> Unit
) {
    val selectedDifficulty by viewModel.selectedDifficulty.collectAsState()
    val timerEnabled by viewModel.timerEnabled.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4E1C1))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Difficulty & Settings",
            color = Color(0xFF063B5B),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Selected category: ${selectedCategory?.name ?: "Roman Heritage"}",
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
                text = "← Back to Categories",
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Difficulty Levels",
            color = Color(0xFF063B5B),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        DifficultyCard(
            title = "Easy",
            description = "Tourist sites and famous monuments.",
            selected = selectedDifficulty == "Easy",
            onClick = { viewModel.selectDifficulty("Easy") }
        )

        DifficultyCard(
            title = "Medium",
            description = "Historical places with more details.",
            selected = selectedDifficulty == "Medium",
            onClick = { viewModel.selectDifficulty("Medium") }
        )

        DifficultyCard(
            title = "Hard",
            description = "Archaeology and advanced heritage knowledge.",
            selected = selectedDifficulty == "Hard",
            onClick = { viewModel.selectDifficulty("Hard") }
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Timer",
                        color = Color(0xFF063B5B),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Optional 15 seconds per question",
                        color = Color(0xFF5A4632),
                        fontSize = 14.sp
                    )
                }

                Switch(
                    checked = timerEnabled,
                    onCheckedChange = { viewModel.setTimerEnabled(it) },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = Color(0xFFE76F51)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.startQuiz()
                onStartQuiz()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE76F51)
            )
        ) {
            Text(
                text = "Start Quiz",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DifficultyCard(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) Color(0xFF063B5B) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = title,
                color = if (selected) Color.White else Color(0xFF063B5B),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                color = if (selected) Color(0xFFFFF3D6) else Color(0xFF5A4632),
                fontSize = 14.sp
            )
        }
    }
}