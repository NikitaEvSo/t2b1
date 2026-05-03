package com.example.t2b1.models

data class Dish(
    val id: Int,
    val name: String,
    val price: Int,
    val category: String,
    val imageRes: Int? = null,
    val description: String = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
            "Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. " +
            "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat."
)
