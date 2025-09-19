package com.biarapha.magicfolder
data class Item(val id: Int, val title: String, val desc: String)
object Repository {
    fun getItems(): List<Item> = List(20) {
        val i = it + 1
        Item(i, "Item ${i}", "Descrição do item ${i}")
    }
    fun greet(name: String): String = if (name.isBlank()) "Olá, visitante!" else "Olá, ${name}!"
}