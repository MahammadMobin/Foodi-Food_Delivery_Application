package com.example.ea.data.model

data class OfferItem(
    val id: String,
    val name: String,
    val category: String,
    val rating: Float,
    val discount_percentage: Int,
    val image_url: String,
    val is_new: Boolean,
    val free_delivery: Boolean,
    val delivery_fee: Int
)