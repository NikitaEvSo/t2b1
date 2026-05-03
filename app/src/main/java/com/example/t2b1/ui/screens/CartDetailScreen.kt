package com.example.t2b1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.t2b1.models.Dish

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartDetailScreen(
    cartItems: Map<Dish, Int>,
    onAddDish: () -> Unit,
    onCheckout: () -> Unit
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
                    Text(text = "Total: €$totalPrice", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    
                    Row {
                        OutlinedButton(onClick = onAddDish) {
                            Text("Add dish")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(onClick = onCheckout) {
                            Text("Checkout")
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(cartItems.entries.toList()) { (dish, quantity) ->
                    if (quantity > 0) {
                        CartDetailItemRow(dish = dish, quantity = quantity)
                    }
                }
            }
        }
    }
}

@Composable
fun CartDetailItemRow(dish: Dish, quantity: Int) {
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

        Text(text = quantity.toString(), fontSize = 18.sp, modifier = Modifier.padding(horizontal = 16.dp))
    }
}
