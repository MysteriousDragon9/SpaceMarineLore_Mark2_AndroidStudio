package com.example.space_marines.network

import com.example.space_marines.data.UnitModel
import com.example.space_marines.data.UnitsResponse
import retrofit2.http.GET

interface UnitsApi {
    @GET("data/space-marines.json")
    suspend fun getUnits(): UnitsResponse

    companion object {
        fun create(): UnitsApi {
            return retrofit2.Retrofit.Builder()
                .baseUrl("https://raw.githubusercontent.com/Simanos89/warhammer-unit-data/main/")
                .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
                .build()
                .create(UnitsApi::class.java)
        }
    }
}