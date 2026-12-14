package com.empresa.security.service

import com.empresa.security.model.User
import com.empresa.security.model.UserRequest
import com.empresa.security.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(private val userRepository: UserRepository) {

    @Transactional(readOnly = true)
    fun list(): List<User> = userRepository.findAll()

    @Transactional(readOnly = true)
    fun get(id: Long): User? = userRepository.findById(id).orElse(null)

    @Transactional
    fun create(request: UserRequest): User =
        userRepository.save(
            User().apply {
                username = request.username
                email = request.email
                passwordHash = request.passwordHash
                isActive = request.isActive
            }
        )

    @Transactional
    fun update(id: Long, request: UserRequest): User? {
        val user = userRepository.findById(id).orElse(null) ?: return null
        user.username = request.username
        user.email = request.email
        user.passwordHash = request.passwordHash
        user.isActive = request.isActive
        return userRepository.save(user)
    }

    @Transactional
    fun delete(id: Long): Boolean {
        if (!userRepository.existsById(id)) return false
        userRepository.deleteById(id)
        return true
    }
}