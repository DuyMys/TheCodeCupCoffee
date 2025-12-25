package com.example.thecodecupcoffee.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.thecodecupcoffee.model.CartItem
import com.example.thecodecupcoffee.ui.theme.NavyDark

@Composable
fun CartScreen(
    navController: NavController,
    cartItems: List<CartItem>,
    totalPrice: Double,
    onRemoveItem: (CartItem) -> Unit,
    onCheckout: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF9F9F9)).padding(20.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, null, tint = NavyDark)
            }
            Text("My Cart", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = NavyDark)
        }

        Spacer(Modifier.height(20.dp))

        if (cartItems.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("Your cart is empty", color = Color.Gray)
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(cartItems, key = { it.id }) { item ->
                    SwipeableCartItem(item, onRemove = { onRemoveItem(item) })
                }
            }
        }

        Column(Modifier.fillMaxWidth().padding(top = 20.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("Total Price", color = Color.Gray)
                    Text("$${String.format("%.2f", totalPrice)}", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = NavyDark)
                }
                Button(
                    onClick = {
                        onCheckout()
                        navController.navigate("order_success")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyDark),
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text("Checkout", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeableCartItem(item: CartItem, onRemove: () -> Unit) {

    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onRemove()
                true
            } else false
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {
            val color by animateColorAsState(
                if (dismissState.targetValue == SwipeToDismissBoxValue.EndToStart)
                    Color(0xFFFFEBEB) else Color.Transparent, label = ""
            )
            val scale by animateFloatAsState(
                if (dismissState.targetValue == SwipeToDismissBoxValue.EndToStart) 1.2f else 0.8f, label = ""
            )

            Box(
                Modifier.fillMaxSize().background(color).padding(end = 20.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(Icons.Default.Delete, null, tint = Color(0xFFFF5E5E), modifier = Modifier.scale(scale))
            }
        },
        content = {
            CartItemContent(item)
        }
    )
}

@Composable
fun CartItemContent(item: CartItem) {
    Row(
        Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.coffee.imageRes),
            contentDescription = null,
            modifier = Modifier.size(70.dp).clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(16.dp))

        Column(Modifier.weight(1f)) {
            Text(item.coffee.name, fontWeight = FontWeight.Bold, color = NavyDark)
            Text(item.description, fontSize = 12.sp, color = Color.Gray)
            Text("x${item.quantity}", fontWeight = FontWeight.Medium, color = NavyDark)
        }

        Text("$${String.format("%.2f", item.price)}", fontWeight = FontWeight.Bold, color = NavyDark)
    }
}
