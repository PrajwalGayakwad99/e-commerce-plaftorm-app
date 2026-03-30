package com.example.labsheet10.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labsheet10.data.local.CartDao
import com.example.labsheet10.data.model.CartItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartDao: CartDao
) : ViewModel() {

    val cartItems: StateFlow<List<CartItem>> = cartDao.getAllCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val total: StateFlow<Double> = cartItems.map { items ->
        items.sumOf { it.price * it.quantity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun updateQuantity(item: CartItem, delta: Int) {
        val newQuantity = item.quantity + delta
        if (newQuantity >= 1) {
            viewModelScope.launch {
                cartDao.updateQuantity(item.copy(quantity = newQuantity))
            }
        }
    }

    fun removeFromCart(item: CartItem) {
        viewModelScope.launch {
            cartDao.removeFromCart(item)
        }
    }
}
