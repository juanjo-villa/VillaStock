package com.villastock.villastock.data.local.dao

import androidx.room.*
import com.villastock.villastock.data.local.entity.ProductEntity

@Dao
interface ProductDao {

    @Insert
    suspend fun insertProduct(product: ProductEntity)

    @Query("SELECT * FROM products")
    suspend fun getAllProducts(): List<ProductEntity>
}