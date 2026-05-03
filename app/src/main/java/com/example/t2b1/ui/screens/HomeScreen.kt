package com.example.t2b1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.t2b1.models.Dish

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToDishDetail: (Dish) -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToSearch: () -> Unit,
    onSubmit: () -> Unit
) {
    val categories = listOf("Meat", "Vegetables", "Soup", "Noodle", "Drink")
    var selectedCategory by remember { mutableStateOf("Meat") }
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
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    placeholder = { Text("Search...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        IconButton(onClick = onNavigateToSearch) {
                            Icon(Icons.Default.Search, contentDescription = "Advanced Search")
                        }
                    }
                )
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
        Row(modifier = Modifier.padding(innerPadding)) {
            // Categories sidebar
            Column(
                modifier = Modifier
                    .width(100.dp)
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                categories.forEach { category ->
                    NavigationDrawerItem(
                        label = { Text(category, fontSize = 12.sp) },
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
            
            // Dishes grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(dishes.filter { it.category == selectedCategory }) { dish ->
                    DishItem(
                        dish = dish,
                        quantity = cartItems[dish.id] ?: 0,
                        onQuantityChange = { quantity ->
                            if (quantity >= 0) {
                                cartItems[dish.id] = quantity
                            }
                        },
                        onClick = { onNavigateToDishDetail(dish) }
                    )
                }
            }
        }
    }
}

@Composable
fun DishItem(
    dish: Dish,
    quantity: Int,
    onQuantityChange: (Int) -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        onClick = onClick
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text("Image")
            }
            
            Column(modifier = Modifier.padding(8.dp)) {
                Text(text = dish.name, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(text = "€${dish.price}", color = MaterialTheme.colorScheme.primary)
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { onQuantityChange(quantity - 1) }) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease")
                    }
                    Text(text = quantity.toString())
                    IconButton(onClick = { onQuantityChange(quantity + 1) }) {
                        Icon(Icons.Default.Add, contentDescription = "Increase")
                    }
                }
            }
        }
    }
}
