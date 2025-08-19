package com.amit.manualdiapp.di

import com.amit.manualdiapp.network.ApiService
import com.amit.manualdiapp.data.MarsRepository
import com.amit.manualdiapp.domain.usecase.GetMarsPhotosUseCase
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit


interface AppContainer {
    val marsRepository: MarsRepository
    val getMarsPhotosUseCase: GetMarsPhotosUseCase
}

class DefaultAppContainer: AppContainer {
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType())).baseUrl(baseUrl).build()

    private val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    override val marsRepository: MarsRepository by lazy {
        MarsRepository(apiService)
    }
    override val getMarsPhotosUseCase: GetMarsPhotosUseCase by lazy {
        GetMarsPhotosUseCase(marsRepository)
    }

}