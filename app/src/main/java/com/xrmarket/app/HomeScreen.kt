package com.xrmarket.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*

@Composable
fun HomeScreen(vm: MarketViewModel, open: (Product) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(categories[0]) }
    val found = catalog.filter {
        (category == categories[0] || it.category == category) && it.title.contains(query, true)
    }
    ProductGrid(vm, found, open) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("XR Market", fontSize = 28.sp, fontWeight = FontWeight.Black, color = Violet)
            OutlinedTextField(
                query, { query = it }, Modifier.fillMaxWidth(), placeholder = { Text("Искать товары") },
                leadingIcon = { Icon(Icons.Rounded.Search, null) }, singleLine = true, shape = CircleShape
            )
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
                    .background(Brush.linearGradient(listOf(Violet, Color(0xFFB04CF0)))).padding(24.dp)
            ) {
                Text("Скидки недели", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Выгодные цены на технику и не только", color = Color.White)
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categories) { FilterChip(it == category, { category = it }, { Text(it) }) }
            }
            if (found.isEmpty()) Text("Ничего не нашлось")
        }
    }
}

@Composable
fun FavoritesScreen(vm: MarketViewModel, open: (Product) -> Unit) =
    ProductGrid(vm, catalog.filter { it.id in vm.favorites }, open) {
        Title(if (vm.favorites.isEmpty()) "В избранном пока пусто" else "Избранное")
    }
