package com.example.space_marines.repository

sealed class LoreResult<out T> {
    data class Success<T>(val data: T) : LoreResult<T>()
    data class Error(val message: String, val cause: Throwable? = null) : LoreResult<Nothing>()
}