package com.josetoanto.myapplication.features.Parfums.data.mapper

import com.josetoanto.myapplication.features.Parfums.data.model.ParfumRequest
import com.josetoanto.myapplication.features.Parfums.data.model.ParfumResponse
import com.josetoanto.myapplication.features.Parfums.domain.entities.Parfum

fun ParfumResponse.toDomain(): Parfum = Parfum(
    id = id,
    name = name,
    brand = brand,
    description = description,
    stock = stock,
    price = price
)

fun Parfum.toRequest(): ParfumRequest = ParfumRequest(
    name = name,
    brand = brand,
    description = description,
    stock = stock,
    price = price
)
