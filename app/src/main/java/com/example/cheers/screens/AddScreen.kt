package com.example.cheers.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cheers.data.categories
import com.example.cheers.data.cocktails
import com.example.cheers.model.Cocktail
import com.example.cheers.model.Ingredient

@Composable
fun AddScreen(
    onSave: (Cocktail) -> Unit,
    onBack: () -> Unit
) {
    var name by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(categories.first()) }
    var ingredientsText by rememberSaveable { mutableStateOf("") }
    var instructions by rememberSaveable { mutableStateOf("") }
    var showError by rememberSaveable { mutableStateOf(false) }

    fun save() {
        val ingredients = ingredientsText
            .lines()
            .filter { it.isNotBlank() }
            .map { line ->
                val parts = line.split(" - ", limit = 2)
                Ingredient(parts[0].trim(), parts.getOrElse(1) { "" }.trim())
            }

        if (name.isBlank() || ingredients.isEmpty() || instructions.isBlank()) {
            showError = true
            return
        }

        onSave(
            Cocktail(
                id = (cocktails.maxOfOrNull { it.id } ?: 0) + 1,
                name = name.trim(),
                category = category,
                ingredients = ingredients,
                instructions = instructions.trim(),
                isCustom = true
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Natrag")
        }

        Text(text = "Novi koktel", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Naziv koktela") },
            singleLine = true,
            isError = showError && name.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "Kategorija", style = MaterialTheme.typography.titleLarge)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { c ->
                FilterChip(
                    selected = category == c,
                    onClick = { category = c },
                    label = { Text(c) }
                )
            }
        }

        OutlinedTextField(
            value = ingredientsText,
            onValueChange = { ingredientsText = it },
            label = { Text("Sastojci") },
            supportingText = { Text("Jedan sastojak po retku, npr. Rum - 50 ml") },
            minLines = 4,
            isError = showError && ingredientsText.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = instructions,
            onValueChange = { instructions = it },
            label = { Text("Upute za pripremu") },
            minLines = 4,
            isError = showError && instructions.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        if (showError) {
            Text(
                text = "Unesi naziv, barem jedan sastojak i upute za pripremu.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = { save() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Spremi")
        }
    }
}