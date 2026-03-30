package com.example.labsheet10.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labsheet10.data.local.CartDao
import com.example.labsheet10.data.model.CartItem
import com.example.labsheet10.data.model.Product
import com.example.labsheet10.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val cartDao: CartDao
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory

    val categories = repository.getCategories()

    val products: StateFlow<List<Product>> = combine(
        _searchQuery,
        _selectedCategory
    ) { query, category ->
        repository.getProducts().filter {
            (category == "All" || it.category == category) &&
            (it.name.contains(query, ignoreCase = true) || it.brand.contains(query, ignoreCase = true))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cartItemCount: StateFlow<Int> = cartDao.getAllCartItems()
        .combine(MutableStateFlow(0)) { items, _ -> items.sumOf { it.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun onSearchQueryChange(query: String) { _searchQuery.value = query }
    fun onCategorySelect(category: String) { _selectedCategory.value = category }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            cartDao.addToCart(
                CartItem(
                    id = product.id,
                    productId = product.id,
                    name = product.name,
                    price = product.price,
                    imageUrl = product.imageUrl,
                    quantity = 1,
                    size = "M"
                )
            )
        }
    }
}
