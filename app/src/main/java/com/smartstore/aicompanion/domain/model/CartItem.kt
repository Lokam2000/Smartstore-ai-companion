package com.smartstore.aicompanion.domain.model

data class CartItem(
    val product: Product,
    val quantity: Int
) {
    val lineTotal: Double = product.price * quantity
}
