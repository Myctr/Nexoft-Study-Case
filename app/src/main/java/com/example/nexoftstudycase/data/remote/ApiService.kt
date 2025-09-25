package com.example.nexoftstudycase.data.remote

import com.example.nexoftstudycase.data.model.User
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.PUT
import retrofit2.http.Path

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
data class EmptyDataResponse(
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
    @DELETE("api/User/{id}")
    suspend fun deleteUser(@Path("id") userId: String): UsersResponse
    @PUT("api/User/{id}")
    suspend fun updateUser(@Path("id") userId: String, @Body user: User): EmptyDataResponse
}