package com.oceanx.grocery.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.oceanx.grocery.data.model.CartItem
import com.oceanx.grocery.data.model.Product
import com.oceanx.grocery.data.repository.CartRepository

class CartViewModel : ViewModel() {

    private val _cartItems = MutableLiveData<List<CartItem>>()
    val cartItems: LiveData<List<CartItem>> = _cartItems

    private val _cartCount = MutableLiveData<Int>()
    val cartCount: LiveData<Int> = _cartCount

    private val _totalPrice = MutableLiveData<Double>()
    val totalPrice: LiveData<Double> = _totalPrice

    private val _deliveryFee = MutableLiveData<Double>()
    val deliveryFee: LiveData<Double> = _deliveryFee

    private val _grandTotal = MutableLiveData<Double>()
    val grandTotal: LiveData<Double> = _grandTotal

    init {
        refreshCart()
    }

    fun addToCart(product: Product) {
        CartRepository.addItem(product)
        refreshCart()
    }

    fun removeFromCart(product: Product) {
        CartRepository.removeItem(product)
        refreshCart()
    }

    fun deleteFromCart(product: Product) {
        CartRepository.deleteItem(product)
        refreshCart()
    }

    fun getQuantity(productId: Int): Int = CartRepository.getQuantity(productId)

    fun clearCart() {
        CartRepository.clearCart()
        refreshCart()
    }

    private fun refreshCart() {
        _cartItems.value = CartRepository.cartItems
        _cartCount.value = CartRepository.itemCount
        _totalPrice.value = CartRepository.totalPrice
        _deliveryFee.value = CartRepository.deliveryFee
        _grandTotal.value = CartRepository.grandTotal
    }
}
