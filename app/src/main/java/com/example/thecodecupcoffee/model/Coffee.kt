package com.example.thecodecupcoffee.model

data class Coffee(
    val id: Int,
    val name: String,
    val price: Double,
    val imageRes: Int // ID của hình ảnh trong drawable
)

data class OrderItem(
    val coffee: Coffee,
    val size: String,
    val quantity: Int
)