package com.example.dogbreedsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.dogbreedsapp.network.RetrofitClient

class DogViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DogUiState())
    val uiState: StateFlow<DogUiState> = _uiState

    init {
        fetchDogs()
    }

    fun fetchDogs() {
        viewModelScope.launch {
            _uiState.value = DogUiState(isLoading = true)

            try {
                val response = RetrofitClient.apiService.getRandomDogs()

                _uiState.value = DogUiState(
                    dogImages = response.message,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = DogUiState(
                    error = e.message ?: "Unknown error",
                    isLoading = false
                )
            }
        }
    }
}
