package com.example.ea.data.repository

import com.example.ea.data.api.RetrofitClient
import com.example.ea.data.model.*

class PromotionRepository {

    suspend fun getPromotions(): List<Promotion>? {
        return try {
            println("Fetching promotions...")
            val response = RetrofitClient.api.getPromotions(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER
            )
            println("Promotions fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching promotions: ${e.message}")
            null
        }
    }

    suspend fun getDiscountCategories(): List<DiscountCategory>? {
        return try {
            println("Fetching discount categories...")
            val response = RetrofitClient.api.getDiscountCategories(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER
            )
            println("Discount categories fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching discount categories: ${e.message}")
            null
        }
    }

    suspend fun getPopularCuisines(): List<PopularCuisine>? {
        return try {
            println("Fetching popular cuisines...")
            val response = RetrofitClient.api.getPopularCuisines(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER
            )
            println("Popular cuisines fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching popular cuisines: ${e.message}")
            null
        }
    }

    suspend fun getNewOnFoodi(): List<NewOnFoodi>? {
        return try {
            println("Fetching new on Foodi...")
            val response = RetrofitClient.api.getNewOnFoodi(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER
            )
            println("New on Foodi fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching new on Foodi: ${e.message}")
            null
        }
    }

    suspend fun getHomeFlavors(): List<HomeFlavor>? {
        return try {
            println("Fetching home flavors...")
            val response = RetrofitClient.api.getHomeFlavors(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER
            )
            println("Home flavors fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching home flavors: ${e.message}")
            null
        }
    }

    suspend fun getMenuItems(restaurantId: Int): List<MenuItem>? {
        return try {
            println("Fetching menu items for restaurantId: $restaurantId")
            val response = RetrofitClient.api.getMenuItems(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                eqRestaurantId = "eq.$restaurantId"
            )
            println("Menu items fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching menu items: ${e.message}")
            null
        }
    }

    suspend fun getCartItems(restaurantId: Int): List<CartItem>? {
        return try {
            val response = RetrofitClient.api.getCartItems(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                eqRestaurantId = "eq.$restaurantId"
            )
            println("Cart items fetched: $response")
            response
        } catch (e: Exception) {
            println("Error fetching cart items: ${e.message}")
            null
        }
    }

    suspend fun addToCart(cartItem: CartItem): CartItem? {
        return try {
            val existingCartItems = getCartItems(cartItem.restaurantId)
            val existingItem = existingCartItems?.find {
                it.restaurantId == cartItem.restaurantId && it.menuItemId == cartItem.menuItemId
            }

            if (existingItem != null) {
                val updatedQuantity = existingItem.quantity + cartItem.quantity
                val updatedCartItem = existingItem.copy(quantity = updatedQuantity)
                val success = updateCartItem(updatedCartItem)
                if (success) updatedCartItem else null
            } else {
                val cartItemRequest = CartItemRequest(
                    restaurantId = cartItem.restaurantId,
                    menuItemId = cartItem.menuItemId,
                    name = cartItem.name,
                    price = cartItem.price,
                    quantity = cartItem.quantity,
                    imageUri = cartItem.imageUri
                )
                println("Requesting to add: $cartItemRequest")
                val response = RetrofitClient.api.addToCart(
                    apiKey = RetrofitClient.API_KEY,
                    auth = RetrofitClient.AUTH_HEADER,
                    cartItem = cartItemRequest
                )
                println("Add to cart response: $response")
                response.firstOrNull()
            }
        } catch (e: Exception) {
            println("Error adding to cart: ${e.message}")
            null
        }
    }

    suspend fun updateCartItem(cartItem: CartItem): Boolean {
        return try {
            val cartItemRequest = CartItemRequest(
                restaurantId = cartItem.restaurantId,
                menuItemId = cartItem.menuItemId,
                name = cartItem.name,
                price = cartItem.price,
                quantity = cartItem.quantity,
                imageUri = cartItem.imageUri
            )
            println("Updating cart item: $cartItemRequest")
            val response = RetrofitClient.api.updateCartItem(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                id = "eq.${cartItem.id}",
                cartItem = cartItemRequest
            )
            if (response.isSuccessful) {
                println("Cart item updated successfully: ${response.body()}")
                true
            } else {
                println("Failed to update cart item: HTTP ${response.code()} - ${response.message()}")
                false
            }
        } catch (e: Exception) {
            println("Error updating cart item: ${e.message}")
            false
        }
    }

    suspend fun deleteCartItem(cartItemId: Int): Boolean {
        return try {
            println("Deleting cart item with id: $cartItemId")
            val response = RetrofitClient.api.deleteCartItem(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                id = "eq.$cartItemId"
            )
            if (response.isSuccessful) {
                println("Cart item deleted successfully")
                true
            } else {
                println("Failed to delete cart item: HTTP ${response.code()} - ${response.message()}")
                false
            }
        } catch (e: Exception) {
            println("Error deleting cart item: ${e.message}")
            false
        }
    }

    suspend fun clearCart(restaurantId: Int): Boolean {
        return try {
            println("Clearing cart for restaurantId: $restaurantId")
            val response = RetrofitClient.api.clearCart(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                eqRestaurantId = "eq.$restaurantId"
            )
            if (response.isSuccessful) {
                println("Cart cleared successfully")
                true
            } else {
                println("Failed to clear cart: HTTP ${response.code()} - ${response.message()}")
                false
            }
        } catch (e: Exception) {
            println("Error clearing cart: ${e.message}")
            false
        }
    }

    suspend fun getFoodsByCategory(category: String): List<FoodItem>? {
        return try {
            println("Fetching foods for category: $category")
            val response = RetrofitClient.api.getFoods(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                eqCategory = "eq.$category"
            )
            println("Foods fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching foods: ${e.message}")
            null
        }
    }

    suspend fun getDiscountItems(categoryId: String): List<DiscountItem>? {
        return try {
            println("Fetching discount items for categoryId: $categoryId")
            val response = RetrofitClient.api.getDiscountItems(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                eqCategoryId = "eq.$categoryId"
            )
            println("Discount items fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching discount items: ${e.message}")
            null
        }
    }

    suspend fun getPromotionItems(promotionId: String): List<PromotionItem>? {
        return try {
            println("Fetching promotion items for promotionId: $promotionId")
            val response = RetrofitClient.api.getPromotionItems(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER,
                eqPromotionId = "eq.$promotionId"
            )
            println("Promotion items fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching promotion items: ${e.message}")
            null
        }
    }

    suspend fun getOfferItems(): List<OfferItem>? {
        return try {
            println("Fetching offer items...")
            val response = RetrofitClient.api.getOfferItems(
                apiKey = RetrofitClient.API_KEY,
                auth = RetrofitClient.AUTH_HEADER
            )
            println("Offer items fetched successfully: $response")
            response
        } catch (e: Exception) {
            println("Error fetching offer items: ${e.message}")
            null
        }
    }
}