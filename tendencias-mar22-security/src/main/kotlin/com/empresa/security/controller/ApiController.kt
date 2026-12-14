package com.empresa.security.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class ApiController {

    @GetMapping("/")
    fun index(): Map<String, String> =
        mapOf(
            "users" to "GET /users",
            "userById" to "GET /users/{id}",
            "createUser" to "POST /users",
            "updateUser" to "PUT /users/{id}",
            "deleteUser" to "DELETE /users/{id}"
        )
}
