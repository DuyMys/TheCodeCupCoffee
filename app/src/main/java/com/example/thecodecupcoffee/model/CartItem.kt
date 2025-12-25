package com.example.thecodecupcoffee.model

import com.example.thecodecupcoffee.model.Coffee

data class CartItem(
    val id: Long,
    val coffee: Coffee,
    val description: String,
    val quantity: Int,
    val price: Double
)
