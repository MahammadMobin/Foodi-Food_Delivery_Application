package com.example.ea.ui.cuisine.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ea.data.repository.PromotionRepository

class CuisineViewModelFactory(private val repository: PromotionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CuisineViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CuisineViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}