package com.yourappname.di


import com.game.ktor_koin.data.remote.ApiService
import com.game.ktor_koin.data.remote.KtorClientProvider
import com.game.ktor_koin.data.repository.UserRepository
import com.game.ktor_koin.viewmodel.UserViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { KtorClientProvider.client } //network

    single { ApiService(get()) }

    single { UserRepository(get()) }

    viewModel { UserViewModel(get()) }
}

/*
Why:

Inject dependencies easily without manual wiring. Clean and testable architecture.
 */
