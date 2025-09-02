package com.corbat.kotlin.domain.model.vo

import java.util.UUID

data class Id(val value: UUID) {
    constructor() : this(UUID.randomUUID())
}