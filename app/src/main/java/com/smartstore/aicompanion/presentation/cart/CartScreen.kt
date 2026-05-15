package com.smartstore.aicompanion.presentation.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartstore.aicompanion.domain.model.CartItem
import com.smartstore.aicompanion.presentation.components.AiInsightBanner
import com.smartstore.aicompanion.presentation.components.EmptyState
import com.smartstore.aicompanion.presentation.components.MetricPill
import com.smartstore.aicompanion.presentation.components.ProductImageBadge
import com.smartstore.aicompanion.presentation.components.ScreenHeader
import com.smartstore.aicompanion.presentation.components.asCurrency

@Composable
fun CartScreen(
    onShopMore: () -> Unit,
    viewModel: CartViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 18.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            ScreenHeader(
                title = "Smart cart",
                subtitle = "Offline cart, AI savings hints, and checkout-ready item totals."
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricPill("Subtotal", state.subtotal.asCurrency(), Modifier.weight(1f))
                MetricPill("AI savings", state.estimatedSavings.asCurrency(), Modifier.weight(1f))
            }
        }

        if (state.items.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                EmptyState(
                    title = "Your smart cart is empty",
                    message = "Browse products to build an offline-ready trip basket.",
                    actionLabel = "Browse products",
                    onActionClick = onShopMore
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    AiInsightBanner(
                        title = "Cart intelligence",
                        message = "Deals in your basket are contributing ${state.estimatedSavings.asCurrency()} in estimated savings."
                    )
                }
                items(state.items, key = { it.product.id }) { item ->
                    CartItemCard(
                        item = item,
                        onIncrement = { viewModel.increment(item.product.id) },
                        onDecrement = { viewModel.decrement(item.product.id) },
                        onRemove = { viewModel.remove(item.product.id) }
                    )
                }
                item {
                    Button(onClick = onShopMore, modifier = Modifier.fillMaxWidth()) {
                        Text("Continue shopping")
                    }
                    OutlinedButton(onClick = viewModel::clearCart, modifier = Modifier.fillMaxWidth()) {
                        Text("Clear cart")
                    }
                }
            }
        }
    }
}

@Composable
private fun CartItemCard(
    item: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductImageBadge(product = item.product)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
            ) {
                Text(item.product.name, fontWeight = FontWeight.SemiBold)
                Text("${item.quantity} x ${item.product.price.asCurrency()}")
                Text("Aisle ${item.product.aisle}", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onDecrement) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease ${item.product.name}")
                    }
                    Text("${item.quantity}", fontWeight = FontWeight.Bold)
                    IconButton(onClick = onIncrement) {
                        Icon(Icons.Default.Add, contentDescription = "Increase ${item.product.name}")
                    }
                }
            }
            IconButton(onClick = onRemove) {
                Icon(Icons.Default.Delete, contentDescription = "Remove ${item.product.name}")
            }
        }
    }
}
