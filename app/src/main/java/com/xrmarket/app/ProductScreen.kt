package com.xrmarket.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*

@Composable
fun ProductScreen(vm: MarketViewModel, p: Product, onBack: () -> Unit, onCart: () -> Unit) {
    val added = p.id in vm.cart.keys
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Назад") } },
                actions = { IconButton({ vm.toggle(p.id) }) { Heart(p.id in vm.favorites) } }
            )
        },
        bottomBar = {
            Button(
                { if (added) onCart() else vm.change(p.id, 1) },
                Modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp).height(56.dp)
            ) { Text(if (added) "Перейти в корзину" else "Добавить в корзину") }
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Picture(p, Modifier.fillMaxWidth().height(300.dp), 140)
            Title(p.title)
            Text("★ ${p.rating}   ${p.category}")
            Text(p.price.money(), fontSize = 28.sp, fontWeight = FontWeight.Black, color = Violet)
            Text(p.about)
            Text("Доставка за 1–3 дня. Возврат в течение 10 дней.")
        }
    }
}
