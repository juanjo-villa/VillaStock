package com.villastock.villastock.data.repository

import com.villastock.villastock.data.local.dao.UserDao
import com.villastock.villastock.data.local.entity.UserEntity

class UserRepository(private val userDao: UserDao) {

    suspend fun register(user: UserEntity) {
        userDao.insertUser(user)
    }

    suspend fun login(email: String, password: String): UserEntity? {
        return userDao.login(email, password)
    }

    suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.getUserByEmail(email)
    }
}