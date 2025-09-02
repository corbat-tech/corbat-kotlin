package com.corbat.kotlin.application.usecase

import com.corbat.kotlin.domain.model.Task

interface GetAllTasksUseCase {
    operator fun invoke(): List<Task>
}