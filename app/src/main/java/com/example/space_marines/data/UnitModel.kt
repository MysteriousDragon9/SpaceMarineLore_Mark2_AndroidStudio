package com.example.space_marines.data

import com.google.gson.annotations.SerializedName

data class UnitModel(
    @SerializedName("name") val name: String,
    @SerializedName("chapter") val chapter: String?,
    @SerializedName("iconUrl") val iconUrl: String?,
    @SerializedName("stats") val stats: Stats,
    @SerializedName("keywords") val keywords: List<String>,
    val imageRes: Int? = null
)
