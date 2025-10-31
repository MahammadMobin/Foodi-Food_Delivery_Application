package com.example.ea.ui.cuisine.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ea.data.model.FoodItem
import com.example.ea.data.repository.PromotionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CuisineViewModel(private val repository: PromotionRepository) : ViewModel() {

    private val _foods = MutableLiveData<List<FoodItem>?>()
    val foods: LiveData<List<FoodItem>?> get() = _foods

    fun fetchFoodsByCategory(category: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val foodItems = repository.getFoodsByCategory(category)
                _foods.postValue(foodItems)
            } catch (e: Exception) {
                _foods.postValue(emptyList())
            }
        }
    }
}