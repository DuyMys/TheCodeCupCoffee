package com.example.thecodecupcoffee.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.thecodecupcoffee.R
import com.example.thecodecupcoffee.ui.theme.NavyDark

@Composable
fun RedeemScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text("Redeem", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // List
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(3) { // Mock items
                RedeemItem()
            }
        }
    }
}

@Composable
fun RedeemItem() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Ảnh món
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground), // Thay bằng ảnh cafe thật
            contentDescription = null,
            modifier = Modifier.size(70.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.width(16.dp))

        // Thông tin
        Column(modifier = Modifier.weight(1f)) {
            Text("Cafe Latte", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Valid until 04.07.21", color = Color.Gray, fontSize = 12.sp)
        }

        // Nút đổi điểm
        Button(
            onClick = { /* Logic đổi điểm */ },
            colors = ButtonDefaults.buttonColors(containerColor = NavyDark),
            shape = RoundedCornerShape(20.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text("1340 pts", fontSize = 12.sp)
        }
    }
}