package com.example.nexoftstudycase.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nexoftstudycase.data.model.SuccessActions
import com.example.nexoftstudycase.data.model.User
import com.example.nexoftstudycase.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ContactsViewModel : ViewModel() {



    private val _users = MutableStateFlow<List<User>>(emptyList())
    private val _successAction = MutableStateFlow(SuccessActions.NONE)
    private  val _errorMessage = MutableStateFlow("")
    private  val _isLoading = MutableStateFlow(true)
    val users: StateFlow<List<User>> get() = _users
    val successAction: StateFlow<SuccessActions> get() = _successAction
    val errorMessage: StateFlow<String> get() = _errorMessage
    val isLoading: StateFlow<Boolean> get() = _isLoading

    fun getAll() {
        setLoading(true)
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getAll()
                _users.value = response.data.users
            } catch (e: Exception) {
                setErrorMessage(e.message)
                _users.value = emptyList()
            }finally {
                setLoading(false)
            }
        }

    }
    fun createNew(firstName:String,lastName:String,phoneNumber:String) {
        setLoading(true)
        viewModelScope.launch {
            try {
                val user = User(
                    id = null,
                    firstName = firstName,
                    lastName = lastName,
                    phoneNumber = phoneNumber,
                    profileImageUrl = ""
                )
                val response = RetrofitInstance.api.createNew(user)
                Log.d("createNew", "Kullanıcı oluşturuldu: $response")
                if(response.success){
                    setSuccess(SuccessActions.ADD)
                    getAll()
                }
            } catch (e: Exception) {
                setErrorMessage(e.message)
                _users.value = emptyList()
            }finally {
                setLoading(false)
            }

        }

    }
    fun updateUser(user: User) {
        setLoading(true)
        if(user.id !== null){
            viewModelScope.launch {
                try {

                    val response = RetrofitInstance.api.updateUser(user.id, user)
                    if(response.success){
                        setSuccess(SuccessActions.EDIT)
                        getAll()
                    }
                } catch (e: Exception) {
                    setErrorMessage(e.message)
                }finally {
                    setLoading(false)
                }

            }
        }


    }
    fun deleteUser(id: String) {
        setLoading(true)
        viewModelScope.launch {
            try {

                val response = RetrofitInstance.api.deleteUser(id)
                if(response.success){
                    setSuccess(SuccessActions.DELETE)
                    getAll()
                }
            } catch (e: Exception) {
                setErrorMessage(e.message)
            }finally {
                setLoading(false)
            }

        }

    }
    fun setSuccess(value: SuccessActions) {
        _successAction.value = value
    }
    fun setErrorMessage(value: String?) {
        Log.e("ErrorMessage",value.toString())
        if(value!==null){
            _errorMessage.value = value
        }else{
            _errorMessage.value = "Unknown Error"
        }

    }
    fun setLoading(value: Boolean) {
        _isLoading.value = value

    }
}