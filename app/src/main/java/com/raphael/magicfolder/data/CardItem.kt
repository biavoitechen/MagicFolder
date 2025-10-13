package com.raphael.magicfolder.data

data class CardItem(
    val id: String = "",
    val name: String = "",
    val manaCost: String = "",
    val type: String = "",
    val colors: List<String> = emptyList(),
    val inWishlist: Boolean = false
)
