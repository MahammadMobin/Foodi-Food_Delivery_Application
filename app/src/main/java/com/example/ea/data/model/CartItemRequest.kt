package com.example.ea.data.model

import com.google.gson.annotations.SerializedName

data class CartItemRequest(
    @SerializedName("restaurant_id") val restaurantId: Int,
    @SerializedName("menu_item_id") val menuItemId: Int,
    @SerializedName("name") val name: String,
    @SerializedName("price") val price: Float,
    @SerializedName("quantity") val quantity: Int,
    //@SerializedName("details") val details: String?,
    @SerializedName("image_uri") val imageUri: String?
)