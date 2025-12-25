package com.example.thecodecupcoffee.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.thecodecupcoffee.data.MockData
import com.example.thecodecupcoffee.model.Coffee
import com.example.thecodecupcoffee.ui.theme.NavyDark

@Composable
fun HomeScreen(navController: NavController, loyaltyPoints: Int) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp)
    ) {
        // 1. Header (Greeting & Cart)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "Good morning", color = Color.Gray, fontSize = 14.sp)
                Text(text = "Anderson", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = { navController.navigate("cart") }) {
                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 2. Loyalty Card Banner
        Card(
            colors = CardDefaults.cardColors(containerColor = NavyDark),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(100.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Loyalty card", color = Color.White)
                Text("$loyaltyPoints / 8", color = Color.White)

                Spacer(modifier = Modifier.height(5.dp))

                Row {
                    repeat(8) { index ->
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_crop),
                            contentDescription = null,
                            tint = if (index < loyaltyPoints) Color.White else Color.Gray.copy(alpha = 0.3f),
                            modifier = Modifier.padding(end = 4.dp).size(24.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("Choose your coffee", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))

        // 3. Grid Menu
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(MockData.menu) { coffee ->
                CoffeeItem(coffee) {
                    navController.navigate("detail/${coffee.id}")
                }
            }
        }
    }
}

@Composable
fun CoffeeItem(coffee: Coffee, onClick: () -> Unit) {
    Card(
        modifier = Modifier.clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF4F5F7)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp).fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = coffee.imageRes),
                contentDescription = coffee.name,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(coffee.name, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(4.dp))
            Text("$${coffee.price}", fontWeight = FontWeight.Bold, color = NavyDark)
        }
    }
}
