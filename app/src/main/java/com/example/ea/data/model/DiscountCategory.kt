package com.example.ea.data.model

import com.google.gson.annotations.SerializedName

data class DiscountCategory(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("subtitle") val subtitle: String,
    @SerializedName("discount") val discount: String,
    @SerializedName("imageUri") val imageUri: String
)