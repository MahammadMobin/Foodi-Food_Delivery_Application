package com.example.ea.data.model

data class PromotionItem(
    val id: String,
    val promotionId: String,
    val name: String,
    val category: String,
    val rating: Float,
    val delivery_time: String,
    val delivery_fee: Int,
    val distance: String,
    val image_url: String,
    val badge: String
)