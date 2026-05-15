package com.smartstore.aicompanion.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.smartstore.aicompanion.data.local.dao.CartDao
import com.smartstore.aicompanion.data.local.entity.CartItemEntity

@Database(
    entities = [CartItemEntity::class],
    version = 1,
    exportSchema = true
)
abstract class SmartStoreDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
}
