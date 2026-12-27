package com.example.cheers.model

data class Ingredient(val name: String, val amount: String)

data class Cocktail(
    val id: Int,
    val name: String,
    val category: String,
    val ingredients: List<Ingredient>,
    val instructions: String,
    val isCustom: Boolean = false
)