package com.villastock.villastock.data.local.dao

import androidx.room.*
import com.villastock.villastock.data.local.entity.ProductEntity

@Dao
interface ProductDao {

    @Insert
    suspend fun insertProduct(product: ProductEntity)

    // Modificamos esta consulta para filtrar los productos por el email del usuario logueado
    @Query("SELECT * FROM products WHERE usuarioEmail = :email")
    suspend fun getProductsByUser(email: String): List<ProductEntity>
}