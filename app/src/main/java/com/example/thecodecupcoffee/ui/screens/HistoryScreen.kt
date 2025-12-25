package com.example.thecodecupcoffee.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.thecodecupcoffee.model.OrderHistory
import com.example.thecodecupcoffee.ui.theme.NavyDark
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset


@Composable
fun HistoryScreen(
    navController: NavController,
    ongoingList: List<OrderHistory>, // List đơn hàng đang giao
    historyList: List<OrderHistory>, // List lịch sử đơn hàng cũ
    onOrderClick: (OrderHistory) -> Unit // Sự kiện khi bấm vào đơn hàng
) {
    // Biến trạng thái để biết đang chọn Tab nào (0: On going, 1: History)
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("On going", "History")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp) // Padding tổng thể
    ) {
        // 1. Tiêu đề
        Text(
            text = "My Order",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = NavyDark,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // 2. Thanh Tab chuyển đổi
        TabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = Color.Transparent, // Nền trong suốt
            contentColor = NavyDark,
            divider = {}, // Bỏ đường kẻ ngang mặc định của Google
            indicator = { tabPositions ->
                // Custom thanh gạch chân màu xanh Navy
                TabRowDefaults.Indicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = NavyDark,
                    height = 3.dp
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = {
                        Text(
                            text = title,
                            fontSize = 16.sp,
                            // Tab đang chọn thì in đậm, tab kia thì nhạt hơn
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedTabIndex == index) NavyDark else Color.Gray
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 3. Nội dung danh sách (Thay đổi theo Tab)
        // Nếu Tab = 0 thì lấy ongoingList, Tab = 1 thì lấy historyList
        val currentList = if (selectedTabIndex == 0) ongoingList else historyList

        if (currentList.isEmpty()) {
            // Hiển thị thông báo nếu danh sách trống
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (selectedTabIndex == 0) "No ongoing orders" else "No history yet",
                    color = Color.LightGray
                )
            }
        } else {
            // Hiển thị danh sách item
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(currentList) { order ->
                    OrderItemRow(order = order, onClick = { onOrderClick(order) })
                }
            }
        }
    }
}

// 4. Item hiển thị từng dòng đơn hàng
@Composable
fun OrderItemRow(order: OrderHistory, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() } // Bấm vào item
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            // Cột bên trái: Thông tin ngày giờ, tên món, địa chỉ
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = order.date,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))

                // Tên món (Order Summary)
                Text(
                    text = order.itemsSummary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyDark
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Địa chỉ
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = NavyDark,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = order.address,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                // Nếu là đơn đang giao thì hiện thêm dòng nhắc nhở
                if (order.isOngoing) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Processing...", fontSize = 12.sp, color = Color(0xFFFFA000)) // Màu cam
                }
            }

            // Cột bên phải: Giá tiền
            Text(
                text = "$${String.format("%.2f", order.totalAmount)}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NavyDark
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        // Đường kẻ mờ ngăn cách các item (trừ item cuối, nhưng để đơn giản ta cứ vẽ)
        Divider(color = Color.LightGray.copy(alpha = 0.3f))
    }
}