package com.example.labsheet10.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labsheet10.data.local.CartDao
import com.example.labsheet10.data.model.CartItem
import com.example.labsheet10.data.model.Product
import com.example.labsheet10.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val cartDao: CartDao
) : ViewModel() {

    private val _product = MutableStateFlow<Product?>(null)
    val product: StateFlow<Product?> = _product

    private val _selectedSize = MutableStateFlow("M")
    val selectedSize: StateFlow<String> = _selectedSize

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity

    fun loadProduct(id: Int) {
        _product.value = repository.getProductById(id)
    }

    fun onSizeSelect(size: String) { _selectedSize.value = size }
    
    fun updateQuantity(delta: Int) {
        val next = _quantity.value + delta
        if (next >= 1) _quantity.value = next
    }

    fun addToCart() {
        val currentProduct = _product.value ?: return
        viewModelScope.launch {
            cartDao.addToCart(
                CartItem(
                    id = currentProduct.id,
                    productId = currentProduct.id,
                    name = currentProduct.name,
                    price = currentProduct.price,
                    imageUrl = currentProduct.imageUrl,
                    quantity = _quantity.value,
                    size = _selectedSize.value
                )
            )
        }
    }
}
