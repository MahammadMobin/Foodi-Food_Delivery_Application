package com.example.ea.data.model

import com.google.gson.annotations.SerializedName

data class DiscountItem(
    @SerializedName("id") val id: Int,
    @SerializedName("category_id") val categoryId: String,
    @SerializedName("name") val name: String,
    @SerializedName("category") val category: String,
    @SerializedName("rating") val rating: Float,
    @SerializedName("delivery_time") val delivery_time: String,
    @SerializedName("delivery_fee") val delivery_fee: Int, // এটি FoodItem এ Double, তাই ম্যাপিং এ কনভার্ট করা হয়েছে
    @SerializedName("distance") val distance: String,
    @SerializedName("image_uri") val image_uri: String,
    @SerializedName("badge") val badge: String
)