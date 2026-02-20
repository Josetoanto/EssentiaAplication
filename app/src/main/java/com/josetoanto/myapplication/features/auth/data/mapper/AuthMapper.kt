package com.josetoanto.myapplication.features.auth.data.mapper

import com.josetoanto.myapplication.features.auth.data.model.AuthResponse
import com.josetoanto.myapplication.features.auth.data.model.UserResponse
import com.josetoanto.myapplication.features.auth.domain.entities.User

fun AuthResponse.toDomain(): String = accessToken

fun UserResponse.toDomain(): User = User(
    id = id,
    name = name,
    email = email,
    isActive = isActive
)
