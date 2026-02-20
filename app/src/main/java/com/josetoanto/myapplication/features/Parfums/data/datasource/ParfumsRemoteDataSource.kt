package com.josetoanto.myapplication.features.Parfums.data.datasource

import com.josetoanto.myapplication.core.network.ParfumsApi
import com.josetoanto.myapplication.features.Parfums.data.model.ParfumRequest
import com.josetoanto.myapplication.features.Parfums.data.model.ParfumResponse
import okhttp3.ResponseBody

class ParfumsRemoteDataSource(private val parfumsApi: ParfumsApi) {

    suspend fun getParfums(token: String): List<ParfumResponse> {
        return parfumsApi.getParfums("Bearer $token")
    }

    suspend fun createParfum(token: String, parfumRequest: ParfumRequest): ParfumResponse {
        return parfumsApi.createParfum("Bearer $token", parfumRequest)
    }

    suspend fun updateParfum(token: String, id: Int, parfumRequest: ParfumRequest): ParfumResponse {
        return parfumsApi.updateParfum("Bearer $token", id, parfumRequest)
    }

    suspend fun deleteParfum(token: String, id: Int): ResponseBody {
        return parfumsApi.deleteParfum("Bearer $token", id)
    }
}
