package com.game.ktor_koin.data.repository

import com.game.ktor_koin.data.model.User
import com.game.ktor_koin.data.remote.ApiService
import io.ktor.client.statement.HttpResponse

class UserRepository(private val apiService: ApiService) {
    suspend fun fetchUsers() : List<User> = apiService.getUsers()
    suspend fun addUser(user: User) : User = apiService.addUser(user)
    suspend fun updateUser(user: User) : User = apiService.updateUser(user)
    suspend fun deleteUser(id : Int) : HttpResponse = apiService.deleteUser(id)
}

/*

Why:
This abstracts the API and business logic away from the UI layer.

 */