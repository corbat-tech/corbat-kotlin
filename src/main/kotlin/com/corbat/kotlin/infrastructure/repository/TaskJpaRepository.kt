package com.corbat.kotlin.infrastructure.repository

import com.corbat.kotlin.infrastructure.repository.entity.TaskEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface TaskJpaRepository : JpaRepository<TaskEntity, UUID>
