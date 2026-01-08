package com.simats.smartservellm_frontend.network

data class LoginResponse(
    val status: String?,
    val message: String?,
    val user: User?
)

data class User(
    val id: Int,
    val name: String,
    val email: String
)

data class SignupResponse(
    val status: Boolean = false,
    val message: String,
    val user_id: Int? = null
)
