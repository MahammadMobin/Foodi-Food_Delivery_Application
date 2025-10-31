package com.example.ea.ui.home.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ea.data.model.DiscountCategory
import com.example.ea.data.model.HomeFlavor
import com.example.ea.data.model.NewOnFoodi
import com.example.ea.data.model.PopularCuisine
import com.example.ea.data.model.Promotion
import com.example.ea.data.repository.PromotionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: PromotionRepository) : ViewModel() {

    private val _promotions = MutableLiveData<List<Promotion>?>()
    val promotions: LiveData<List<Promotion>?> get() = _promotions

    private val _discountCategories = MutableLiveData<List<DiscountCategory>?>()
    val discountCategories: LiveData<List<DiscountCategory>?> get() = _discountCategories

    private val _popularCuisines = MutableLiveData<List<PopularCuisine>?>()
    val popularCuisines: LiveData<List<PopularCuisine>?> get() = _popularCuisines

    private val _newOnFoodi = MutableLiveData<NewOnFoodi?>()
    val newOnFoodi: LiveData<NewOnFoodi?> get() = _newOnFoodi

    private val _homeFlavors = MutableLiveData<List<HomeFlavor>?>()
    val homeFlavors: LiveData<List<HomeFlavor>?> get() = _homeFlavors

    var isDataFetched = false

    fun fetchPromotions() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val promotionList = repository.getPromotions()
                _promotions.postValue(promotionList)
            } catch (e: Exception) {
                println("Error fetching promotions: ${e.message}")
                _promotions.postValue(emptyList())
            }
        }
    }

    fun fetchDiscountCategories() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val categories = repository.getDiscountCategories()
                _discountCategories.postValue(categories)
            } catch (e: Exception) {
                println("Error fetching discount categories: ${e.message}")
                _discountCategories.postValue(emptyList())
            }
        }
    }

    fun fetchPopularCuisines() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val cuisines = repository.getPopularCuisines()
                _popularCuisines.postValue(cuisines)
            } catch (e: Exception) {
                println("Error fetching popular cuisines: ${e.message}")
                _popularCuisines.postValue(emptyList())
            }
        }
    }

    fun fetchNewOnFoodi() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val newOnFoodiList = repository.getNewOnFoodi()
                _newOnFoodi.postValue(newOnFoodiList?.firstOrNull())
            } catch (e: Exception) {
                println("Error fetching new on Foodi: ${e.message}")
                _newOnFoodi.postValue(null)
            }
        }
    }

    fun fetchHomeFlavors() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val flavors = repository.getHomeFlavors()
                _homeFlavors.postValue(flavors)
            } catch (e: Exception) {
                println("Error fetching home flavors: ${e.message}")
                _homeFlavors.postValue(emptyList())
            }
        }
    }
}