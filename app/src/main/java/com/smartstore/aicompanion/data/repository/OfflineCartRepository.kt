package com.smartstore.aicompanion.data.repository

import com.smartstore.aicompanion.data.local.dao.CartDao
import com.smartstore.aicompanion.data.local.entity.CartItemEntity
import com.smartstore.aicompanion.data.sample.FakeProductCatalog
import com.smartstore.aicompanion.domain.model.CartItem
import com.smartstore.aicompanion.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OfflineCartRepository @Inject constructor(
    private val cartDao: CartDao
) : CartRepository {
    private val productsById = FakeProductCatalog.products.associateBy { it.id }

    override fun observeCart(): Flow<List<CartItem>> =
        cartDao.observeCart().map { entities ->
            entities.mapNotNull { entity ->
                productsById[entity.productId]?.let { product ->
                    CartItem(product = product, quantity = entity.quantity)
                }
            }
        }

    override suspend fun addProduct(productId: String) {
        val current = cartDao.getCartItem(productId)
        cartDao.upsert(
            CartItemEntity(
                productId = productId,
                quantity = (current?.quantity ?: 0) + 1
            )
        )
    }

    override suspend fun decrementProduct(productId: String) {
        val current = cartDao.getCartItem(productId) ?: return
        if (current.quantity <= 1) {
            cartDao.delete(productId)
        } else {
            cartDao.upsert(current.copy(quantity = current.quantity - 1))
        }
    }

    override suspend fun removeProduct(productId: String) {
        cartDao.delete(productId)
    }

    override suspend fun clearCart() {
        cartDao.clear()
    }
}
