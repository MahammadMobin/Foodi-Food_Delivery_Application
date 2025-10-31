package com.example.ea.data.model

import com.google.gson.annotations.SerializedName

data class MenuItem(
    @SerializedName("id") val id: Int,
    @SerializedName("restaurant_id") val restaurantId: Int,
    @SerializedName("name") val name: String,
    @SerializedName("original_price") val originalPrice: Double,
    @SerializedName("discounted_price") val discountedPrice: Double,
    @SerializedName("image_uri") val imageUri: String
)