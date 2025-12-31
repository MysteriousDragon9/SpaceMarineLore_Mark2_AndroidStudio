package com.example.space_marines.repository

import android.util.Log
import com.example.space_marines.R
import com.example.space_marines.data.Chapter
import com.example.space_marines.data.UnitModel
import com.example.space_marines.network.ChaptersApi
import com.example.space_marines.network.UnitsApi

class LoreRepository(
    private val chaptersApi: ChaptersApi,
    private val unitsApi: UnitsApi
) {
    suspend fun getChapters(): LoreResult<List<Chapter>> {
        return try {
            val chapters = chaptersApi.getChapters()
            LoreResult.Success(chapters)
        } catch (e: Exception) {
            LoreResult.Error("Failed to load chapters", e)
        }
    }

    suspend fun getGuilliman(): LoreResult<UnitModel?> {
        return try {
            val response = unitsApi.getUnits()
            val guilliman = response.units.firstOrNull {
                it.name.equals("Roboute Guilliman", ignoreCase = true)
            }?.copy(iconUrl = "file:///android_asset/guilliman.png")
            Log.d("Guilliman", "iconUrl = ${guilliman?.iconUrl}")

            LoreResult.Success(guilliman)
        } catch (e: Exception) {
            LoreResult.Error("Failed to load Guilliman", e)
        }
    }
}