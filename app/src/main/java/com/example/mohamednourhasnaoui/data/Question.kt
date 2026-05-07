package com.example.mohamednourhasnaoui.data
data class Question(
    val id: Int,
    val category: String,
    val monumentName: String,
    val location: String,
    val keyFact: String,
    val difficulty: String,
    val imageName: String,
    val options: List<String>,
    val correctAnswer: String
)
