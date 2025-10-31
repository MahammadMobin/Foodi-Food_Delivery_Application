package com.example.ea.ui.offer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ea.data.repository.PromotionRepository

class OfferViewModelFactory(private val repository: PromotionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OfferViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OfferViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}