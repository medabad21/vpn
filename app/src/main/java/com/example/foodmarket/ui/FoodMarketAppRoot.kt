package com.example.foodmarket.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.foodmarket.navigation.Screen
import com.example.foodmarket.ui.screens.CartScreen
import com.example.foodmarket.ui.screens.CheckoutScreen
import com.example.foodmarket.ui.screens.HomeScreen
import com.example.foodmarket.ui.screens.OrderSuccessScreen
import com.example.foodmarket.ui.screens.OrdersScreen
import com.example.foodmarket.ui.screens.ProductDetailsScreen
import com.example.foodmarket.ui.screens.ProfileScreen
import com.example.foodmarket.ui.screens.SplashScreen

@Composable
fun FoodMarketAppRoot() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(onFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                })
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    paddingValues = paddingValues,
                    onProductClick = { navController.navigate(Screen.ProductDetails.createRoute(it)) },
                    onCartClick = { navController.navigate(Screen.Cart.route) },
                    onOrdersClick = { navController.navigate(Screen.Orders.route) },
                    onProfileClick = { navController.navigate(Screen.Profile.route) },
                    snackbarHostState = snackbarHostState
                )
            }
            composable(Screen.ProductDetails.route) { backStackEntry ->
                val productId = backStackEntry.arguments?.getString("productId").orEmpty()
                ProductDetailsScreen(
                    paddingValues = paddingValues,
                    productId = productId,
                    onBack = { navController.popBackStack() },
                    onCartClick = { navController.navigate(Screen.Cart.route) },
                    snackbarHostState = snackbarHostState
                )
            }
            composable(Screen.Cart.route) {
                CartScreen(
                    paddingValues = paddingValues,
                    onBack = { navController.popBackStack() },
                    onCheckout = { navController.navigate(Screen.Checkout.route) },
                    snackbarHostState = snackbarHostState
                )
            }
            composable(Screen.Checkout.route) {
                CheckoutScreen(
                    paddingValues = paddingValues,
                    onBack = { navController.popBackStack() },
                    onOrderPlaced = { navController.navigate(Screen.OrderSuccess.route) }
                )
            }
            composable(Screen.OrderSuccess.route) {
                OrderSuccessScreen(
                    paddingValues = paddingValues,
                    onContinueShopping = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    },
                    onOrders = { navController.navigate(Screen.Orders.route) }
                )
            }
            composable(Screen.Orders.route) {
                OrdersScreen(
                    paddingValues = paddingValues,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    paddingValues = paddingValues,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
