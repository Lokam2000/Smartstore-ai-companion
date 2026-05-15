package com.smartstore.aicompanion.presentation.navigation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartstore.aicompanion.presentation.components.AiInsightBanner
import com.smartstore.aicompanion.presentation.components.ScreenHeader

@Composable
fun StoreNavigationScreen(viewModel: StoreNavigationViewModel = hiltViewModel()) {
    val route by viewModel.route.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            ScreenHeader(
                title = "Aisle navigation",
                subtitle = "Cart-aware routing for faster trips across the store."
            )
        }
        item {
            StoreMapCard(routeTitle = route.title, estimatedMinutes = route.estimatedMinutes)
        }
        item {
            AiInsightBanner(
                title = "Route optimizer",
                message = "Aisles are sorted from your cart contents today, with room for indoor positioning later."
            )
        }
        itemsIndexed(route.steps) { index, step ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text("${index + 1}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                    Text(step, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun StoreMapCard(routeTitle: String, estimatedMinutes: Int) {
    val pathColor = MaterialTheme.colorScheme.primary
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val points = listOf(
                Offset(size.width * 0.12f, size.height * 0.78f),
                Offset(size.width * 0.34f, size.height * 0.42f),
                Offset(size.width * 0.58f, size.height * 0.64f),
                Offset(size.width * 0.82f, size.height * 0.26f)
            )
            points.zipWithNext().forEach { (start, end) ->
                drawLine(pathColor, start, end, strokeWidth = 8f, cap = StrokeCap.Round)
            }
            points.forEach {
                drawCircle(pathColor, radius = 12f, center = it)
            }
        }
        Row(
            modifier = Modifier.align(Alignment.TopStart),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(Icons.Default.Route, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Column {
                Text(routeTitle, fontWeight = FontWeight.Bold)
                Text("$estimatedMinutes min estimated trip", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Icon(
            Icons.Default.Navigation,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}
