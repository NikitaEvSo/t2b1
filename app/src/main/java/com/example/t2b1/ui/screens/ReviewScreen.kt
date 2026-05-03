package com.example.t2b1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewScreen(
    onCancel: () -> Unit,
    onSubmit: () -> Unit
) {
    var serviceRating by remember { mutableFloatStateOf(0f) }
    var tasteRating by remember { mutableFloatStateOf(0f) }
    var environmentRating by remember { mutableFloatStateOf(0f) }
    var comment by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Delicious Restaurant", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Successful Checkout", fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            RatingRow(label = "Service", rating = serviceRating, onRatingChange = { serviceRating = it })
            RatingRow(label = "Taste of dishes", rating = tasteRating, onRatingChange = { tasteRating = it })
            RatingRow(label = "Environment", rating = environmentRating, onRatingChange = { environmentRating = it })
            
            Spacer(modifier = Modifier.height(24.dp))
            
            OutlinedTextField(
                value = comment,
                onValueChange = { comment = it },
                label = { Text("Please evaluate:") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OutlinedButton(onClick = onCancel, modifier = Modifier.width(120.dp)) {
                    Text("Cancel")
                }
                Button(onClick = onSubmit, modifier = Modifier.width(120.dp)) {
                    Text("Submit")
                }
            }
        }
    }
}

@Composable
fun RatingRow(label: String, rating: Float, onRatingChange: (Float) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = label, modifier = Modifier.width(120.dp))
            Text(text = "0  1  2  3  4  5")
        }
        Slider(
            value = rating,
            onValueChange = onRatingChange,
            valueRange = 0f..5f,
            steps = 4
        )
    }
}
