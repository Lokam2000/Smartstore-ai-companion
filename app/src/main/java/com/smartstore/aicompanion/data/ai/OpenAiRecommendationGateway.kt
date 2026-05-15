package com.smartstore.aicompanion.data.ai

import com.smartstore.aicompanion.domain.model.Product

interface OpenAiRecommendationGateway {
    // TODO: Connect this boundary to OpenAI Responses API or a secured app backend.
    suspend fun rankProducts(promptContext: String, candidates: List<Product>): List<Product>
}
