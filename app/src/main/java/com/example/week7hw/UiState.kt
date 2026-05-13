package com.example.week7hw

import com.example.week7hw.data.model.Book

sealed class UiState{
    object Loading: UiState()
    object Success: UiState()
    object Error: UiState()
    object Empty: UiState()
}