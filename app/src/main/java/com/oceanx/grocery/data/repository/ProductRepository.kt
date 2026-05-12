package com.oceanx.grocery.data.repository

import com.oceanx.grocery.R
import com.oceanx.grocery.data.model.Product

object ProductRepository {

    val allProducts = listOf(
        // Fruits
        Product(1,  "Fresh Banana",    "Fruits",      29.0,  R.drawable.ic_banana,     "1 dozen"),
        Product(2,  "Red Apple",       "Fruits",      149.0, R.drawable.ic_apple,      "1 kg"),
        Product(3,  "Sweet Mango",     "Fruits",      89.0,  R.drawable.ic_mango,      "500 g"),
        Product(4,  "Watermelon",      "Fruits",      59.0,  R.drawable.ic_watermelon, "1 pc"),
        // Vegetables
        Product(5,  "Tomato",          "Vegetables",  40.0,  R.drawable.ic_tomato,     "500 g"),
        Product(6,  "Onion",           "Vegetables",  35.0,  R.drawable.ic_onion,      "1 kg"),
        Product(7,  "Potato",          "Vegetables",  30.0,  R.drawable.ic_potato,     "1 kg"),
        Product(8,  "Carrot",          "Vegetables",  55.0,  R.drawable.ic_carrot,     "500 g"),
        // Dairy
        Product(9,  "Full Cream Milk", "Dairy",       68.0,  R.drawable.ic_milk,       "1 L"),
        Product(10, "Paneer",          "Dairy",       110.0, R.drawable.ic_paneer,     "200 g"),
        Product(11, "Curd",            "Dairy",       45.0,  R.drawable.ic_curd,       "400 g"),
        Product(12, "Butter",          "Dairy",       57.0,  R.drawable.ic_butter,     "100 g"),
        // Snacks
        Product(13, "Biscuits",        "Snacks",      30.0,  R.drawable.ic_biscuit,    "200 g"),
        Product(14, "Chips",           "Snacks",      20.0,  R.drawable.ic_chips,      "70 g"),
        Product(15, "Namkeen",         "Snacks",      40.0,  R.drawable.ic_namkeen,    "200 g"),
        // Beverages
        Product(16, "Orange Juice",    "Beverages",   99.0,  R.drawable.ic_juice,      "1 L"),
        Product(17, "Cold Coffee",     "Beverages",   55.0,  R.drawable.ic_coffee,     "250 ml"),
        Product(18, "Mineral Water",   "Beverages",   20.0,  R.drawable.ic_water,      "1 L"),
    )

    val categories = listOf("All") + allProducts.map { it.category }.distinct()

    fun search(query: String): List<Product> {
        if (query.isBlank()) return allProducts
        return allProducts.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.category.contains(query, ignoreCase = true)
        }
    }

    fun filterByCategory(category: String): List<Product> {
        if (category == "All") return allProducts
        return allProducts.filter { it.category == category }
    }

    fun searchAndFilter(query: String, category: String): List<Product> {
        return filterByCategory(category).let { list ->
            if (query.isBlank()) list
            else list.filter {
                it.name.contains(query, ignoreCase = true) ||
                it.category.contains(query, ignoreCase = true)
            }
        }
    }
}
