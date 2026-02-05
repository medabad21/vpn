package com.example.foodmarket.data.model

import java.time.LocalDateTime

data class Category(
    val id: String,
    val name: String
)

data class Product(
    val id: String,
    val name: String,
    val categoryId: String,
    val price: Double,
    val unit: String,
    val rating: Double,
    val description: String
)

data class CartItem(
    val product: Product,
    val quantity: Int
)

data class OrderItem(
    val productName: String,
    val quantity: Int,
    val unitPrice: Double
)

data class Order(
    val id: Long,
    val items: List<OrderItem>,
    val subtotal: Double,
    val deliveryFee: Double,
    val total: Double,
    val placedAt: LocalDateTime,
    val address: String,
    val paymentMethod: PaymentMethod
)

enum class PaymentMethod {
    CASH, CARD
}
