package com.josetoanto.myapplication.features.Parfums.domain.entities

data class Parfum(
    val id: Int = 0,
    val name: String = "",
    val brand: String = "",
    val description: String = "",
    val stock: Int = 0,
    val price: Double = 0.0
)
