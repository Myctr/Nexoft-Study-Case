package com.example.nexoftstudycase.data.model

data class User(
    val id : String?,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    var profileImageUrl: String
)