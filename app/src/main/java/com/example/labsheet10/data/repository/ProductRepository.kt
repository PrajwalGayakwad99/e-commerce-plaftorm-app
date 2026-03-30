package com.example.labsheet10.data.repository

import com.example.labsheet10.data.model.Product
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor() {
    private val products = listOf(
        Product(
            1, "UltraBoost 22", "Adidas", 180.0,
            "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=800",
            "Shoes", "Experience ultimate comfort and energy return with these premium running shoes.",
            4.8f, 120, 220.0
        ),
        Product(
            2, "Classic Leather", "Reebok", 85.0,
            "https://images.unsplash.com/photo-1539185441755-769473a23570?w=800",
            "Shoes", "Timeless style meets modern comfort in these classic leather sneakers.",
            4.5f, 85, 100.0
        ),
        Product(
            3, "Series 7 Watch", "Apple", 399.0,
            "https://images.unsplash.com/photo-1546868871-7041f2a55e12?w=800",
            "Electronics", "The most advanced Apple Watch yet, featuring a larger display and faster charging.",
            4.9f, 450
        ),
        Product(
            4, "Leather Jacket", "Zara", 129.0,
            "https://images.unsplash.com/photo-1551028711-031c50728a1f?w=800",
            "Clothing", "Stay stylish and warm with this premium faux leather jacket.",
            4.2f, 65, 150.0
        ),
        Product(
            5, "Noise Cancelling Headphones", "Sony", 349.0,
            "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=800",
            "Electronics", "Industry-leading noise cancellation and superior sound quality.",
            4.8f, 320, 399.0
        ),
        Product(
            6, "Seamaster 300", "Omega", 5200.0,
            "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800",
            "Watches", "A masterpiece of Swiss engineering and timeless luxury design.",
            5.0f, 12, 6000.0
        ),
        Product(
            7, "Cotton Hoodie", "Nike", 65.0,
            "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=800",
            "Clothing", "Soft, comfortable, and perfect for everyday wear.",
            4.4f, 180
        ),
        Product(
            8, "Air Max 270", "Nike", 160.0,
            "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800",
            "Shoes", "Bold style and responsive cushioning for all-day comfort.",
            4.7f, 210, 180.0
        ),
        Product(
            9, "XPS 13 Laptop", "Dell", 1199.0,
            "https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=800",
            "Electronics", "Compact, powerful, and stunningly designed for ultimate productivity.",
            4.6f, 95
        ),
        Product(
            10, "Chronograph Watch", "Fossil", 145.0,
            "https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=800",
            "Watches", "Vintage-inspired design with modern functionality.",
            4.3f, 54
        ),
        Product(
            11, "Slim Fit Jeans", "Levi's", 79.0,
            "https://images.unsplash.com/photo-1542272604-787c3835535d?w=800",
            "Clothing", "The original slim fit jeans, crafted for style and durability.",
            4.5f, 140
        ),
        Product(
            12, "Coffee Maker", "Nespresso", 199.0,
            "https://images.unsplash.com/photo-1534133069172-683058227976?w=800",
            "Electronics", "Brew barista-quality coffee at home with ease.",
            4.4f, 78
        )
    )

    fun getProducts(): List<Product> = products
    fun getProductById(id: Int): Product? = products.find { it.id == id }
    fun getCategories(): List<String> = listOf("All", "Shoes", "Clothing", "Electronics", "Watches")
}
