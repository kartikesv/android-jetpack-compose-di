package com.mine.jetpackcomposedi

sealed class UiState{
    data object Loading: UiState()
    data class Success(val items: List<String>): UiState()
    data class Error(val errorMessage: String): UiState()
}