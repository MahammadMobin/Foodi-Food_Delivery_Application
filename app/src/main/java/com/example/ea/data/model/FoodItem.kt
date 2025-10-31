package com.example.ea.data.model

data class FoodItem(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val image_uri: String,
    val rating: Float,
    val delivery_time: String,
    val delivery_fee: Double
)