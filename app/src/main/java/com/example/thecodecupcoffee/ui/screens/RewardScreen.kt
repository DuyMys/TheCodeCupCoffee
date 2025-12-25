package com.example.thecodecupcoffee.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.thecodecupcoffee.model.OrderHistory
import com.example.thecodecupcoffee.ui.theme.NavyDark
import com.example.thecodecupcoffee.R

@Composable
fun RewardScreen(
    navController: NavController,
    loyaltyPoints: Int,             // <--- Tham số mới: Tổng số đơn hàng
    rewardHistory: List<OrderHistory> // <--- Tham số mới: Lịch sử đơn hàng
) {
    // Logic: Mỗi thẻ có 8 ly. Điểm hiện tại trên thẻ là số dư của phép chia cho 8
    // Ví dụ: Mua 10 ly -> Đã đầy 1 thẻ, thẻ hiện tại đang có 2 ly (10 % 8 = 2)
    val currentCardPoints = loyaltyPoints % 8
    val displayPoints = if (loyaltyPoints > 0 && currentCardPoints == 0) 8 else currentCardPoints

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            "Rewards",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // 1. Loyalty Card (Dynamic)
        Card(
            colors = CardDefaults.cardColors(containerColor = NavyDark),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(120.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Loyalty card", color = Color.White, fontWeight = FontWeight.Medium)
                    // Hiển thị số điểm động
                    Text("$displayPoints / 8", color = Color.White)
                }
                Spacer(modifier = Modifier.height(10.dp))

                // Vẽ ly cafe dựa trên dữ liệu thật
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, shape = RoundedCornerShape(12.dp))
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    repeat(8) { index ->
                        // Nếu index nhỏ hơn số điểm hiện có -> Hiện ly màu xanh (đã uống)
                        // Ngược lại -> Hiện ly màu xám (chưa uống)
                        val isFilled = index < displayPoints
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_crop), // Nhớ thay icon ly cafe của bạn
                            contentDescription = null,
                            tint = if (isFilled) NavyDark else Color.LightGray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 2. My Points Card (Tính tổng điểm: 1 đơn = 12 điểm giả định giống ảnh Figma)
        val totalPointsValue = loyaltyPoints * 12

        Card(
            colors = CardDefaults.cardColors(containerColor = NavyDark),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(100.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("My Points:", color = Color.White, fontSize = 14.sp)
                    Text("$totalPointsValue", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = { navController.navigate("redeem") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA2CDE9).copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Redeem drinks", color = Color.White, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 3. History Rewards List (Dynamic)
        Text(
            "History Rewards",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Start)
        )
        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn {
            // Lặp qua danh sách lịch sử thật
            items(rewardHistory) { order ->
                RewardHistoryItem(
                    name = order.itemsSummary, // Hiển thị tên món đã mua
                    date = order.date
                )
                Divider(color = Color.LightGray.copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
fun RewardHistoryItem(name: String, date: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NavyDark)
            Text(date, color = Color.Gray, fontSize = 12.sp)
        }
        // Giả sử mỗi đơn hàng cộng 12 điểm như hình Figma
        Text("+ 12 Pts", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = NavyDark)
    }
}