package com.game.ktor_koin.data.remote
import android.util.Log
import com.game.ktor_koin.data.model.User
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ApiService (private val client: HttpClient) {
    suspend fun getUsers(): List<User> = client.get(Endpoints.USERS).body()

    suspend fun addUser(user: User) : User = client.post(
        Endpoints.USERS
    ) {
        contentType(
            ContentType.Application.Json
        )
        setBody(user)
        print(user)
        Log.d("addUser", "addUser: $user")
    }.body()

    suspend fun updateUser(user: User) : User = client.put (
        "${Endpoints.USERS}/${user.id}"
    ) {
        contentType(
            ContentType.Application.Json
        )
        setBody(user)
    }.body()
    suspend fun deleteUser(id: Int) : HttpResponse = client.delete("${Endpoints.USERS}/$id")
}