package com.villastock.villastock.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,
    val categoria: String,
    val precio: Double,
    val cantidad: Int,
    val descripcion: String,

    // Nueva columna para amarrar el producto al usuario que inició sesión
    val usuarioEmail: String
)