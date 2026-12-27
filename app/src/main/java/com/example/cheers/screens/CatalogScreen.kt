package com.example.cheers.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cheers.data.categories
import com.example.cheers.data.cocktails
import com.example.cheers.model.Cocktail

@Composable
fun CatalogScreen(
    onOpenDetails: (Int) -> Unit,
    onAdd: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("Sve") }

    val visible = cocktails.filter { cocktail ->
        (selected == "Sve" || cocktail.category == selected) &&
                cocktail.name.contains(query.trim(), ignoreCase = true)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(text = "Cheers", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Pretraži koktele") },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        TextButton(onClick = { query = "" }) {
                            Text("Očisti")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("Sve") + categories) { category ->
                    FilterChip(
                        selected = selected == category,
                        onClick = { selected = category },
                        label = { Text(category) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.padding(top = 12.dp),
                contentPadding = PaddingValues(bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(visible, key = { it.id }) { cocktail ->
                    CocktailCard(
                        cocktail = cocktail,
                        onClick = { onOpenDetails(cocktail.id) }
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = onAdd,
            shape = CircleShape,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(68.dp)
        ) {
            Text(text = "+", fontSize = 32.sp, lineHeight = 32.sp)
        }
    }
}

@Composable
fun CocktailCard(cocktail: Cocktail, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = cocktail.name, style = MaterialTheme.typography.titleLarge)
            Text(
                text = cocktail.category + if (cocktail.isCustom) " · moj recept" else "",
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}