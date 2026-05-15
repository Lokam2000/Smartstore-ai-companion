package com.smartstore.aicompanion.presentation.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartstore.aicompanion.core.common.UiState
import com.smartstore.aicompanion.presentation.components.AiInsightBanner
import com.smartstore.aicompanion.presentation.components.EmptyState
import com.smartstore.aicompanion.presentation.components.ErrorState
import com.smartstore.aicompanion.presentation.components.MetricPill
import com.smartstore.aicompanion.presentation.components.ProductCard
import com.smartstore.aicompanion.presentation.components.ScreenHeader
import com.smartstore.aicompanion.presentation.components.SectionHeader
import com.smartstore.aicompanion.presentation.components.asCurrency

@Composable
fun HomeScreen(
    onViewProducts: () -> Unit,
    onOpenProduct: (String) -> Unit,
    onOpenCart: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    when (val value = state) {
        UiState.Loading -> Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) { CircularProgressIndicator() }

        is UiState.Error -> ErrorState(value.message)
        is UiState.Success -> HomeContent(
            dashboard = value.data,
            onViewProducts = onViewProducts,
            onOpenProduct = onOpenProduct,
            onOpenCart = onOpenCart,
            onAddProduct = viewModel::addProduct
        )
    }
}

@Composable
private fun HomeContent(
    dashboard: HomeDashboard,
    onViewProducts: () -> Unit,
    onOpenProduct: (String) -> Unit,
    onOpenCart: () -> Unit,
    onAddProduct: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            ScreenHeader(
                title = "Good morning, Maya",
                subtitle = "Smart picks, faster routes, and cart savings for today's trip."
            )
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                MetricPill("Cart", "${dashboard.cartItems.sumOf { it.quantity }} items", Modifier.weight(1f))
                MetricPill("Trip total", dashboard.total.asCurrency(), Modifier.weight(1f))
                MetricPill("Deals", "${dashboard.featured.size}", Modifier.weight(1f))
            }
        }
        item {
            AiInsightBanner(
                title = "AI trip optimizer",
                message = "Recommendations are ranked from your cart tags, deals, ratings, and aisle proximity.",
                actionLabel = "Cart",
                onActionClick = onOpenCart
            )
        }
        item {
            SectionHeader("Featured deals", "All products", onViewProducts)
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(dashboard.featured, key = { it.id }) { product ->
                    ProductCard(
                        product = product,
                        onClick = { onOpenProduct(product.id) },
                        onAddClick = { onAddProduct(product.id) },
                        modifier = Modifier.width(340.dp)
                    )
                }
            }
        }
        item {
            SectionHeader("Recommended for this basket")
        }
        item {
            AnimatedVisibility(visible = dashboard.recommendations.isEmpty()) {
                EmptyState(
                    title = "No recommendations yet",
                    message = "Add a product to your cart and SmartStore will rank nearby add-ons."
                )
            }
        }
        items(dashboard.recommendations, key = { it.id }) { product ->
            ProductCard(
                product = product,
                onClick = { onOpenProduct(product.id) },
                onAddClick = { onAddProduct(product.id) }
            )
        }
    }
}
