package com.corbat.kotlin.infrastructure.controller.dto

import java.util.*

data class TaskResponseDTO(
    val id: String,
    val title: String,
    val description: String,
    val completed: Boolean
)
