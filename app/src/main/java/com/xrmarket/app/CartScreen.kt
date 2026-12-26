package com.xrmarket.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.*

@Composable
fun CartScreen(vm: MarketViewModel, onOrdered: () -> Unit) {
    var address by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Title(if (vm.cart.isEmpty()) "Корзина пуста" else "Корзина") }
        items(catalog.filter { it.id in vm.cart.keys }, key = { it.id }) { p ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Picture(p, Modifier.size(88.dp), 40)
                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                    Text(p.title)
                    Text(p.price.money(), fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton({ vm.change(p.id, -1) }) { Text("−", fontSize = 22.sp) }
                        Text("${vm.cart[p.id] ?: 0}")
                        TextButton({ vm.change(p.id, 1) }) { Text("+", fontSize = 22.sp) }
                    }
                }
            }
        }
        if (vm.cart.isNotEmpty()) item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Field(address, "Адрес доставки") { address = it }
                Field(phone, "Телефон", KeyboardType.Phone) { phone = it }
                Button(
                    { vm.order("$address, $phone"); onOrdered() },
                    Modifier.fillMaxWidth().height(56.dp),
                    enabled = address.isNotBlank() && phone.length >= 9
                ) { Text("Оформить на ${vm.total.money()}") }
            }
        }
    }
}

@Composable
fun ProfileScreen(vm: MarketViewModel) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Title("Мои заказы") }
        if (vm.orders.isEmpty()) item { Text("Заказов пока нет") }
        items(vm.orders) { order ->
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp)) {
                    Icon(Icons.Rounded.CheckCircle, null, tint = Violet)
                    Text(order, Modifier.padding(start = 12.dp))
                }
            }
        }
    }
}
