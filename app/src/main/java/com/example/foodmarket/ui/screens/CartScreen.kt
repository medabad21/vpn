package com.example.foodmarket.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.foodmarket.ui.components.SummaryRow
import com.example.foodmarket.ui.viewmodel.CartViewModel
import kotlinx.coroutines.launch

@Composable
fun CartScreen(
    paddingValues: PaddingValues,
    onBack: () -> Unit,
    onCheckout: () -> Unit,
    snackbarHostState: SnackbarHostState,
    viewModel: CartViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Text("Your Cart", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(12.dp))
        if (uiState.items.isEmpty()) {
            Text("Your cart is empty. Add fresh items from Home.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(uiState.items) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Text(item.product.name, style = MaterialTheme.typography.titleMedium)
                                    Text("${'$'}${item.product.price} • ${item.product.unit}")
                                }
                                IconButton(onClick = {
                                    viewModel.removeItem(item.product.id)
                                    scope.launch { snackbarHostState.showSnackbar("Removed from cart") }
                                }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Remove")
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            QuantitySelector(
                                quantity = item.quantity,
                                onIncrease = { viewModel.updateQuantity(item, item.quantity + 1) },
                                onDecrease = {
                                    if (item.quantity > 1) {
                                        viewModel.updateQuantity(item, item.quantity - 1)
                                    }
                                }
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            SummaryRow(label = "Subtotal", value = uiState.subtotal)
            SummaryRow(label = "Delivery fee", value = uiState.deliveryFee)
            SummaryRow(label = "Total", value = uiState.total, emphasized = true)
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onCheckout, modifier = Modifier.fillMaxWidth()) {
                Text("Proceed to checkout")
            }
        }
    }
}
