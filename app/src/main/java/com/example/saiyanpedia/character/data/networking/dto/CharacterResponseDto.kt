package com.example.saiyanpedia.character.data.networking.dto

import kotlinx.serialization.Serializable

@Serializable
data class CharacterResponseDto(
    val items: List<CharacterDto>
)