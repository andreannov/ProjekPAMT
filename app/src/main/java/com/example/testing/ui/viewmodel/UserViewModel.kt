package com.example.testing.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.example.testing.data.model.User
import com.example.testing.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

class UserViewModel(private val repo: UserRepository = UserRepository()): ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    fun loadCurrentUser() {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        viewModelScope.launch {
            _user.value = repo.getUser(uid)
        }
    }

    fun addUser(user: User, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                repo.addUser(user)
                _user.value = user
                onResult(true)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }

    fun clearUser() {
        _user.value = null
    }

    fun deleteAccount(onResult: (Boolean) -> Unit) {
        val auth = FirebaseAuth.getInstance()
        val uid = auth.currentUser?.uid ?: return

        viewModelScope.launch {
            try {
                repo.deleteUser(uid)
                auth.currentUser?.delete()
                    ?.addOnSuccessListener {
                        _user.value = null
                        onResult(true)
                    }
                    ?.addOnFailureListener {
                        onResult(false)
                    }

            } catch (e: Exception) {
                onResult(false)
            }
        }
    }
}

