package com.example.space_marines.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.space_marines.repository.LoreRepository

class ChaptersViewModelFactory(
    private val repository: LoreRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChaptersViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ChaptersViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}