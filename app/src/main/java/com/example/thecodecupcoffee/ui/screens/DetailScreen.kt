package com.example.thecodecupcoffee.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
fun DetailScreen(
    navController: NavController,
    coffeeId: Int,
    onAddToCart: (Coffee, String, String, Int) -> Unit // Callback mới
) {
    val coffee = MockData.menu.find { it.id == coffeeId } ?: return

    var quantity by remember { mutableStateOf(1) }
    var selectedSize by remember { mutableStateOf("M") }
    var selectedShot by remember { mutableStateOf("Single") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // --- Top Bar ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Text(
                "Details",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
            IconButton(onClick = { navController.navigate("cart") }) {
                Icon(painterResource(android.R.drawable.ic_menu_agenda), contentDescription = "Cart")
            }
        }

        // --- Image ---
        Image(
            painter = painterResource(id = coffee.imageRes),
            contentDescription = null,
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Fit
        )

        // --- Title & Quantity ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(coffee.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { if (quantity > 1) quantity-- }) {
                    Text("-", fontSize = 20.sp)
                }
                Text("$quantity", fontSize = 18.sp)
                IconButton(onClick = { quantity++ }) {
                    Text("+", fontSize = 20.sp)
                }
            }
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        // --- Options ---
        OptionRow(
            title = "Shot",
            options = listOf("Single", "Double"),
            selected = selectedShot,
            onSelect = { selectedShot = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OptionRow(
            title = "Size",
            options = listOf("S", "M", "L"),
            selected = selectedSize,
            onSelect = { selectedSize = it }
        )

        Spacer(modifier = Modifier.weight(1f))

        // --- Total & Button ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Total Amount", color = Color.Gray)
                Text(
                    "$${coffee.price * quantity}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = {
                    onAddToCart(coffee, selectedSize, selectedShot, quantity)
                    navController.navigate("cart")
                },
                colors = ButtonDefaults.buttonColors(containerColor = NavyDark),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.width(150.dp)
            ) {
                Text("Add to cart", color = Color.White)
            }
        }
    }
}

@Composable
fun OptionRow(
    title: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(title, fontWeight = FontWeight.Bold, modifier = Modifier.width(60.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            options.forEach { option ->
                val isSelected = option == selected
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) NavyDark else Color.Transparent)
                        .border(
                            1.dp,
                            if (isSelected) NavyDark else Color.LightGray,
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { onSelect(option) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(option, color = if (isSelected) Color.White else Color.Black)
                }
            }
        }
    }
}
