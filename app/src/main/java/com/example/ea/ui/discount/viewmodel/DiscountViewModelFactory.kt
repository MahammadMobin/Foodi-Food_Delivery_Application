package com.example.ea.ui.discount.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ea.data.repository.PromotionRepository

class DiscountViewModelFactory(private val repository: PromotionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DiscountViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DiscountViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}