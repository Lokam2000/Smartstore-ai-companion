package com.smartstore.aicompanion.domain.usecase

import com.smartstore.aicompanion.domain.model.AisleRoute
import com.smartstore.aicompanion.domain.model.CartItem
import javax.inject.Inject

class GetAisleRouteUseCase @Inject constructor() {
    operator fun invoke(cartItems: List<CartItem>): AisleRoute {
        val aisles = cartItems
            .map { it.product.aisle }
            .distinct()
            .sorted()

        val steps = if (aisles.isEmpty()) {
            listOf("Add products to your cart to generate an optimized store route.")
        } else {
            buildList {
                add("Enter through the north doors and pick up a smart cart.")
                aisles.forEachIndexed { index, aisle ->
                    add("${index + 1}. Visit aisle $aisle for nearby cart items.")
                }
                add("Review substitutions and checkout at Express Lane 2.")
            }
        }

        return AisleRoute(
            title = if (aisles.isEmpty()) "Route waiting for cart items" else "Optimized ${aisles.size}-aisle route",
            steps = steps,
            estimatedMinutes = (aisles.size * 3).coerceAtLeast(2)
        )
    }
}
