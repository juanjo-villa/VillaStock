package com.villastock.villastock.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.villastock.villastock.data.local.dao.UserDao
import com.villastock.villastock.data.local.entity.UserEntity

class UserRepository(private val userDao: UserDao) {

    // 1. Inicializamos la base de datos de Firebase
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun register(user: UserEntity) {
        // 2. Guarda el usuario localmente (tu código original)
        userDao.insertUser(user)

        // 3. Prepara los datos para Firebase
        val userParaFirebase = hashMapOf(
            "nombre" to user.nombre,
            "email" to user.email,
            "password" to user.password
            // Nota: En una app real de producción las contraseñas se encriptan,
            // pero para este proyecto de aprendizaje está perfecto enviarlo así.
        )

        // 4. Envía los datos a la colección "usuarios" en la nube
        firestore.collection("usuarios").add(userParaFirebase)
    }

    suspend fun login(email: String, password: String): UserEntity? {
        return userDao.login(email, password)
    }

    suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.getUserByEmail(email)
    }
}