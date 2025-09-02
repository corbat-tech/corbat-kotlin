package com.corbat.kotlin.domain.model

import com.corbat.kotlin.domain.model.vo.Description
import com.corbat.kotlin.domain.model.vo.Id
import com.corbat.kotlin.domain.model.vo.Title

data class Task(
    val id: Id = Id(),
    val title: Title,
    val description: Description,
    val completed: Boolean = false
)
