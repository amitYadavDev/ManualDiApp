package com.amit.manualdiapp.domain

import com.amit.manualdiapp.data.MarsPhotos

interface IMarsRepository {
    suspend fun getData(): List<MarsPhotos>
}