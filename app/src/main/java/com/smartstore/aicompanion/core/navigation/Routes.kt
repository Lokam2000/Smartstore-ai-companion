package com.smartstore.aicompanion.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppRoute(val route: String) {
    data object Splash : AppRoute("splash")
    data object Login : AppRoute("login")
    data object Home : AppRoute("home")
    data object Products : AppRoute("products")
    data object Cart : AppRoute("cart")
    data object Scanner : AppRoute("scanner")
    data object StoreMap : AppRoute("store_map")
    data object Profile : AppRoute("profile")
    data object ProductDetails : AppRoute("product/{productId}") {
        fun create(productId: String) = "product/$productId"
    }
}

data class BottomDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
)

val bottomDestinations = listOf(
    BottomDestination(AppRoute.Home.route, "Home", Icons.Default.Home),
    BottomDestination(AppRoute.Products.route, "Products", Icons.Default.Inventory2),
    BottomDestination(AppRoute.Scanner.route, "Scan", Icons.Default.QrCodeScanner),
    BottomDestination(AppRoute.StoreMap.route, "Aisles", Icons.Default.Map),
    BottomDestination(AppRoute.Profile.route, "Profile", Icons.Default.Person)
)
