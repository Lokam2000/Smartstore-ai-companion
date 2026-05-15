package com.smartstore.aicompanion.domain.repository

import com.smartstore.aicompanion.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun observeCart(): Flow<List<CartItem>>
    suspend fun addProduct(productId: String)
    suspend fun decrementProduct(productId: String)
    suspend fun removeProduct(productId: String)
    suspend fun clearCart()
}
