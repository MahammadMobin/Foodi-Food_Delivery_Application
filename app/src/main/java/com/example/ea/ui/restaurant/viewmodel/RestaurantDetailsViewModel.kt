package com.example.ea.ui.restaurant.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ea.data.model.CartItem
import com.example.ea.data.model.MenuItem
import com.example.ea.data.repository.PromotionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RestaurantDetailsViewModel(private val repository: PromotionRepository) : ViewModel() {

    private val _menuItems = MutableLiveData<List<MenuItem>?>()
    val menuItems: LiveData<List<MenuItem>?> get() = _menuItems

    private val _cartItems = MutableLiveData<List<CartItem>?>()
    val cartItems: LiveData<List<CartItem>?> get() = _cartItems

    private val _cartResult = MutableLiveData<Boolean>()
    val cartResult: LiveData<Boolean> get() = _cartResult

    fun fetchMenuItems(restaurantId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val menuItemList = repository.getMenuItems(restaurantId)
                _menuItems.postValue(menuItemList)
            } catch (e: Exception) {
                _menuItems.postValue(emptyList())
            }
        }
    }

    fun fetchCartItems(restaurantId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val cartItemList = repository.getCartItems(restaurantId)
                _cartItems.postValue(cartItemList)
            } catch (e: Exception) {
                _cartItems.postValue(emptyList())
            }
        }
    }

    fun addToCart(cartItem: CartItem) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.addToCart(cartItem)
                _cartResult.postValue(true)
                fetchCartItems(cartItem.restaurantId)
            } catch (e: Exception) {
                _cartResult.postValue(false)
            }
        }
    }

    fun updateCartItem(cartItem: CartItem, context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val success = repository.updateCartItem(cartItem)
                if (success) {
                    fetchCartItems(cartItem.restaurantId)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Quantity updated", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Failed to update quantity: Item not found", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                println("Error in updateCartItem: ${e.message}")
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error updating quantity: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun deleteCartItem(cartItem: CartItem, context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val success = repository.deleteCartItem(cartItem.id)
                if (success) {
                    fetchCartItems(cartItem.restaurantId)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Item removed from cart", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Failed to remove item: Item not found", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                println("Error in deleteCartItem: ${e.message}")
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error removing item: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun clearCart(restaurantId: Int, context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val success = repository.clearCart(restaurantId)
                if (success) {
                    fetchCartItems(restaurantId)
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Cart cleared", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Failed to clear cart", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                println("Error in clearCart: ${e.message}")
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error clearing cart: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}