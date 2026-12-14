package com.empresa.security.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime


@Entity
@Table(name = "users")
class User {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(updatable = false)
    var id: Long? = null
    @Column(nullable = false, unique = true, length = 100)
    var username: String = ""
    @Column(nullable = false, unique = true, length = 150)
    var email: String = ""
    @Column(name = "password_hash", nullable = false)
    var passwordHash: String = ""
    @Column(name = "is_active", nullable = false)
    var isActive: Boolean = true
    @Column(name = "created_at", insertable = false, updatable = false)
    var createdAt: LocalDateTime? = null
}