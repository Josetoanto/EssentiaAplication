package com.josetoanto.myapplication.features.Parfums.data.model

import com.google.gson.annotations.SerializedName

data class ParfumResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("brand") val brand: String,
    @SerializedName("description") val description: String,
    @SerializedName("stock") val stock: Int,
    @SerializedName("price") val price: Double
)

data class ParfumRequest(
    @SerializedName("name") val name: String,
    @SerializedName("brand") val brand: String,
    @SerializedName("description") val description: String,
    @SerializedName("stock") val stock: Int,
    @SerializedName("price") val price: Double
)
