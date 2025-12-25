package com.example.thecodecupcoffee.model

data class OrderHistory(
    val id: String,
    val date: String,
    val itemsSummary: String, // Tên các món (VD: "Americano x2, Latte x1")
    val totalAmount: Double,
    val address: String = "3 Adderson Court, Chino Hills",
    var isOngoing: Boolean = true // Mặc định đơn mới là đang thực hiện
)