package com.josetoanto.myapplication.core.network

import com.josetoanto.myapplication.features.Parfums.data.model.ParfumRequest
import com.josetoanto.myapplication.features.Parfums.data.model.ParfumResponse
import retrofit2.http.*
import okhttp3.ResponseBody

interface ParfumsApi {

    @GET("perfumes/")
    suspend fun getParfums(
        @Header("Authorization") token: String
    ): List<ParfumResponse>

    @POST("perfumes/")
    suspend fun createParfum(
        @Header("Authorization") token: String,
        @Body parfumRequest: ParfumRequest
    ): ParfumResponse

    @PUT("perfumes/{perfume_id}")
    suspend fun updateParfum(
        @Header("Authorization") token: String,
        @Path("perfume_id") perfumeId: Int,
        @Body parfumRequest: ParfumRequest
    ): ParfumResponse

    @DELETE("perfumes/{perfume_id}")
    suspend fun deleteParfum(
        @Header("Authorization") token: String,
        @Path("perfume_id") perfumeId: Int
    ): ResponseBody
}
