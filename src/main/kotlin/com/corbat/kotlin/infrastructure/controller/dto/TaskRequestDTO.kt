package com.corbat.kotlin.infrastructure.controller.dto

import com.corbat.kotlin.application.usecase.impl.TaskRequest

data class TaskRequestDTO(
    val title: String,
    val description: String
)
