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
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodmarket.data.model.PaymentMethod
import com.example.foodmarket.domain.CartCalculator
import com.example.foodmarket.ui.components.SummaryRow
import com.example.foodmarket.ui.viewmodel.CheckoutViewModel

private const val DELIVERY_FEE = 4.99

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    paddingValues: PaddingValues,
    onBack: () -> Unit,
    onOrderPlaced: () -> Unit,
    viewModel: CheckoutViewModel = hiltViewModel()
) {
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    var address by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf(PaymentMethod.CASH) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        TopAppBar(
            title = { Text("Checkout") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Delivery address") },
            placeholder = { Text("123 Market Street") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Payment method", style = MaterialTheme.typography.titleMedium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = paymentMethod == PaymentMethod.CASH, onClick = { paymentMethod = PaymentMethod.CASH })
            Text("Cash")
            Spacer(modifier = Modifier.width(12.dp))
            RadioButton(selected = paymentMethod == PaymentMethod.CARD, onClick = { paymentMethod = PaymentMethod.CARD })
            Text("Card")
        }
        Spacer(modifier = Modifier.height(16.dp))
        val subtotal = CartCalculator.subtotal(cartItems)
        SummaryRow(label = "Subtotal", value = subtotal)
        SummaryRow(label = "Delivery fee", value = if (cartItems.isEmpty()) 0.0 else DELIVERY_FEE)
        SummaryRow(label = "Total", value = if (cartItems.isEmpty()) 0.0 else CartCalculator.total(cartItems, DELIVERY_FEE), emphasized = true)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (address.isNotBlank()) {
                    viewModel.placeOrder(address, paymentMethod, DELIVERY_FEE, onOrderPlaced)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = cartItems.isNotEmpty()
        ) {
            Text("Place order")
        }
    }
}
