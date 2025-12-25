package com.example.thecodecupcoffee.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.thecodecupcoffee.R // Import ảnh túi hàng
import com.example.thecodecupcoffee.ui.theme.NavyDark

@Composable
fun OrderSuccessScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Icon cái túi (Bạn cần có file ảnh trong res/drawable)
        Icon(
            painter = painterResource(id = android.R.drawable.ic_menu_agenda), // Thay bằng R.drawable.img_order_success
            contentDescription = "Order Success",
            modifier = Modifier.size(150.dp),
            tint = NavyDark
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text("Order Success", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = NavyDark)
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            "Your order has been placed successfully.\nFor more details, go to my orders.",
            textAlign = TextAlign.Center,
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                // Điều hướng về màn hình Lịch sử đơn hàng
                navController.navigate("history") {
                    // Xóa backstack để không back lại màn hình Success
                    popUpTo("home") { inclusive = false }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = NavyDark),
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(30.dp)
        ) {
            Text("Track My Order", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}