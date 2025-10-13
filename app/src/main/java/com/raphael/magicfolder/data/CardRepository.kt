package com.raphael.magicfolder.data

import java.util.UUID

class CardRepository {

    private val localCards = mutableListOf<CardItem>()

    init {
        localCards.addAll(
            listOf(
                CardItem(UUID.randomUUID().toString(), "Phantasmal Bear", "U",  "Creature — Bear Illusion", listOf("Blue"), true),
                CardItem(UUID.randomUUID().toString(), "Questing Beast", "2GG","Legendary Creature — Beast", listOf("Green"), false),
                CardItem(UUID.randomUUID().toString(), "Lightning Bolt", "R",  "Instant",                     listOf("Red"),  false),
                CardItem(UUID.randomUUID().toString(), "Counterspell",   "UU", "Instant",                     listOf("Blue"), false),
                CardItem(UUID.randomUUID().toString(), "Dark Ritual",    "B",  "Instant",                     listOf("Black"),false)
            )
        )
    }

    fun getCards(): List<CardItem> = localCards.toList()

    fun addCard(item: CardItem): CardItem {
        val newItem = item.copy(id = UUID.randomUUID().toString())
        localCards.add(newItem)
        return newItem
    }

    fun updateCard(item: CardItem): Boolean {
        val idx = localCards.indexOfFirst { it.id == item.id }
        if (idx == -1) return false
        localCards[idx] = item
        return true
    }

    fun deleteCard(id: String): Boolean =
        localCards.removeIf { it.id == id }

    fun toggleWishlist(id: String, current: Boolean): Boolean {
        val idx = localCards.indexOfFirst { it.id == id }
        if (idx == -1) return false
        localCards[idx] = localCards[idx].copy(inWishlist = !current)
        return true
    }
}
