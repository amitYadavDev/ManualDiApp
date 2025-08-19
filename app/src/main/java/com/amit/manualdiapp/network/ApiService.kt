package com.amit.manualdiapp.network

import com.amit.manualdiapp.data.MarsPhotos
import retrofit2.http.GET

interface ApiService {
    @GET("photos")
    suspend fun getMarsData(): List<MarsPhotos>
}