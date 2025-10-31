package com.example.ea.ui.discount.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ea.data.model.DiscountItem
import com.example.ea.data.repository.PromotionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DiscountViewModel(private val repository: PromotionRepository) : ViewModel() {

    private val _discountItems = MutableLiveData<List<DiscountItem>?>()
    val discountItems: LiveData<List<DiscountItem>?> get() = _discountItems

    fun fetchDiscountItems(categoryId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val itemList = repository.getDiscountItems(categoryId)
                _discountItems.postValue(itemList)
            } catch (e: Exception) {
                _discountItems.postValue(emptyList())
            }
        }
    }
}