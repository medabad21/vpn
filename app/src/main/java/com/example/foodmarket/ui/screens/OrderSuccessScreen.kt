package com.example.foodmarket.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun OrderSuccessScreen(
    paddingValues: PaddingValues,
    onContinueShopping: () -> Unit,
    onOrders: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Order placed!", style = MaterialTheme.typography.headlineMedium)
        Text("Your groceries are on the way.")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onContinueShopping) {
            Text("Continue shopping")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onOrders) {
            Text("View orders")
        }
    }
}
