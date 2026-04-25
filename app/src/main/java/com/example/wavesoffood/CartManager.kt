package com.example.wavesoffood

object CartManager {
    val cartItems = mutableListOf<CartItem>()

    fun addItem(name: String, price: String, imageResId: Int, imageUrl: String? = null) {
        // Check if item already exists
        val existingItem = cartItems.find { it.name == name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(name, price, imageResId, 1, imageUrl))
        }
    }

    fun removeItem(item: CartItem) {
        cartItems.remove(item)
    }

    fun getTotal(): Int {
        var total = 0
        for (item in cartItems) {
            val priceCleaned = item.price.replace("$", "").trim()
            val price = priceCleaned.toIntOrNull() ?: 0
            total += price * item.quantity
        }
        return total
    }
}

data class CartItem(
    val name: String,
    val price: String,
    val imageResId: Int,
    var quantity: Int = 1,
    val imageUrl: String? = null
)
