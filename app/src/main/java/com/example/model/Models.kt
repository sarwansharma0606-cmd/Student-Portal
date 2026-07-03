package com.example.model

data class Portion(
    val id: String,
    val termName: String,
    val subject: String,
    val chapters: List<String>,
    val lastUpdated: String,
    val progress: Float,
    val category: String = "Exam" // "Unit Test" or "Exam"
)

data class Exam(
    val id: String,
    val title: String,
    val date: String,
    val time: String,
    val subject: String,
    val duration: String,
    val room: String,
    val instructions: List<String>
)

data class UpdateNotice(
    val id: String,
    val title: String,
    val subtitle: String,
    val date: String,
    val time: String,
    val isNew: Boolean,
    val isImportant: Boolean
)
