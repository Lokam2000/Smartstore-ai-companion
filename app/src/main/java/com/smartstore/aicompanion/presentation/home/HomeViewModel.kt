package com.smartstore.aicompanion.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartstore.aicompanion.core.common.UiState
import com.smartstore.aicompanion.domain.model.CartItem
import com.smartstore.aicompanion.domain.model.Product
import com.smartstore.aicompanion.domain.repository.CartRepository
import com.smartstore.aicompanion.domain.repository.ProductRepository
import com.smartstore.aicompanion.domain.repository.RecommendationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.ExperimentalCoroutinesApi

data class HomeDashboard(
    val featured: List<Product>,
    val recommendations: List<Product>,
    val cartItems: List<CartItem>,
    val total: Double
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    recommendationRepository: RecommendationRepository
) : ViewModel() {
    private val cartFlow = cartRepository.observeCart()

    val uiState = combine(
        productRepository.observeProducts(),
        cartFlow,
        cartFlow.flatMapLatest { cartItems ->
            recommendationRepository.observeRecommendations(cartItems.map { it.product.id })
        }
    ) { products, cartItems, recommendations ->
        UiState.Success(
            HomeDashboard(
                featured = products.filter { it.isDeal }.take(4),
                recommendations = recommendations,
                cartItems = cartItems,
                total = cartItems.sumOf { it.lineTotal }
            )
        ) as UiState<HomeDashboard>
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)

    fun addProduct(productId: String) {
        viewModelScope.launch {
            cartRepository.addProduct(productId)
        }
    }
}
