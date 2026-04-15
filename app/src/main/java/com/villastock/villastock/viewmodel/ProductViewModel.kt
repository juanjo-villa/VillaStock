package com.villastock.villastock.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.villastock.villastock.data.local.entity.ProductEntity
import com.villastock.villastock.data.repository.ProductRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateListOf

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {

    var products = mutableStateListOf<ProductEntity>()

    fun loadProducts() {
        viewModelScope.launch {
            products.clear()
            products.addAll(repository.getAll())
        }
    }

    fun addProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.insert(product)
        }
    }
}