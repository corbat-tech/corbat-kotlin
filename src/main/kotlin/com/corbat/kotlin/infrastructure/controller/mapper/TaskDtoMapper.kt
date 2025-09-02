package com.corbat.kotlin.infrastructure.controller.mapper

import com.corbat.kotlin.application.usecase.impl.TaskRequest
import com.corbat.kotlin.application.usecase.impl.TaskResponse
import com.corbat.kotlin.infrastructure.controller.dto.TaskRequestDTO
import com.corbat.kotlin.infrastructure.controller.dto.TaskResponseDTO

fun TaskRequestDTO.toModel() =
    TaskRequest(title, description)

fun TaskResponse.toDto() =
    TaskResponseDTO(id, title, description, completed)
