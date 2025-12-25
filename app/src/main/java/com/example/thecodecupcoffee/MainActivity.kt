package com.example.thecodecupcoffee

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.thecodecupcoffee.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoffeeApp()
        }
    }
}

@Composable
fun CoffeeApp() {
    val navController = rememberNavController()
    val mainViewModel: MainViewModel = viewModel()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in listOf("home", "rewards", "history", "profile")

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        selected = currentRoute == "home",
                        onClick = { navController.navigate("home") }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Star, contentDescription = null) },
                        selected = currentRoute == "rewards",
                        onClick = { navController.navigate("rewards") }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                        selected = currentRoute == "history",
                        onClick = { navController.navigate("history") }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = null) },
                        selected = currentRoute == "profile",
                        onClick = { navController.navigate("profile") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            composable("home") {
                HomeScreen(
                    navController = navController,
                    loyaltyPoints = mainViewModel.loyaltyPoints
                )
            }

            composable(
                "detail/{coffeeId}",
                arguments = listOf(navArgument("coffeeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val coffeeId = backStackEntry.arguments?.getInt("coffeeId") ?: 0

                DetailScreen(
                    navController = navController,
                    coffeeId = coffeeId,
                    onAddToCart = { coffee, size, shot, quantity ->
                        mainViewModel.addToCart(coffee, size, shot, quantity)
                    }
                )
            }

            composable("cart") {
                CartScreen(
                    navController = navController,
                    cartItems = mainViewModel.cartItems,
                    totalPrice = mainViewModel.getTotalCartPrice(),
                    onRemoveItem = { mainViewModel.removeFromCart(it) },
                    onCheckout = { mainViewModel.checkout() } // ✅ mới
                )
            }

            composable("history") {
                HistoryScreen(
                    navController = navController,
                    ongoingList = mainViewModel.ongoingOrders,
                    historyList = mainViewModel.historyOrders,
                    onOrderClick = { order ->
                        if (order.isOngoing) {
                            mainViewModel.markOrderAsCompleted(order)
                        }
                    }
                )
            }

            composable("profile") { ProfileScreen(navController) }

            composable("rewards") {
                // Sử dụng loyaltyPoints từ ViewModel (tính dựa trên tổng số đơn hàng)
                // Sử dụng historyOrders từ ViewModel (để hiện list bên dưới)
                RewardScreen(
                    navController = navController,
                    loyaltyPoints = mainViewModel.loyaltyPoints,
                    rewardHistory = mainViewModel.historyOrders // Chỉ hiện những đơn đã hoàn thành (History)
                )
            }

            composable("redeem") { RedeemScreen(navController) }

            composable("order_success") { OrderSuccessScreen(navController) }
        }
    }
}
