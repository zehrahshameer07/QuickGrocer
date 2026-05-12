package com.oceanx.grocery.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.oceanx.grocery.data.model.Product
import com.oceanx.grocery.data.repository.ProductRepository

class HomeViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _categories = MutableLiveData<List<String>>()
    val categories: LiveData<List<String>> = _categories

    private var currentQuery = ""
    private var currentCategory = "All"

    init {
        _products.value = ProductRepository.allProducts
        _categories.value = ProductRepository.categories
    }

    fun search(query: String) {
        currentQuery = query
        applyFilter()
    }

    fun filterByCategory(category: String) {
        currentCategory = category
        applyFilter()
    }

    private fun applyFilter() {
        _products.value = ProductRepository.searchAndFilter(currentQuery, currentCategory)
    }
}
