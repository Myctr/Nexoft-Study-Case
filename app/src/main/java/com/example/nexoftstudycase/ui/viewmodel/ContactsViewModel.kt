package com.example.nexoftstudycase.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nexoftstudycase.data.model.User
import com.example.nexoftstudycase.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ContactsViewModel : ViewModel() {
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> get() = _users

    fun fetchUsers() {

        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getAll()
                Log.d("ContactsViewModel", "Kullanıcılar: $response")

                _users.value = response.data.users
            } catch (e: Exception) {
                Log.e("ContactsViewModel", "Hata: ${e.message}")
                _users.value = emptyList()
            }
        }
    }
}