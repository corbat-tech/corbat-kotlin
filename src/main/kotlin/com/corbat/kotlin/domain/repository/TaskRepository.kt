package com.corbat.kotlin.domain.repository

import com.corbat.kotlin.domain.model.Task

interface TaskRepository {
    fun save(task: Task): Task
    fun findAll(): List<Task>
}