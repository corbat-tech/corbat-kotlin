package com.corbat.kotlin.infrastructure.repository

import com.corbat.kotlin.domain.model.Task
import com.corbat.kotlin.domain.repository.TaskRepository
import org.springframework.stereotype.Repository

@Repository
class TaskRepositoryImpl(
    private val jpaRepository: TaskJpaRepository,
    private val taskMapper: TaskMapper
) : TaskRepository {

    override fun save(task: Task): Task {
        val entity = taskMapper.toEntity(task)
        val saved = jpaRepository.save(entity)
        return taskMapper.toDomain(saved)
    }

    override fun findAll(): List<Task> {
        return jpaRepository.findAll().map { taskMapper.toDomain(it) }
    }
}
