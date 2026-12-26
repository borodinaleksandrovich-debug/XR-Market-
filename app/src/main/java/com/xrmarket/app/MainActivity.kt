package com.xrmarket.app

import android.os.Bundle
import androidx.activity.*
import androidx.activity.compose.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(SystemBarStyle.light(0, 0), SystemBarStyle.light(0, 0))
        setContent { MarketTheme { MarketApp() } }
    }
}

@Composable
fun MarketApp(vm: MarketViewModel = viewModel()) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var openId by rememberSaveable { mutableStateOf<Int?>(null) }
    val open: (Product) -> Unit = { openId = it.id }
    val product = catalog.find { it.id == openId }
    if (product != null) {
        BackHandler { openId = null }
        ProductScreen(vm, product, { openId = null }, { openId = null; tab = 2 })
        return
    }
    BackHandler(enabled = tab != 0) { tab = 0 }
    val tabs = listOf(
        "Главная" to Icons.Rounded.Home,
        "Избранное" to Icons.Rounded.Favorite,
        "Корзина" to Icons.Rounded.ShoppingCart,
        "Профиль" to Icons.Rounded.Person
    )
    Scaffold(bottomBar = {
        NavigationBar {
            tabs.forEachIndexed { i, (name, icon) ->
                NavigationBarItem(
                    selected = tab == i,
                    onClick = { tab = i },
                    label = { Text(name) },
                    icon = {
                        BadgedBox(badge = { if (i == 2 && vm.count > 0) Badge { Text("${vm.count}") } }) {
                            Icon(icon, name)
                        }
                    }
                )
            }
        }
    }) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                0 -> HomeScreen(vm, open)
                1 -> FavoritesScreen(vm, open)
                2 -> CartScreen(vm) { tab = 3 }
                else -> ProfileScreen(vm)
            }
        }
    }
}
