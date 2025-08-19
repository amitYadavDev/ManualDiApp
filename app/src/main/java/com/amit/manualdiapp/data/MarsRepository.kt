package com.amit.manualdiapp.data

import com.amit.manualdiapp.domain.IMarsRepository
import com.amit.manualdiapp.network.ApiService

class MarsRepository(val apiService: ApiService): IMarsRepository {
    override suspend fun getData(): List<MarsPhotos> {
        return apiService.getMarsData()
    }
}