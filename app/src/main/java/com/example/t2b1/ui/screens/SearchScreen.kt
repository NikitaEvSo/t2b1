package com.example.t2b1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.t2b1.models.Dish

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onNavigateToDishDetail: (Dish) -> Unit,
    onNavigateToCart: () -> Unit,
    onBack: () -> Unit,
    onSubmit: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    
    // Mock data
    val dishes = remember {
        listOf(
            Dish(1, "Steak", 100, "Meat"),
            Dish(2, "Salad", 50, "Vegetables"),
            Dish(3, "Miso Soup", 30, "Soup"),
            Dish(4, "Ramen", 80, "Noodle"),
            Dish(5, "Coke", 20, "Drink"),
            Dish(6, "Burger", 120, "Meat"),
        )
    }

    val cartItems = remember { mutableStateMapOf<Int, Int>() }
    val totalPrice = dishes.sumOf { (cartItems[it.id] ?: 0) * it.price }

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Delicious Restaurant", fontWeight = FontWeight.Bold) }
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Search...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
                    )
                }
            }
        },
        bottomBar = {
            BottomAppBar {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onNavigateToCart) {
                        BadgedBox(badge = {
                            if (cartItems.values.sum() > 0) {
                                Badge { Text(cartItems.values.sum().toString()) }
                            }
                        }) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                        }
                    }
                    
                    Text(text = "Total: €$totalPrice", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    
                    Button(onClick = onSubmit) {
                        Text("Submit")
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(dishes.filter { it.name.contains(searchQuery, ignoreCase = true) }) { dish ->
                CartItemRow(
                    dish = dish,
                    quantity = cartItems[dish.id] ?: 0,
                    onQuantityChange = { quantity ->
                        if (quantity >= 0) {
                            cartItems[dish.id] = quantity
                        }
                    }
                )
            }
        }
    }
}
