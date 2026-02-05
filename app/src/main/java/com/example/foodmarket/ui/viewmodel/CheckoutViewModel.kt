package com.example.foodmarket.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodmarket.data.model.Order
import com.example.foodmarket.data.model.OrderItem
import com.example.foodmarket.data.model.PaymentMethod
import com.example.foodmarket.data.repository.CartRepository
import com.example.foodmarket.data.repository.OrdersRepository
import com.example.foodmarket.domain.CartCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDateTime
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val ordersRepository: OrdersRepository
) : ViewModel() {
    val cartItems = cartRepository.observeCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun placeOrder(address: String, paymentMethod: PaymentMethod, deliveryFee: Double, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val items = cartItems.value
            if (items.isEmpty()) return@launch
            val subtotal = CartCalculator.subtotal(items)
            val total = CartCalculator.total(items, deliveryFee)
            val order = Order(
                id = 0,
                items = items.map {
                    OrderItem(
                        productName = it.product.name,
                        quantity = it.quantity,
                        unitPrice = it.product.price
                    )
                },
                subtotal = subtotal,
                deliveryFee = deliveryFee,
                total = total,
                placedAt = LocalDateTime.now(),
                address = address,
                paymentMethod = paymentMethod
            )
            ordersRepository.placeOrder(order)
            cartRepository.clearCart()
            onSuccess()
        }
    }
}
