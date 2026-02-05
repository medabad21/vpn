package com.example.foodmarket.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodmarket.data.model.CartItem
import com.example.foodmarket.data.repository.CartRepository
import com.example.foodmarket.domain.CartCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val DELIVERY_FEE = 4.99

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {
    val uiState: StateFlow<CartUiState> = cartRepository.observeCartItems()
        .map { items ->
            val subtotal = CartCalculator.subtotal(items)
            CartUiState(
                items = items,
                subtotal = subtotal,
                deliveryFee = if (items.isEmpty()) 0.0 else DELIVERY_FEE,
                total = if (items.isEmpty()) 0.0 else CartCalculator.total(items, DELIVERY_FEE)
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CartUiState())

    fun updateQuantity(item: CartItem, quantity: Int) {
        viewModelScope.launch {
            cartRepository.upsertCartItem(item.copy(quantity = quantity))
        }
    }

    fun removeItem(productId: String) {
        viewModelScope.launch {
            cartRepository.removeCartItem(productId)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }
}

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val subtotal: Double = 0.0,
    val deliveryFee: Double = 0.0,
    val total: Double = 0.0
)
