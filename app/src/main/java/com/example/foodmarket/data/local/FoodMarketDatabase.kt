package com.example.foodmarket.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [CartEntity::class, FavoriteEntity::class, OrderEntity::class, OrderItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FoodMarketDatabase : RoomDatabase() {
    abstract fun foodMarketDao(): FoodMarketDao
}
