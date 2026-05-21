package com.villastock.villastock.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.villastock.villastock.data.local.dao.ProductDao
import com.villastock.villastock.data.local.entity.ProductEntity

class ProductRepository(private val dao: ProductDao) {

    // Inicializamos la base de datos de Firebase
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun insert(product: ProductEntity) {
        // 1. Guarda el producto localmente en el teléfono (tu código original)
        dao.insertProduct(product)

        // 2. Prepara los datos para Firebase
        val productParaFirebase = hashMapOf(
            "nombre" to product.nombre,
            "categoria" to product.categoria,
            "precio" to product.precio,
            "cantidad" to product.cantidad,
            "descripcion" to product.descripcion
        )

        // 3. Envía los datos a la colección "productos" en la nube
        firestore.collection("productos").add(productParaFirebase)
    }

    suspend fun getAll(): List<ProductEntity> {
        return dao.getAllProducts()
    }
}