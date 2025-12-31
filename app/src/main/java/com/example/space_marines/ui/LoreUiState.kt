package com.example.space_marines.ui

import com.example.space_marines.data.Chapter
import com.example.space_marines.data.UnitModel

sealed interface LoreUiState {
    object Loading : LoreUiState
    data class Error(val message: String) : LoreUiState
    data class Success(
        val chapters: List<Chapter> = emptyList(),
        val guilliman: UnitModel? = null
    ) : LoreUiState
}