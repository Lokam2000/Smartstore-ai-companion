package com.smartstore.aicompanion.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartstore.aicompanion.core.common.UiState
import com.smartstore.aicompanion.domain.model.Product
import com.smartstore.aicompanion.domain.repository.CartRepository
import com.smartstore.aicompanion.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {
    private val productId: String = checkNotNull(savedStateHandle["productId"])

    val uiState = productRepository.observeProduct(productId)
        .map<Product?, UiState<Product>> { product ->
            product?.let { UiState.Success(it) } ?: UiState.Error("Product not found")
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)

    fun addToCart() {
        viewModelScope.launch { cartRepository.addProduct(productId) }
    }
}
