package com.smartstore.aicompanion.domain.repository

import com.smartstore.aicompanion.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface RecommendationRepository {
    fun observeRecommendations(cartProductIds: List<String>): Flow<List<Product>>
}
