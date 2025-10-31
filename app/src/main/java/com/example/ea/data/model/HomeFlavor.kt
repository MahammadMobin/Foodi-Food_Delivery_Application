package com.example.ea.data.model

import com.google.gson.annotations.SerializedName

data class HomeFlavor(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("category") val category: String,
    @SerializedName("rating") val rating: Float,
    @SerializedName("delivery_fee") val delivery_fee: String,
    @SerializedName("delivery_time") val delivery_time: String,
    @SerializedName("imageUri") val imageUri: String,
    @SerializedName("discount") val discount: String
)