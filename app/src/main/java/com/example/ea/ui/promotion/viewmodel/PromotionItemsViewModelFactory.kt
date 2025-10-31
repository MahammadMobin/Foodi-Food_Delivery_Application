package com.example.ea.ui.promotion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ea.data.repository.PromotionRepository

class PromotionItemsViewModelFactory(private val repository: PromotionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PromotionItemsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PromotionItemsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}