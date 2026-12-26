package com.xrmarket.app

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel

class MarketViewModel(app: Application) : AndroidViewModel(app) {
    private val prefs = app.getSharedPreferences("market", 0)
    val cart = mutableStateMapOf<Int, Int>()
    val favorites = mutableStateListOf<Int>()
    val orders = mutableStateListOf<String>()

    val count get() = cart.values.sum()
    val total get() = cart.entries.sumOf { (id, n) -> catalog.first { it.id == id }.price * n }

    init {
        read("cart", ";").forEach {
            val (id, n) = it.split(":")
            cart[id.toInt()] = n.toInt()
        }
        read("favorites", ";").forEach { favorites.add(it.toInt()) }
        orders.addAll(read("orders", "§"))
    }

    fun change(id: Int, delta: Int) {
        val n = (cart[id] ?: 0) + delta
        if (n > 0) cart[id] = n else cart.remove(id)
        save()
    }

    fun toggle(id: Int) {
        if (!favorites.remove(id)) favorites.add(id)
        save()
    }

    fun order(contacts: String) {
        orders.add(0, "Заказ №${orders.size + 1} на ${total.money()}\n${contacts.replace("§", "")}")
        cart.clear()
        save()
    }

    private fun read(key: String, separator: String) =
        prefs.getString(key, "")!!.split(separator).filter { it.isNotEmpty() }

    private fun save() {
        prefs.edit()
            .putString("cart", cart.entries.joinToString(";") { "${it.key}:${it.value}" })
            .putString("favorites", favorites.joinToString(";"))
            .putString("orders", orders.joinToString("§"))
            .apply()
    }
}
