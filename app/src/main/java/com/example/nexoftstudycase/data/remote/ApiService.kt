package com.example.nexoftstudycase.data.remote

import retrofit2.http.GET
import retrofit2.http.POST

import com.example.nexoftstudycase.data.model.User


data class UsersResponse(
    val success: Boolean,
    val messages: List<String>,
    val data: UsersData,
    val status: Int
)

data class UsersData(
    val users: List<User>
)

interface ApiService {
    @GET("api/User/getAll")
    suspend fun getAll(): UsersResponse
}