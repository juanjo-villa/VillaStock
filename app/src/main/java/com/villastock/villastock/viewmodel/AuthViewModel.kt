package com.villastock.villastock.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.villastock.villastock.data.local.entity.UserEntity
import com.villastock.villastock.data.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    var user: UserEntity? = null

    fun register(
        nombre: String,
        email: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {

            val existingUser = repository.getUserByEmail(email)

            if (existingUser != null) {
                onResult(false)
            } else {
                repository.register(
                    UserEntity(
                        nombre = nombre,
                        email = email,
                        password = password
                    )
                )
                onResult(true)
            }
        }
    }

    fun login(email: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = repository.login(email, password)
            user = result
            onResult(result != null)
        }
    }
}