package com.example.thecodecupcoffee.data

import com.example.thecodecupcoffee.R // Import R của project bạn
import com.example.thecodecupcoffee.model.Coffee

object MockData {
    val menu = listOf(
        // Bạn nhớ thay R.drawable.ic_launcher_foreground bằng hình cafe thật nhé
        Coffee(1, "Americano", 3.00, R.drawable.ic_launcher_foreground),
        Coffee(2, "Cappuccino", 3.00, R.drawable.ic_launcher_foreground),
        Coffee(3, "Flat White", 3.00, R.drawable.ic_launcher_foreground),
        Coffee(4, "Mocha", 4.00, R.drawable.ic_launcher_foreground)
    )
}