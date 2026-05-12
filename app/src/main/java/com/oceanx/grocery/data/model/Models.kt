package com.oceanx.grocery.data.model

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val imageRes: Int,        // drawable resource id
    val unit: String = "1 kg"
)

data class CartItem(
    val product: Product,
    var quantity: Int = 1
) {
    val totalPrice: Double get() = product.price * quantity
}

data class Order(
    val orderId: String,
    val items: List<CartItem>,
    val address: String,
    val paymentMethod: String,
    val totalAmount: Double,
    val estimatedDelivery: String = "30 - 45 mins"
)
