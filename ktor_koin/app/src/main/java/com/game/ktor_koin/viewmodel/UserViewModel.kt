package com.game.ktor_koin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.game.ktor_koin.data.model.User
import com.game.ktor_koin.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    private var nextId = 0

    init {
        loadUsers()
    }

    fun loadUsers() = viewModelScope.launch {
        val fetchedUsers = userRepository.fetchUsers()
        _users.value = fetchedUsers.toList()
        nextId = (fetchedUsers.maxOfOrNull { it.id } ?: 0) + 1
    }

    fun addUser(name: String, email : String) = viewModelScope.launch {

        val user = User(nextId++, name, email)

        _users.value += user

    }

    fun deleteUser(id: Int) = viewModelScope.launch {
        val removedUser = _users.value.find { it.id == id }
        _users.value = _users.value.filter { it.id != id }
        userRepository.deleteUser(id)
    }
}
