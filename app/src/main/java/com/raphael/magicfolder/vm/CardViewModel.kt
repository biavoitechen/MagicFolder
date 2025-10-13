package com.raphael.magicfolder.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raphael.magicfolder.data.CardItem
import com.raphael.magicfolder.data.CardRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CardViewModel(
    private val repo: CardRepository = CardRepository()
) : ViewModel() {

    private val _cards = MutableStateFlow<List<CardItem>>(emptyList())
    val cards: StateFlow<List<CardItem>> = _cards

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private var seeded = false

    fun load() {
        viewModelScope.launch(Dispatchers.IO) {
            _loading.value = true
            val list = repo.getCards().sortedBy { it.name.lowercase() }
            if (list.isEmpty() && !seeded) {
                seeded = true
                repo.addCard(CardItem(name = "Phantasmal Bear", manaCost = "U", type = "Creature — Bear Illusion", colors = listOf("Blue"), inWishlist = true))
                repo.addCard(CardItem(name = "Questing Beast", manaCost = "2GG", type = "Legendary Creature — Beast", colors = listOf("Green")))
                repo.addCard(CardItem(name = "Lightning Bolt", manaCost = "R", type = "Instant", colors = listOf("Red")))
                repo.addCard(CardItem(name = "Counterspell", manaCost = "UU", type = "Instant", colors = listOf("Blue")))
                repo.addCard(CardItem(name = "Dark Ritual", manaCost = "B", type = "Instant", colors = listOf("Black")))
                val seededList = repo.getCards().sortedBy { it.name.lowercase() }
                _cards.value = seededList
            } else {
                _cards.value = list
            }
            _loading.value = false
        }
    }

    fun add(item: CardItem, onDone: (() -> Unit)? = null) {
        viewModelScope.launch(Dispatchers.IO) {
            repo.addCard(item)
            load()
            onDone?.invoke()
        }
    }

    fun update(item: CardItem, onDone: (() -> Unit)? = null) {
        viewModelScope.launch(Dispatchers.IO) {
            repo.updateCard(item)
            load()
            onDone?.invoke()
        }
    }

    fun delete(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repo.deleteCard(id)
            load()
        }
    }

    fun toggleWishlist(id: String, current: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            repo.toggleWishlist(id, current)
            load()
        }
    }
}
