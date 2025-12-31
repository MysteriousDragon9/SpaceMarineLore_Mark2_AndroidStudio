package com.example.space_marines.data

import com.google.gson.annotations.SerializedName

data class Chapter(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("homeworld") val homeworld: String,
    @SerializedName("primarch") val primarch: String,
    @SerializedName("specialty") val specialty: String,
    @SerializedName("lore") val lore: String,
    @SerializedName("iconUrl") val iconUrl: String? = null,
    val imageRes: Int? = null
)