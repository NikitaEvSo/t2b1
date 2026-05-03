package com.example.t2b1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.t2b1.models.Dish
import com.example.t2b1.ui.screens.*
import com.example.t2b1.ui.theme.T2b1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            T2b1Theme {
                val navController = rememberNavController()
                val cartItems = remember { mutableStateMapOf<Dish, Int>() }
                
                // Mock dishes for detail lookup
                val dishes = listOf(
                    Dish(1, "Steak", 100, "Meat"),
                    Dish(2, "Salad", 50, "Vegetables"),
                    Dish(3, "Miso Soup", 30, "Soup"),
                    Dish(4, "Ramen", 80, "Noodle"),
                    Dish(5, "Coke", 20, "Drink"),
                    Dish(6, "Burger", 120, "Meat"),
                )

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(
                            onLoginSuccess = { navController.navigate("home") },
                            onNavigateToRegister = { navController.navigate("register") }
                        )
                    }
                    composable("register") {
                        RegisterScreen(
                            onRegisterSuccess = { navController.navigate("home") },
                            onNavigateToLogin = { navController.navigate("login") }
                        )
                    }
                    composable("home") {
                        HomeScreen(
                            onNavigateToDishDetail = { dish ->
                                navController.navigate("dishDetail/${dish.id}")
                            },
                            onNavigateToCart = { navController.navigate("cart") },
                            onNavigateToSearch = { navController.navigate("search") },
                            onSubmit = { navController.navigate("cartDetail") }
                        )
                    }
                    composable("search") {
                        SearchScreen(
                            onNavigateToDishDetail = { dish ->
                                navController.navigate("dishDetail/${dish.id}")
                            },
                            onNavigateToCart = { navController.navigate("cart") },
                            onBack = { navController.popBackStack() },
                            onSubmit = { navController.navigate("cartDetail") }
                        )
                    }
                    composable("dishDetail/{dishId}") { backStackEntry ->
                        val dishId = backStackEntry.arguments?.getString("dishId")?.toIntOrNull()
                        val dish = dishes.find { it.id == dishId }
                        if (dish != null) {
                            DishDetailScreen(
                                dish = dish,
                                initialQuantity = cartItems[dish] ?: 0,
                                onConfirm = { qty ->
                                    cartItems[dish] = qty
                                    navController.popBackStack()
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                    composable("cart") {
                        CartScreen(
                            cartItems = cartItems,
                            onUpdateQuantity = { dish, qty ->
                                if (qty <= 0) cartItems.remove(dish) else cartItems[dish] = qty
                            },
                            onClearAll = { cartItems.clear() },
                            onCheckout = { navController.navigate("cartDetail") },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("cartDetail") {
                        CartDetailScreen(
                            cartItems = cartItems,
                            onAddDish = { navController.navigate("home") },
                            onCheckout = { navController.navigate("review") }
                        )
                    }
                    composable("review") {
                        ReviewScreen(
                            onCancel = { navController.popBackStack() },
                            onSubmit = { 
                                cartItems.clear()
                                navController.navigate("home") {
                                    popUpTo("home") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
