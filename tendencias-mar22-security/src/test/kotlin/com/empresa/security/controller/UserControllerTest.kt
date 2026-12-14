package com.empresa.security.controller

import com.empresa.security.model.User
import com.empresa.security.model.UserRequest
import com.empresa.security.service.UserService
import org.hamcrest.Matchers.endsWith
import org.junit.jupiter.api.Test
import org.mockito.BDDMockito.given
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType.APPLICATION_JSON
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.header
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@WebMvcTest(UserController::class, ApiController::class)
class UserControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var userService: UserService

    @Test
    fun `GET root lists available API endpoints`() {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.users").value("GET /users"))
            .andExpect(jsonPath("$.createUser").value("POST /users"))
    }

    @Test
    fun `GET users lists users without exposing password hashes`() {
        given(userService.list()).willReturn(listOf(user(1)))

        mockMvc.perform(get("/users"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].username").value("user1"))
            .andExpect(jsonPath("$[0].passwordHash").doesNotExist())
    }

    @Test
    fun `GET user returns not found for an unknown id`() {
        given(userService.get(404)).willReturn(null)

        mockMvc.perform(get("/users/404"))
            .andExpect(status().isNotFound)
    }

    @Test
    fun `GET user returns a user without exposing password hashes`() {
        given(userService.get(1)).willReturn(user(1))

        mockMvc.perform(get("/users/1"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.username").value("user1"))
            .andExpect(jsonPath("$.passwordHash").doesNotExist())
    }

    @Test
    fun `POST users creates a user and returns its location`() {
        given(userService.create(any<UserRequest>())).willReturn(user(2))

        mockMvc.perform(
            post("/users")
                .contentType(APPLICATION_JSON)
                .content(
                    """{"username":"user2","email":"user2@example.com","passwordHash":"hash","isActive":true}"""
                )
        )
            .andExpect(status().isCreated)
            .andExpect(header().string("Location", endsWith("/users/2")))
            .andExpect(jsonPath("$.id").value(2))
            .andExpect(jsonPath("$.passwordHash").doesNotExist())
    }

    @Test
    fun `PUT users updates an existing user`() {
        given(userService.update(eq(1L), any<UserRequest>()))
            .willReturn(user(1).apply { username = "updated" })

        mockMvc.perform(
            put("/users/1")
                .contentType(APPLICATION_JSON)
                .content(
                    """{"username":"updated","email":"updated@example.com","passwordHash":"new-hash","isActive":false}"""
                )
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.username").value("updated"))
    }

    @Test
    fun `DELETE users removes an existing user`() {
        given(userService.delete(1)).willReturn(true)

        mockMvc.perform(delete("/users/1"))
            .andExpect(status().isNoContent)
            .andExpect(content().string(""))
    }

    private fun user(id: Long): User =
        User().apply {
            this.id = id
            username = "user$id"
            email = "user$id@example.com"
            passwordHash = "stored-hash"
        }
}
