package com.example.foodmarket.data.repository

import com.example.foodmarket.data.local.FakeDataSource
import com.example.foodmarket.data.local.FavoriteEntity
import com.example.foodmarket.data.local.FoodMarketDao
import com.example.foodmarket.data.local.OrderEntity
import com.example.foodmarket.data.local.OrderItemEntity
import com.example.foodmarket.data.local.OrderWithItems
import com.example.foodmarket.data.local.SettingsDataStore
import com.example.foodmarket.data.model.CartItem
import com.example.foodmarket.data.model.Category
import com.example.foodmarket.data.model.Order
import com.example.foodmarket.data.model.OrderItem
import com.example.foodmarket.data.model.PaymentMethod
import com.example.foodmarket.data.model.Product
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepository {
    fun getCategories(): List<Category> = FakeDataSource.categories

    fun getProducts(): List<Product> = FakeDataSource.products

    fun getProduct(productId: String): Product? = FakeDataSource.products.firstOrNull { it.id == productId }
}

class CartRepository(private val dao: FoodMarketDao) {
    fun observeCartItems(): Flow<List<CartItem>> = dao.observeCartItems().map { entities ->
        entities.map {
            CartItem(
                product = Product(
                    id = it.productId,
                    name = it.name,
                    categoryId = "",
                    price = it.price,
                    unit = it.unit,
                    rating = 0.0,
                    description = ""
                ),
                quantity = it.quantity
            )
        }
    }

    suspend fun upsertCartItem(item: CartItem) {
        dao.upsertCartItem(
            com.example.foodmarket.data.local.CartEntity(
                productId = item.product.id,
                name = item.product.name,
                price = item.product.price,
                unit = item.product.unit,
                quantity = item.quantity
            )
        )
    }

    suspend fun removeCartItem(productId: String) = dao.deleteCartItem(productId)

    suspend fun clearCart() = dao.clearCart()
}

class FavoritesRepository(private val dao: FoodMarketDao) {
    fun observeFavorites(): Flow<Set<String>> = dao.observeFavorites().map { favorites ->
        favorites.map { it.productId }.toSet()
    }

    suspend fun toggleFavorite(productId: String, isFavorite: Boolean) {
        if (isFavorite) {
            dao.addFavorite(FavoriteEntity(productId))
        } else {
            dao.removeFavorite(productId)
        }
    }
}

class OrdersRepository(private val dao: FoodMarketDao) {
    private val formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME

    fun observeOrders(): Flow<List<Order>> = dao.observeOrders().map { list ->
        list.map { it.toDomain(formatter) }
    }

    suspend fun placeOrder(order: Order): Long {
        val orderId = dao.insertOrder(
            OrderEntity(
                subtotal = order.subtotal,
                deliveryFee = order.deliveryFee,
                total = order.total,
                placedAt = order.placedAt.format(formatter),
                address = order.address,
                paymentMethod = order.paymentMethod.name
            )
        )
        val items = order.items.map {
            OrderItemEntity(
                orderId = orderId,
                productName = it.productName,
                quantity = it.quantity,
                unitPrice = it.unitPrice
            )
        }
        dao.insertOrderItems(items)
        return orderId
    }

    private fun OrderWithItems.toDomain(formatter: DateTimeFormatter): Order {
        return Order(
            id = order.id,
            items = items.map {
                OrderItem(
                    productName = it.productName,
                    quantity = it.quantity,
                    unitPrice = it.unitPrice
                )
            },
            subtotal = order.subtotal,
            deliveryFee = order.deliveryFee,
            total = order.total,
            placedAt = LocalDateTime.parse(order.placedAt, formatter),
            address = order.address,
            paymentMethod = PaymentMethod.valueOf(order.paymentMethod)
        )
    }
}

class SettingsRepository(private val dataStore: SettingsDataStore) {
    val darkMode: Flow<Boolean> = dataStore.darkMode

    suspend fun setDarkMode(enabled: Boolean) = dataStore.setDarkMode(enabled)
}
