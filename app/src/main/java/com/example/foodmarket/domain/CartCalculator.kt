package com.example.foodmarket.domain

import com.example.foodmarket.data.model.CartItem

object CartCalculator {
    fun subtotal(items: List<CartItem>): Double {
        return items.sumOf { it.product.price * it.quantity }
    }

    fun total(items: List<CartItem>, deliveryFee: Double): Double {
        return subtotal(items) + deliveryFee
    }
}
