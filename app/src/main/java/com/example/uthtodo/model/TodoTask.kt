package com.example.uthtodo.model

data class TodoTask(
    val id: Int,
    val title: String,
    val group: String, // "Học tập" hoặc "Cuộc sống"
    val time: String,
    val dueText: String = "Hôm nay",
    val priority: String = "Vừa",
    val note: String = "",
    val isDone: Boolean = false
)