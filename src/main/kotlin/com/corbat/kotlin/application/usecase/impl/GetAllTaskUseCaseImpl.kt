package com.corbat.kotlin.application.usecase.impl

import com.corbat.kotlin.application.usecase.GetAllTasksUseCase
import com.corbat.kotlin.domain.model.Task
import com.corbat.kotlin.domain.repository.TaskRepository
import org.springframework.stereotype.Service

@Service
class GetAllTasksUseCaseImpl(private val taskRepository: TaskRepository) : GetAllTasksUseCase {
    override fun invoke(): List<Task> = taskRepository.findAll()
}
