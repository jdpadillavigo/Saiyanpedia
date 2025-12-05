package com.example.saiyanpedia.character.data.networking.dto

import kotlinx.serialization.Serializable

@Serializable
data class CharacterInfoDto(
    val id: Int,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val description: String,
    val image: String,
    val affiliation: String,
    val deletedAt: String? = null,
//    val originPlanet: Planet,
//    val transformations: List<Transformation>? = emptyList()
)

data class Transformation(
    val id: Int,
    val name: String,
    val image: String,
    val ki: String,
    val deletedAt: String? = null
)