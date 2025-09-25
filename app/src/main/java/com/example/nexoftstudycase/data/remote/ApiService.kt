package com.example.nexoftstudycase.data.remote

import retrofit2.http.GET
import retrofit2.http.POST

import com.example.nexoftstudycase.data.model.User
import retrofit2.http.Body


data class UsersResponse(
    val success: Boolean,
    val messages: List<String>,
    val data: UsersData,
    val status: Int
)
data class UserResponse(
    val success: Boolean,
    val messages: List<String>,
    val data:User,
    val status: Int
)

data class UsersData(
    val users: List<User>
)

interface ApiService {
    @GET("api/User/getAll")
    suspend fun getAll(): UsersResponse
    @POST("api/User")
    suspend fun createNew(@Body newUser: User): UserResponse

}