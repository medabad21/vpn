package com.example.foodmarket.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodmarket.data.model.Product
import com.example.foodmarket.data.repository.CartRepository
import com.example.foodmarket.data.repository.FavoritesRepository
import com.example.foodmarket.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    private val favoritesRepository: FavoritesRepository
) : ViewModel() {
    private val quantity = MutableStateFlow(1)

    fun uiState(productId: String): StateFlow<ProductDetailsUiState> {
        val product = productRepository.getProduct(productId)
        return combine(favoritesRepository.observeFavorites(), quantity) { favorites, qty ->
            ProductDetailsUiState(
                product = product,
                quantity = qty,
                isFavorite = product?.id?.let { favorites.contains(it) } ?: false
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProductDetailsUiState(product))
    }

    fun increaseQuantity() {
        quantity.value = quantity.value + 1
    }

    fun decreaseQuantity() {
        if (quantity.value > 1) {
            quantity.value = quantity.value - 1
        }
    }

    fun toggleFavorite(productId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            favoritesRepository.toggleFavorite(productId, isFavorite)
        }
    }

    fun addToCart(product: Product, qty: Int) {
        viewModelScope.launch {
            cartRepository.upsertCartItem(
                com.example.foodmarket.data.model.CartItem(product = product, quantity = qty)
            )
        }
    }
}

data class ProductDetailsUiState(
    val product: Product? = null,
    val quantity: Int = 1,
    val isFavorite: Boolean = false
)
