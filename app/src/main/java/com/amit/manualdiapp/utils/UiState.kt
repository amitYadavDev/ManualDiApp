package com.amit.manualdiapp.utils

sealed interface UiState {
    data class Success(val photos: String): UiState
    object Error: UiState
    object Loading: UiState
}