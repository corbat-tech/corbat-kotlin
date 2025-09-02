package com.corbat.kotlin.infrastructure.controller

import com.corbat.kotlin.application.usecase.CreateTaskUseCase
import com.corbat.kotlin.application.usecase.GetAllTasksUseCase
import com.corbat.kotlin.infrastructure.controller.dto.TaskRequestDTO
import com.corbat.kotlin.infrastructure.controller.dto.TaskResponseDTO
import com.corbat.kotlin.infrastructure.controller.mapper.toDto
import com.corbat.kotlin.infrastructure.controller.mapper.toModel
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tasks")
class TaskController(
    private val createTaskUseCase: CreateTaskUseCase,
    private val getAllTasksUseCase: GetAllTasksUseCase,
) {

    @PostMapping
    fun createTask(@RequestBody dto: TaskRequestDTO): ResponseEntity<TaskResponseDTO> {
        val task = createTaskUseCase(dto.toModel())
        return ResponseEntity.status(HttpStatus.CREATED).body(task.toDto())
    }

    @GetMapping
    fun getAllTasks(): ResponseEntity<List<TaskResponseDTO>> {
        val tasks = getAllTasksUseCase()
        val responses = tasks.map { taskMapper.toResponse(it) }
        return ResponseEntity.ok(responses)
    }
}
