package com.example.nexoftstudycase.common.model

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