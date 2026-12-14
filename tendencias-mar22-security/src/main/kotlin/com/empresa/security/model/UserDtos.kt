package com.empresa.security.model

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class UserRequest(
    @field:NotBlank
    @field:Size(max = 100)
    val username: String,
    @field:NotBlank
    @field:Email
    @field:Size(max = 150)
    val email: String,
    @field:NotBlank
    val passwordHash: String,
    val isActive: Boolean = true
)

data class UserResponse(
    val id: Long,
    val username: String,
    val email: String,
    val isActive: Boolean
)

fun User.toResponse(): UserResponse =
    UserResponse(
        id = checkNotNull(id),
        username = username,
        email = email,
        isActive = isActive
    )
