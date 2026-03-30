package com.example.labsheet10.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val id: Int,
    val name: String,
    val brand: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    val description: String,
    val rating: Float,
    val reviewCount: Int,
    val oldPrice: Double? = null
)

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey val id: Int,
    val productId: Int,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val quantity: Int,
    val size: String
)
