package com.villastock.villastock.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.villastock.villastock.data.local.entity.UserEntity
import com.villastock.villastock.data.local.dao.UserDao

import com.villastock.villastock.data.local.dao.ProductDao
import com.villastock.villastock.data.local.entity.ProductEntity

@Database(
    entities = [UserEntity::class, ProductEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    // 🔥 ESTA LÍNEA ES LA QUE TE FALTA
    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "villastock_db"
                )
                    .fallbackToDestructiveMigration() // 🔥 evita errores al cambiar versión
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}