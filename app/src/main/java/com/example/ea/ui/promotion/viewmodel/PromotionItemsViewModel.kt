package com.example.ea.ui.promotion.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ea.data.model.PromotionItem
import com.example.ea.data.repository.PromotionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PromotionItemsViewModel(private val repository: PromotionRepository) : ViewModel() {

    private val _promotionItems = MutableLiveData<List<PromotionItem>?>()
    val promotionItems: LiveData<List<PromotionItem>?> get() = _promotionItems

    fun fetchPromotionItems(promotionId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val itemList = repository.getPromotionItems(promotionId)
                _promotionItems.postValue(itemList)
            } catch (e: Exception) {
                println("Error fetching promotion items: ${e.message}")
                _promotionItems.postValue(emptyList())
            }
        }
    }
}