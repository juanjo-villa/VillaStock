package com.villastock.villastock.data.repository

import com.villastock.villastock.data.local.dao.ProductDao
import com.villastock.villastock.data.local.entity.ProductEntity

class ProductRepository(private val dao: ProductDao) {

    suspend fun insert(product: ProductEntity) {
        dao.insertProduct(product)
    }

    suspend fun getAll(): List<ProductEntity> {
        return dao.getAllProducts()
    }
}