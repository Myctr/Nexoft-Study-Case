package com.example.nexoftstudycase.common.remote

import com.example.nexoftstudycase.common.model.EmptyDataResponse
import com.example.nexoftstudycase.common.model.User
import com.example.nexoftstudycase.common.model.UserResponse
import com.example.nexoftstudycase.common.model.UsersResponse
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.PUT
import retrofit2.http.Path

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