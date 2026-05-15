package com.smartstore.aicompanion.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartstore.aicompanion.domain.model.Product
import com.smartstore.aicompanion.domain.model.ProductCategory
import com.smartstore.aicompanion.domain.repository.CartRepository
import com.smartstore.aicompanion.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProductsUiState(
    val query: String = "",
    val selectedCategory: ProductCategory? = null,
    val products: List<Product> = emptyList()
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {
    private val query = MutableStateFlow("")
    private val category = MutableStateFlow<ProductCategory?>(null)

    val uiState: StateFlow<ProductsUiState> = combine(query, category, ::Pair)
        .flatMapLatest { (currentQuery, currentCategory) ->
            productRepository.searchProducts(currentQuery, currentCategory)
        }
        .combine(query) { products, currentQuery -> products to currentQuery }
        .combine(category) { (products, currentQuery), currentCategory ->
            ProductsUiState(currentQuery, currentCategory, products)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProductsUiState())

    fun updateQuery(value: String) {
        query.value = value
    }

    fun selectCategory(value: ProductCategory?) {
        category.update { if (it == value) null else value }
    }

    fun addProduct(productId: String) {
        viewModelScope.launch { cartRepository.addProduct(productId) }
    }
}
