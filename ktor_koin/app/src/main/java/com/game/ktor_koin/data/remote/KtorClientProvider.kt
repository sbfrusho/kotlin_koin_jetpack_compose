package com.game.ktor_koin.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClientProvider {
    val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json{ignoreUnknownKeys = true})
        }
    }
}

/*

Short Summary

object → creates a singleton, so one HttpClient is reused across the app.
HttpClient(CIO) → Ktor’s core networking client using a coroutine-based engine.
install(ContentNegotiation) → enables automatic JSON serialization/deserialization.
json(Json { ignoreUnknownKeys = true }) → configures JSON parsing and prevents crashes when the API returns extra fields.
val client → immutable, safe, and reusable networking instance.
Purpose:
Provide a single, well-configured Ktor HTTP client for the entire app, ensuring efficient, safe, and maintainable network



1.
"Object KtorClientProvider" What it is
object defines a singleton in Kotlin.
Only one instance exists for the entire app lifecycle.
Why it is used here
An HttpClient is expensive to create
You must reuse a single client

Prevents:
Socket leaks
Thread pool duplication
Memory waste

Why NOT class
A class allows multiple instances
Multiple HttpClients = bad networking performance

2. HttpClient — Ktor’s Core Networking Engine
What it is
Ktor’s main HTTP engine

Handles:
Requests
Responses
Serialization
Connection pooling
Coroutines

3.
CIO — The HTTP Engine

What CIO means
Coroutine-based I/O engine
Uses Kotlin coroutines internally

Why CIO
✔ Lightweight
✔ Fast
✔ No extra dependencies
✔ Ideal for Android

4.
ignoreUnknownKeys = true — Critical Flag

What it means
If API returns extra fields, ignore them

With ignoreUnknownKeys = true
✔ Works perfectly

Without it
❌ App crashes with SerializationException

 */