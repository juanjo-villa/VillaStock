package com.villastock.villastock.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.villastock.villastock.data.local.entity.ProductEntity
import com.villastock.villastock.data.repository.ProductRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateListOf

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {

    var products = mutableStateListOf<ProductEntity>()

    // Modificamos para recibir el email del usuario logueado al cargar la lista
    fun loadProducts(email: String) {
        viewModelScope.launch {
            products.clear()
            // Llamamos a la nueva función filtrada del repositorio
            products.addAll(repository.getProductsByUser(email))
        }
    }

    // La función addProduct queda igual, ya que el ProductEntity que recibe
    // desde la vista ya traerá el campo usuarioEmail asignado
    fun addProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.insert(product)
        }
    }
}