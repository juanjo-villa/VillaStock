package com.villastock.villastock.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.villastock.villastock.data.local.dao.ProductDao
import com.villastock.villastock.data.local.entity.ProductEntity

class ProductRepository(private val dao: ProductDao) {

    // Inicializamos la base de datos de Firebase
    private val firestore = FirebaseFirestore.getInstance()

    // Modificamos la función para que reciba el producto y el email del usuario activo
    suspend fun insert(product: ProductEntity) {
        // 1. Guarda el producto localmente en el teléfono (ya lleva el usuarioEmail incluido en el objeto)
        dao.insertProduct(product)

        // 2. Prepara los datos para Firebase incluyendo el correo del dueño
        val productParaFirebase = hashMapOf(
            "nombre" to product.nombre,
            "categoria" to product.categoria,
            "precio" to product.precio,
            "cantidad" to product.cantidad,
            "descripcion" to product.descripcion,
            "usuarioEmail" to product.usuarioEmail // <- Clave para filtrar en la nube
        )

        // 3. Envía los datos a la colección "productos" en la nube
        firestore.collection("productos").add(productParaFirebase)
    }

    // Cambiamos esta función para que pida el email y devuelva solo lo que le pertenece al usuario
    suspend fun getProductsByUser(email: String): List<ProductEntity> {
        return dao.getProductsByUser(email)
    }
}