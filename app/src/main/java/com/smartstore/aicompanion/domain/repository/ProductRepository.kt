package com.smartstore.aicompanion.domain.repository

import com.smartstore.aicompanion.domain.model.Product
import com.smartstore.aicompanion.domain.model.ProductCategory
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun observeProducts(): Flow<List<Product>>
    fun observeProduct(productId: String): Flow<Product?>
    fun searchProducts(query: String, category: ProductCategory?): Flow<List<Product>>
}
