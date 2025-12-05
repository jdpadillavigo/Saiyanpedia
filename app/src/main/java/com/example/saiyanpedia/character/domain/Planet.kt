package com.example.saiyanpedia.character.domain

data class Planet(
    val id: Int,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val deletedAt: String? = null,
    val characters: List<Character>? = emptyList()
)
