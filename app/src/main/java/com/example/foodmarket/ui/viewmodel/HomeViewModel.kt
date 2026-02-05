package com.example.foodmarket.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodmarket.data.model.Category
import com.example.foodmarket.data.model.Product
import com.example.foodmarket.data.repository.CartRepository
import com.example.foodmarket.data.repository.FavoritesRepository
import com.example.foodmarket.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    private val favoritesRepository: FavoritesRepository
) : ViewModel() {
    private val selectedCategory = MutableStateFlow("all")
    private val searchQuery = MutableStateFlow("")
    private val isLoading = MutableStateFlow(true)

    val categories: List<Category> = productRepository.getCategories()

    val uiState: StateFlow<HomeUiState> = combine(
        favoritesRepository.observeFavorites(),
        selectedCategory,
        searchQuery,
        isLoading
    ) { favorites, categoryId, query, loading ->
        val products = productRepository.getProducts()
            .filter { categoryId == "all" || it.categoryId == categoryId }
            .filter { it.name.contains(query, ignoreCase = true) }
        HomeUiState(
            products = products,
            favorites = favorites,
            selectedCategory = categoryId,
            searchQuery = query,
            isLoading = loading
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    init {
        viewModelScope.launch {
            delay(600)
            isLoading.value = false
        }
    }

    fun updateSearch(query: String) {
        searchQuery.value = query
    }

    fun selectCategory(categoryId: String) {
        selectedCategory.value = categoryId
    }

    fun toggleFavorite(productId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            favoritesRepository.toggleFavorite(productId, isFavorite)
        }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            cartRepository.upsertCartItem(
                com.example.foodmarket.data.model.CartItem(product = product, quantity = 1)
            )
        }
    }
}

data class HomeUiState(
    val products: List<Product> = emptyList(),
    val favorites: Set<String> = emptySet(),
    val selectedCategory: String = "all",
    val searchQuery: String = "",
    val isLoading: Boolean = true
)
