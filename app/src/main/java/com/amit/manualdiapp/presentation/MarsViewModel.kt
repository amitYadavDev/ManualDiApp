package com.amit.manualdiapp.presentation

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.amit.manualdiapp.MarsApp
import com.amit.manualdiapp.domain.usecase.GetMarsPhotosUseCase
import com.amit.manualdiapp.utils.UiState
import kotlinx.coroutines.launch
import okhttp3.Call

class MarsViewModel(private val marsPhotoUseCase: GetMarsPhotosUseCase): ViewModel() {
    var marsUiState: UiState by mutableStateOf(UiState.Loading)


    init {
        getMarsPhotos()
    }

    fun getMarsPhotos() {
        viewModelScope.launch {
            marsUiState = UiState.Loading
            marsUiState = try {
                val results = marsPhotoUseCase.invoke()
                Log.i("getMarsPhotos_abc", "$results")
                UiState.Success(
                    "Success: ${results.size} mars photos received"
                )
            } catch (e: Exception) {
                Log.i("getMarsPhotos_abc", "$e")
                UiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as MarsApp)
                val marsPhotoUseCase = application.container.getMarsPhotosUseCase
                MarsViewModel(marsPhotoUseCase = marsPhotoUseCase)
            }
        }
    }
}