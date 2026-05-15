package com.smartstore.aicompanion.core.di

import android.content.Context
import androidx.room.Room
import com.smartstore.aicompanion.data.local.dao.CartDao
import com.smartstore.aicompanion.data.local.database.SmartStoreDatabase
import com.smartstore.aicompanion.data.repository.FakeProductRepository
import com.smartstore.aicompanion.data.repository.FakeRecommendationRepository
import com.smartstore.aicompanion.data.repository.FakeUserRepository
import com.smartstore.aicompanion.data.repository.OfflineCartRepository
import com.smartstore.aicompanion.domain.repository.CartRepository
import com.smartstore.aicompanion.domain.repository.ProductRepository
import com.smartstore.aicompanion.domain.repository.RecommendationRepository
import com.smartstore.aicompanion.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindProductRepository(repository: FakeProductRepository): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCartRepository(repository: OfflineCartRepository): CartRepository

    @Binds
    @Singleton
    abstract fun bindRecommendationRepository(repository: FakeRecommendationRepository): RecommendationRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(repository: FakeUserRepository): UserRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SmartStoreDatabase =
        Room.databaseBuilder(
            context,
            SmartStoreDatabase::class.java,
            "smart_store.db"
        ).build()

    @Provides
    fun provideCartDao(database: SmartStoreDatabase): CartDao = database.cartDao()
}
