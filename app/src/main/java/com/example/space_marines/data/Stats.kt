package com.example.space_marines.data

import com.google.gson.annotations.SerializedName

data class Stats(
    @SerializedName("M") val M: String,
    @SerializedName("WS") val WS: String,
    @SerializedName("BS") val BS: String,
    @SerializedName("S") val S: Int,
    @SerializedName("T") val T: Int,
    @SerializedName("W") val W: Int,
    @SerializedName("A") val A: Int,
    @SerializedName("Ld") val Ld: String,
    @SerializedName("OC") val OC: Int,
    @SerializedName("Sv") val Sv: String,
    @SerializedName("Invuln") val Invuln: String? = null
)