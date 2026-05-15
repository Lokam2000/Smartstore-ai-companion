package com.smartstore.aicompanion.data.remote.dto

data class ProductDto(
    val id: String,
    val name: String,
    val brand: String,
    val category: String,
    val price: Double,
    val aisle: String
)
