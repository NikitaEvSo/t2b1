package com.example.t2b1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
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
fun CartScreen(
    cartItems: Map<Dish, Int>,
    onUpdateQuantity: (Dish, Int) -> Unit,
    onClearAll: () -> Unit,
    onCheckout: () -> Unit,
    onBack: () -> Unit
) {
    val totalPrice = cartItems.entries.sumOf { it.key.price * it.value }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Delicious Restaurant", fontWeight = FontWeight.Bold) }
            )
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
                    TextButton(onClick = onClearAll) {
                        Text("Clear all")
                    }
                    
                    Text(text = "Total: €$totalPrice", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    
                    Button(onClick = onCheckout) {
                        Text("Submit")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text(text = "Cart", fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
            
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(cartItems.entries.toList()) { (dish, quantity) ->
                    if (quantity > 0) {
                        CartItemRow(
                            dish = dish,
                            quantity = quantity,
                            onQuantityChange = { newQty -> onUpdateQuantity(dish, newQty) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(
    dish: Dish,
    quantity: Int,
    onQuantityChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text("image", fontSize = 10.sp)
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(text = dish.name, fontWeight = FontWeight.Bold)
            Text(text = "€${dish.price}", color = MaterialTheme.colorScheme.primary)
        }
        
        Row(verticalAlignment = Alignment.CenterVertically) {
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
