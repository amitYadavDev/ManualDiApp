package com.amit.manualdiapp.domain.usecase

import com.amit.manualdiapp.data.MarsPhotos
import com.amit.manualdiapp.data.MarsRepository
import com.amit.manualdiapp.domain.IMarsRepository

class GetMarsPhotosUseCase(private val marsRepository: IMarsRepository) {
    suspend operator fun invoke(): List<MarsPhotos> {
        return marsRepository.getData()
    }
}