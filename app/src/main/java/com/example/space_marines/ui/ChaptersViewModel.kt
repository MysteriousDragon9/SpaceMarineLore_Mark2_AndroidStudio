package com.example.space_marines.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.space_marines.repository.LoreRepository
import com.example.space_marines.repository.LoreResult
import com.example.space_marines.ui.LoreUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChaptersViewModel(
    private val repository: LoreRepository
) : ViewModel() {

    private val _state = MutableStateFlow<LoreUiState>(LoreUiState.Loading)
    val state: StateFlow<LoreUiState> = _state

    init { load() }

    private fun load() {
        viewModelScope.launch {
            when (val chaptersResult = repository.getChapters()) {
                is LoreResult.Success -> {
                    val guillimanResult = repository.getGuilliman()
                    val guilliman = if (guillimanResult is LoreResult.Success) guillimanResult.data else null

                    //  Add this line to debug Guilliman's imageRes
                    Log.d("Guilliman", "imageRes = ${guilliman?.imageRes}")

                    _state.value = LoreUiState.Success(
                        chapters = chaptersResult.data,
                        guilliman = guilliman
                    )
                }
                is LoreResult.Error -> {
                    _state.value = LoreUiState.Error(chaptersResult.message)
                }
            }
        }
    }
}