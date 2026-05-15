package com.smartstore.aicompanion.domain.model

data class Product(
    val id: String,
    val name: String,
    val brand: String,
    val category: ProductCategory,
    val price: Double,
    val rating: Double,
    val aisle: String,
    val shelf: String,
    val inventoryCount: Int,
    val imageEmoji: String,
    val description: String,
    val tags: List<String>,
    val nutritionScore: String,
    val isDeal: Boolean = false
)

enum class ProductCategory(val label: String) {
    Fresh("Fresh"),
    Pantry("Pantry"),
    Dairy("Dairy"),
    Frozen("Frozen"),
    Wellness("Wellness"),
    Household("Household"),
    Snacks("Snacks")
}
