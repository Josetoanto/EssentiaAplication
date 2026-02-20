package com.josetoanto.myapplication.features.auth.domain.entities

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val isActive: Boolean
)
