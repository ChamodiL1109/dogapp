package com.example.dogbreedsapp.viewmodel

data class DogUiState(
    val isLoading: Boolean = false,
    val dogImages: List<String> = emptyList(),
    val error: String? = null
)
