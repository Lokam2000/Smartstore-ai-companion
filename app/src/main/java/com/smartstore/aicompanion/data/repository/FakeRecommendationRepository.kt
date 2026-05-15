package com.smartstore.aicompanion.data.repository

import com.smartstore.aicompanion.data.ai.FakeRecommendationEngine
import com.smartstore.aicompanion.data.sample.FakeProductCatalog
import com.smartstore.aicompanion.domain.model.Product
import com.smartstore.aicompanion.domain.repository.RecommendationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeRecommendationRepository @Inject constructor(
    private val engine: FakeRecommendationEngine
) : RecommendationRepository {
    override fun observeRecommendations(cartProductIds: List<String>): Flow<List<Product>> =
        flowOf(engine.recommend(FakeProductCatalog.products, cartProductIds))
}
