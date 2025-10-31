package com.example.ea.data.api

import com.example.ea.data.model.CartItem
import com.example.ea.data.model.CartItemRequest
import com.example.ea.data.model.DiscountCategory
import com.example.ea.data.model.DiscountItem
import com.example.ea.data.model.FoodItem
import com.example.ea.data.model.HomeFlavor
import com.example.ea.data.model.MenuItem
import com.example.ea.data.model.NewOnFoodi
import com.example.ea.data.model.OfferItem
import com.example.ea.data.model.PopularCuisine
import com.example.ea.data.model.Promotion
import com.example.ea.data.model.PromotionItem
import retrofit2.Response
import retrofit2.http.*

interface SupabaseApi {
    @GET("rest/v1/promotions")
    suspend fun getPromotions(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*"
    ): List<Promotion>

    @GET("rest/v1/discount_category")
    suspend fun getDiscountCategories(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*"
    ): List<DiscountCategory>

    @GET("rest/v1/popular_cuisines")
    suspend fun getPopularCuisines(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*"
    ): List<PopularCuisine>

    @GET("rest/v1/new_on_foodi")
    suspend fun getNewOnFoodi(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*"
    ): List<NewOnFoodi>

    @GET("rest/v1/home_flavors")
    suspend fun getHomeFlavors(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*"
    ): List<HomeFlavor>

    @GET("rest/v1/restaurant_menu")
    suspend fun getMenuItems(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*",
        @Query("restaurant_id") eqRestaurantId: String
    ): List<MenuItem>

    @GET("rest/v1/cart_items")
    suspend fun getCartItems(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*",
        @Query("restaurant_id") eqRestaurantId: String
    ): List<CartItem>

    @POST("rest/v1/cart_items")
    suspend fun addToCart(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Body cartItem: CartItemRequest
    ): List<CartItem>

    @PATCH("rest/v1/cart_items")
    suspend fun updateCartItem(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("id") id: String = "eq.{id}",
        @Body cartItem: CartItemRequest
    ): Response<List<CartItem>>

    @DELETE("rest/v1/cart_items")
    suspend fun deleteCartItem(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("id") id: String = "eq.{id}"
    ): Response<Unit>

    @DELETE("rest/v1/cart_items")
    suspend fun clearCart(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("restaurant_id") eqRestaurantId: String
    ): Response<Unit>

    @GET("rest/v1/foods")
    suspend fun getFoods(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*",
        @Query("category") eqCategory: String? = null
    ): List<FoodItem>

    @GET("rest/v1/discount_items")
    suspend fun getDiscountItems(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*",
        @Query("category_id") eqCategoryId: String? = null
    ): List<DiscountItem>

    @GET("rest/v1/promotion_items")
    suspend fun getPromotionItems(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*",
        @Query("promotion_id") eqPromotionId: String
    ): List<PromotionItem>

    @GET("rest/v1/offer_items")
    suspend fun getOfferItems(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*"
    ): List<OfferItem>
}