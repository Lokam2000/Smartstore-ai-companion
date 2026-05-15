package com.smartstore.aicompanion.presentation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.smartstore.aicompanion.core.navigation.AppRoute
import com.smartstore.aicompanion.core.navigation.bottomDestinations
import com.smartstore.aicompanion.presentation.cart.CartScreen
import com.smartstore.aicompanion.presentation.details.ProductDetailsScreen
import com.smartstore.aicompanion.presentation.home.HomeScreen
import com.smartstore.aicompanion.presentation.login.LoginScreen
import com.smartstore.aicompanion.presentation.login.SplashScreen
import com.smartstore.aicompanion.presentation.navigation.StoreNavigationScreen
import com.smartstore.aicompanion.presentation.products.ProductsScreen
import com.smartstore.aicompanion.presentation.profile.ProfileScreen
import com.smartstore.aicompanion.presentation.scanner.ScannerScreen

@Composable
fun SmartStoreApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val currentRoute = currentDestination?.route
    val bottomRoutes = bottomDestinations.map { it.route }
    val showBottomBar = currentRoute in bottomRoutes ||
        currentRoute == AppRoute.Cart.route

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomDestinations.forEach { destination ->
                        val selected = currentDestination?.hierarchy?.any {
                            it.route == destination.route
                        } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(destination.icon, contentDescription = destination.label)
                            },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppRoute.Splash.route,
            modifier = Modifier.padding(padding),
            enterTransition = { fadeIn() + scaleIn(initialScale = 0.98f) },
            exitTransition = { fadeOut() },
            popEnterTransition = { fadeIn() },
            popExitTransition = { fadeOut() }
        ) {
            composable(AppRoute.Splash.route) {
                SplashScreen(
                    onFinished = {
                        navController.navigate(AppRoute.Login.route) {
                            popUpTo(AppRoute.Splash.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(AppRoute.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(AppRoute.Home.route) {
                            popUpTo(AppRoute.Login.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(AppRoute.Home.route) {
                HomeScreen(
                    onViewProducts = { navController.navigate(AppRoute.Products.route) },
                    onOpenProduct = { navController.navigate(AppRoute.ProductDetails.create(it)) },
                    onOpenCart = { navController.navigate(AppRoute.Cart.route) }
                )
            }
            composable(AppRoute.Products.route) {
                ProductsScreen(
                    onOpenProduct = { navController.navigate(AppRoute.ProductDetails.create(it)) }
                )
            }
            composable(AppRoute.Cart.route) {
                CartScreen(onShopMore = { navController.navigate(AppRoute.Products.route) })
            }
            composable(AppRoute.Scanner.route) {
                ScannerScreen()
            }
            composable(AppRoute.StoreMap.route) {
                StoreNavigationScreen()
            }
            composable(AppRoute.Profile.route) {
                ProfileScreen()
            }
            composable(
                route = AppRoute.ProductDetails.route,
                arguments = listOf(navArgument("productId") { type = NavType.StringType })
            ) {
                ProductDetailsScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
