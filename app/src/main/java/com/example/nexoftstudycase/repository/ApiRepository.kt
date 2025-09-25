package com.example.nexoftstudycase.repository

import com.example.nexoftstudycase.common.model.EmptyDataResponse
import com.example.nexoftstudycase.common.model.User
import com.example.nexoftstudycase.common.model.UserResponse
import com.example.nexoftstudycase.common.model.UsersResponse
import com.example.nexoftstudycase.common.remote.ApiService
import javax.inject.Inject

interface ApiRepository {
    suspend fun getAll(): UsersResponse
    suspend fun createNew(user: User):  UserResponse
    suspend fun updateUser(userId: String,user: User): EmptyDataResponse
    suspend fun deleteUser(userId: String): UsersResponse
}

class ApiRepositoryImpl @Inject constructor(private val apiService: ApiService) : ApiRepository {
    override suspend fun getAll(): UsersResponse {
        return apiService.getAll()
    }
    override suspend fun createNew(user: User): UserResponse {
        return apiService.createNew(user)
    }
    override suspend fun updateUser(userId: String,user: User): EmptyDataResponse {
        return apiService.updateUser(userId,user)
    }
    override suspend fun deleteUser(userId: String): UsersResponse {
        return apiService.deleteUser(userId)
    }
}
