package com.smartstore.aicompanion.data.repository

import com.smartstore.aicompanion.data.sample.FakeProductCatalog
import com.smartstore.aicompanion.domain.model.Product
import com.smartstore.aicompanion.domain.model.ProductCategory
import com.smartstore.aicompanion.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeProductRepository @Inject constructor() : ProductRepository {
    private val products = FakeProductCatalog.products

    override fun observeProducts(): Flow<List<Product>> = flowOf(products)

    override fun observeProduct(productId: String): Flow<Product?> =
        flowOf(products.firstOrNull { it.id == productId })

    override fun searchProducts(query: String, category: ProductCategory?): Flow<List<Product>> {
        val normalizedQuery = query.trim().lowercase()
        return flowOf(
            products.filter { product ->
                val matchesQuery = normalizedQuery.isBlank() ||
                    product.name.lowercase().contains(normalizedQuery) ||
                    product.brand.lowercase().contains(normalizedQuery) ||
                    product.tags.any { it.contains(normalizedQuery) }
                val matchesCategory = category == null || product.category == category
                matchesQuery && matchesCategory
            }
        )
    }
}
