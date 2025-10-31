package com.example.ea.ui.offer.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ea.data.model.OfferItem
import com.example.ea.data.repository.PromotionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class OfferViewModel(private val repository: PromotionRepository) : ViewModel() {

    private val _offerItems = MutableLiveData<List<OfferItem>?>()
    val offerItems: LiveData<List<OfferItem>?> get() = _offerItems

    fun fetchOfferItems() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val itemList = repository.getOfferItems()
                _offerItems.postValue(itemList)
            } catch (e: Exception) {
                println("Error fetching offer items: ${e.message}")
                _offerItems.postValue(emptyList())
            }
        }
    }
}