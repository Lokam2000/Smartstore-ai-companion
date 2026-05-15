package com.smartstore.aicompanion.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartstore.aicompanion.domain.model.CartItem
import com.smartstore.aicompanion.domain.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val subtotal: Double = 0.0,
    val estimatedSavings: Double = 0.0
)

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {
    val uiState = cartRepository.observeCart()
        .map { items ->
            CartUiState(
                items = items,
                subtotal = items.sumOf { it.lineTotal },
                estimatedSavings = items.filter { it.product.isDeal }.sumOf { it.quantity * 0.75 }
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CartUiState())

    fun increment(productId: String) {
        viewModelScope.launch { cartRepository.addProduct(productId) }
    }

    fun decrement(productId: String) {
        viewModelScope.launch { cartRepository.decrementProduct(productId) }
    }

    fun remove(productId: String) {
        viewModelScope.launch { cartRepository.removeProduct(productId) }
    }

    fun clearCart() {
        viewModelScope.launch { cartRepository.clearCart() }
    }
}
