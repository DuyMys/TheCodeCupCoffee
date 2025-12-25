package com.example.thecodecupcoffee

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.thecodecupcoffee.model.CartItem
import com.example.thecodecupcoffee.model.Coffee
import com.example.thecodecupcoffee.model.OrderHistory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainViewModel : ViewModel() {

    // --- Cart ---
    private val _cartItems = mutableStateListOf<CartItem>()
    val cartItems: List<CartItem> get() = _cartItems

    // --- Orders ---
    private val _allOrders = mutableStateListOf<OrderHistory>()

    val ongoingOrders: List<OrderHistory>
        get() = _allOrders.filter { it.isOngoing }

    val historyOrders: List<OrderHistory>
        get() = _allOrders.filter { !it.isOngoing }

    val loyaltyPoints: Int get() = _allOrders.size

    init {
        // Mock history orders
        _allOrders.add(OrderHistory("1", "24 June | 12:30 PM", "Americano", 3.00, isOngoing = false))
        _allOrders.add(OrderHistory("2", "23 June | 08:00 AM", "Cappuccino", 3.50, isOngoing = false))

        // Mock ongoing order
        _allOrders.add(OrderHistory("99", "Today | 10:00 AM", "Latte (Processing)", 4.50, isOngoing = true))
    }

    // --- Cart Logic ---

    fun addToCart(coffee: Coffee, size: String, shot: String, quantity: Int) {
        val newItem = CartItem(
            id = System.nanoTime(),
            coffee = coffee,
            description = "$shot | $size",
            quantity = quantity,
            price = coffee.price * quantity
        )
        _cartItems.add(newItem)
    }

    fun removeFromCart(item: CartItem) {
        _cartItems.remove(item)
    }

    fun getTotalCartPrice(): Double = _cartItems.sumOf { it.price }

    fun clearCart() {
        _cartItems.clear()
    }

    // --- Checkout Logic ---

    fun checkout() {
        if (_cartItems.isEmpty()) return

        val summary = _cartItems.joinToString(", ") { "${it.coffee.name} x${it.quantity}" }

        val currentDate = SimpleDateFormat(
            "dd MMM | hh:mm a",
            Locale.getDefault()
        ).format(Date())

        val newOrder = OrderHistory(
            id = System.currentTimeMillis().toString(),
            date = currentDate,
            itemsSummary = summary,
            totalAmount = getTotalCartPrice(),
            isOngoing = true
        )

        _allOrders.add(0, newOrder)
        _cartItems.clear()
    }

    fun markOrderAsCompleted(order: OrderHistory) {
        val index = _allOrders.indexOfFirst { it.id == order.id }
        if (index != -1) {
            _allOrders[index] = _allOrders[index].copy(isOngoing = false)
        }
    }
}
