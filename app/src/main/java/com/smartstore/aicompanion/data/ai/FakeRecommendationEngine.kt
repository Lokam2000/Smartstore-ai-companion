package com.smartstore.aicompanion.data.ai

import com.smartstore.aicompanion.domain.model.Product
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeRecommendationEngine @Inject constructor() {
    fun recommend(products: List<Product>, cartProductIds: List<String>): List<Product> {
        val cartTags = products
            .filter { it.id in cartProductIds }
            .flatMap { it.tags }
            .toSet()

        return products
            .filterNot { it.id in cartProductIds }
            .sortedWith(
                compareByDescending<Product> { product ->
                    product.tags.count { tag -> tag in cartTags }
                }.thenByDescending { it.isDeal }
                    .thenByDescending { it.rating }
            )
            .take(5)
    }
}
