package com.corbat.kotlin.application.usecase

import com.corbat.kotlin.application.usecase.impl.TaskRequest
import com.corbat.kotlin.application.usecase.impl.TaskResponse

interface CreateTaskUseCase {
    operator fun invoke(taskRequest: TaskRequest): TaskResponse
}
