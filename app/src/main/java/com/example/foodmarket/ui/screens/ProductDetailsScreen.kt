package com.example.foodmarket.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodmarket.ui.components.QuantitySelector
import com.example.foodmarket.ui.viewmodel.ProductDetailsViewModel
import kotlinx.coroutines.launch

@Composable
fun ProductDetailsScreen(
    paddingValues: PaddingValues,
    productId: String,
    onBack: () -> Unit,
    onCartClick: () -> Unit,
    snackbarHostState: SnackbarHostState,
    viewModel: ProductDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState(productId).collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val product = uiState.product

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Row {
                IconButton(onClick = {
                    product?.let {
                        val nextFavorite = !uiState.isFavorite
                        viewModel.toggleFavorite(it.id, nextFavorite)
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                if (nextFavorite) "Added to favorites" else "Removed from favorites"
                            )
                        }
                    }
                }) {
                    Icon(
                        imageVector = if (uiState.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite"
                    )
                }
                IconButton(onClick = onCartClick) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                }
            }
        }
        if (product == null) {
            Spacer(modifier = Modifier.height(32.dp))
            Text("Product not found.")
            return
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(listOf("Image 1", "Image 2", "Image 3")) { label ->
                Box(
                    modifier = Modifier
                        .height(160.dp)
                        .width(240.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(product.name, style = MaterialTheme.typography.headlineSmall)
        Text("${'$'}${product.price} • ${product.unit}", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(product.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))
        QuantitySelector(
            quantity = uiState.quantity,
            onIncrease = viewModel::increaseQuantity,
            onDecrease = viewModel::decreaseQuantity
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                viewModel.addToCart(product, uiState.quantity)
                scope.launch { snackbarHostState.showSnackbar("Added to cart") }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add to cart")
        }
    }
}
