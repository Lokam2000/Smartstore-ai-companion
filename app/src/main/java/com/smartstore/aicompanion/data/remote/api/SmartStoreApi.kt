package com.smartstore.aicompanion.data.remote.api

import com.smartstore.aicompanion.data.remote.dto.ProductDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SmartStoreApi {
    // TODO: Replace fake/local products with GraphQL-backed product search or REST catalog endpoints.
    @GET("products")
    suspend fun searchProducts(@Query("query") query: String): List<ProductDto>
}
