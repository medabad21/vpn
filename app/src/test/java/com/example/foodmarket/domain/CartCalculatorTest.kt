package com.example.foodmarket.domain

import com.example.foodmarket.data.model.CartItem
import com.example.foodmarket.data.model.Product
import org.junit.Assert.assertEquals
import org.junit.Test

class CartCalculatorTest {
    @Test
    fun calculatesCartTotal() {
        val items = listOf(
            CartItem(
                product = Product(
                    id = "p1",
                    name = "Apples",
                    categoryId = "fruits",
                    price = 2.5,
                    unit = "1 lb",
                    rating = 4.5,
                    description = ""
                ),
                quantity = 2
            ),
            CartItem(
                product = Product(
                    id = "p2",
                    name = "Bread",
                    categoryId = "bakery",
                    price = 3.0,
                    unit = "1 loaf",
                    rating = 4.7,
                    description = ""
                ),
                quantity = 1
            )
        )

        val subtotal = CartCalculator.subtotal(items)
        val total = CartCalculator.total(items, deliveryFee = 4.99)

        assertEquals(8.0, subtotal, 0.01)
        assertEquals(12.99, total, 0.01)
    }
}
