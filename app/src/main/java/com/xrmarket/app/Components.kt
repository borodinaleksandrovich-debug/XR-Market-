package com.xrmarket.app

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.*
import androidx.compose.ui.unit.*

val Violet = Color(0xFF5B2EE5)
val Sale = Color(0xFFD92D4A)
val Soft = Color(0xFFF3F1FA)

@Composable
fun MarketTheme(content: @Composable () -> Unit) = MaterialTheme(
    colorScheme = lightColorScheme(
        primary = Violet, secondaryContainer = Color(0xFFE6DEFF), background = Color.White,
        surface = Color.White, surfaceContainer = Soft, surfaceContainerHighest = Soft
    ),
    content = content
)

@Composable
fun Title(text: String) = Text(text, fontSize = 24.sp, fontWeight = FontWeight.Bold)

@Composable
fun Heart(on: Boolean) = Icon(
    if (on) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
    "В избранное", tint = if (on) Sale else Color.Gray
)

@Composable
fun Picture(product: Product, modifier: Modifier, size: Int) =
    Box(modifier.clip(RoundedCornerShape(20.dp)).background(Soft), Alignment.Center) {
        Text(product.emoji, fontSize = size.sp)
    }

@Composable
fun Field(value: String, label: String, type: KeyboardType = KeyboardType.Text, onChange: (String) -> Unit) =
    OutlinedTextField(
        value, onChange, Modifier.fillMaxWidth(), label = { Text(label) }, singleLine = true,
        shape = RoundedCornerShape(16.dp), keyboardOptions = KeyboardOptions(keyboardType = type)
    )

@Composable
fun ProductGrid(vm: MarketViewModel, products: List<Product>, open: (Product) -> Unit, header: @Composable () -> Unit) {
    LazyVerticalGrid(
        GridCells.Adaptive(160.dp), contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) { header() }
        items(products, key = { it.id }) { ProductCard(vm, it, open) }
    }
}

@Composable
fun ProductCard(vm: MarketViewModel, p: Product, open: (Product) -> Unit) {
    Column(Modifier.clickable { open(p) }) {
        Box {
            Picture(p, Modifier.fillMaxWidth().aspectRatio(0.9f), 72)
            Text(
                "−${p.discount}%",
                Modifier.align(Alignment.BottomStart).padding(8.dp).background(Sale, CircleShape).padding(horizontal = 8.dp, vertical = 2.dp),
                color = Color.White, fontSize = 12.sp
            )
            IconButton({ vm.toggle(p.id) }, Modifier.align(Alignment.TopEnd)) { Heart(p.id in vm.favorites) }
        }
        Text(p.price.money(), fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Text(p.oldPrice.money(), textDecoration = TextDecoration.LineThrough, color = Color.Gray, fontSize = 12.sp)
        Text(p.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text("★ ${p.rating}", color = Color.Gray, fontSize = 12.sp)
        FilledTonalButton({ vm.change(p.id, 1) }, Modifier.fillMaxWidth()) { Text("В корзину") }
    }
}
