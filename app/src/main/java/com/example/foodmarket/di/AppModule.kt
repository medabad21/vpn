package com.example.foodmarket.di

import android.content.Context
import androidx.room.Room
import com.example.foodmarket.data.local.FoodMarketDatabase
import com.example.foodmarket.data.local.SettingsDataStore
import com.example.foodmarket.data.repository.CartRepository
import com.example.foodmarket.data.repository.FavoritesRepository
import com.example.foodmarket.data.repository.OrdersRepository
import com.example.foodmarket.data.repository.ProductRepository
import com.example.foodmarket.data.repository.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FoodMarketDatabase {
        return Room.databaseBuilder(
            context,
            FoodMarketDatabase::class.java,
            "food_market.db"
        ).build()
    }

    @Provides
    fun provideDao(database: FoodMarketDatabase) = database.foodMarketDao()

    @Provides
    @Singleton
    fun provideProductRepository(): ProductRepository = ProductRepository()

    @Provides
    @Singleton
    fun provideCartRepository(database: FoodMarketDatabase): CartRepository =
        CartRepository(database.foodMarketDao())

    @Provides
    @Singleton
    fun provideFavoritesRepository(database: FoodMarketDatabase): FavoritesRepository =
        FavoritesRepository(database.foodMarketDao())

    @Provides
    @Singleton
    fun provideOrdersRepository(database: FoodMarketDatabase): OrdersRepository =
        OrdersRepository(database.foodMarketDao())

    @Provides
    @Singleton
    fun provideSettingsDataStore(@ApplicationContext context: Context): SettingsDataStore =
        SettingsDataStore(context)

    @Provides
    @Singleton
    fun provideSettingsRepository(dataStore: SettingsDataStore): SettingsRepository =
        SettingsRepository(dataStore)
}
