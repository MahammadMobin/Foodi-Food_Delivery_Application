package com.example.ea.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.ea.data.model.CartItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object CartManager {
    private const val PREF_NAME = "CartPrefs"
    private const val KEY_CART_ITEMS = "cart_items"
    private lateinit var sharedPreferences: SharedPreferences
    private val gson = Gson()

    fun init(context: Context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun addToCart(cartItem: CartItem) {
        val cartItems = getCartItems().toMutableList()
        val existingItemIndex = cartItems.indexOfFirst { it.menuItemId == cartItem.menuItemId }

        if (existingItemIndex != -1) {
            // যদি আইটেমটি ইতিমধ্যে কার্টে থাকে, তাহলে quantity আপডেট করুন
            val existingItem = cartItems[existingItemIndex]
            val newQuantity = existingItem.quantity + cartItem.quantity
            // নতুন CartItem তৈরি করে quantity আপডেট করুন
            cartItems[existingItemIndex] = existingItem.copy(quantity = newQuantity)
        } else {
            // যদি আইটেমটি কার্টে না থাকে, তাহলে নতুন আইটেম যোগ করুন
            cartItems.add(cartItem)
        }

        saveCartItems(cartItems)
    }

    fun updateQuantity(cartItem: CartItem, newQuantity: Int) {
        val cartItems = getCartItems().toMutableList()
        val existingItemIndex = cartItems.indexOfFirst { it.menuItemId == cartItem.menuItemId }

        if (existingItemIndex != -1) {
            if (newQuantity <= 0) {
                // যদি নতুন কোয়ান্টিটি 0 বা তার কম হয়, তাহলে আইটেমটি রিমুভ করুন
                cartItems.removeAt(existingItemIndex)
            } else {
                // যদি কোয়ান্টিটি 0-এর বেশি হয়, তাহলে নতুন CartItem তৈরি করে quantity আপডেট করুন
                val existingItem = cartItems[existingItemIndex]
                cartItems[existingItemIndex] = existingItem.copy(quantity = newQuantity)
            }
            saveCartItems(cartItems)
        }
    }

    fun deleteItem(cartItem: CartItem) {
        val cartItems = getCartItems().toMutableList()
        cartItems.removeIf { it.menuItemId == cartItem.menuItemId }
        saveCartItems(cartItems)
    }

    fun getCartItems(): List<CartItem> {
        val json = sharedPreferences.getString(KEY_CART_ITEMS, null) ?: return emptyList()
        val type = object : TypeToken<List<CartItem>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    fun clearCart() {
        sharedPreferences.edit().remove(KEY_CART_ITEMS).apply()
    }

    private fun saveCartItems(cartItems: List<CartItem>) {
        val json = gson.toJson(cartItems)
        sharedPreferences.edit().putString(KEY_CART_ITEMS, json).apply()
    }
}