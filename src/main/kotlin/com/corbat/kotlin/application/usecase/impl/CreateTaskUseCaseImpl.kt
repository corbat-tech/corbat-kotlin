package com.corbat.kotlin.application.usecase.impl

import com.corbat.kotlin.application.usecase.CreateTaskUseCase
import com.corbat.kotlin.domain.model.Task
import com.corbat.kotlin.domain.model.vo.Description
import com.corbat.kotlin.domain.model.vo.Title
import com.corbat.kotlin.domain.repository.TaskRepository
import org.springframework.stereotype.Service

@Service
class CreateTaskUseCaseImpl(
    private val taskRepository: TaskRepository
) : CreateTaskUseCase {

    override fun invoke(taskRequest: TaskRequest): TaskResponse {
        val task = Task(title = Title(taskRequest.title), description = Description(taskRequest.description))
        try {
        val savedTask = taskRepository.save(task)
            return TaskResponse.Success
        } catch (e: Exception) {
            return TaskResponse.Failure
        }

    }

    private fun Task.toResponse() = TaskResponse.Success


}

data class TaskRequest(val title: String, val description: String)

sealed class TaskResponse() {
    object Success: TaskResponse()
    object Failure: TaskResponse()
}
