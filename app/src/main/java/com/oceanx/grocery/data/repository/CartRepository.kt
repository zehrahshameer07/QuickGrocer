package com.oceanx.grocery.data.repository

import com.oceanx.grocery.data.model.CartItem
import com.oceanx.grocery.data.model.Product

object CartRepository {

    private val _cartItems = mutableListOf<CartItem>()

    val cartItems: List<CartItem> get() = _cartItems.toList()

    val itemCount: Int get() = _cartItems.sumOf { it.quantity }

    val totalPrice: Double get() = _cartItems.sumOf { it.totalPrice }

    val deliveryFee: Double get() = if (totalPrice > 0) 40.0 else 0.0

    val grandTotal: Double get() = totalPrice + deliveryFee

    fun addItem(product: Product) {
        val existing = _cartItems.find { it.product.id == product.id }
        if (existing != null) {
            existing.quantity++
        } else {
            _cartItems.add(CartItem(product, 1))
        }
    }

    fun removeItem(product: Product) {
        val existing = _cartItems.find { it.product.id == product.id }
        if (existing != null) {
            if (existing.quantity > 1) existing.quantity--
            else _cartItems.remove(existing)
        }
    }

    fun deleteItem(product: Product) {
        _cartItems.removeAll { it.product.id == product.id }
    }

    fun getQuantity(productId: Int): Int {
        return _cartItems.find { it.product.id == productId }?.quantity ?: 0
    }

    fun clearCart() {
        _cartItems.clear()
    }
}
