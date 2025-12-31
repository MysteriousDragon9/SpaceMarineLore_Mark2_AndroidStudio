package com.example.space_marines.network

import com.example.space_marines.data.Chapter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


interface ChaptersApi {
    @GET("chapters.json")
    suspend fun getChapters(): List<Chapter>


    companion object {
        fun create(): ChaptersApi {
            return Retrofit.Builder()
                .baseUrl("https://raw.githubusercontent.com/MysteriousDragon9/space-marine-lore/main/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ChaptersApi::class.java)
        }
    }
}