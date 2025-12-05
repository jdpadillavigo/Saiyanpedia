package com.example.saiyanpedia.character.presentation.models

import com.example.saiyanpedia.character.domain.Character
import com.example.saiyanpedia.character.domain.Planet

data class CharacterUi(
    val id: Int,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val description: String,
    val image: String,
    val affiliation: String,
    val deletedAt: String? = null
)

data class CharacterInfoUi(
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
    val originPlanet: Planet,
    val transformations: List<Transformation>? = emptyList()
)

data class Transformation(
    val id: Int,
    val name: String,
    val image: String,
    val ki: String,
    val deletedAt: String? = null
)

fun Character.toCharacterUi(): CharacterUi {
    return CharacterUi(
        id = id,
        name = name,
        ki = ki,
        maxKi = maxKi,
        race = race,
        gender = gender,
        description = description,
        image = image,
        affiliation = affiliation,
        deletedAt = deletedAt
    )
}

//fun CharacterInfo.toCharacterInfoUi(): CharacterInfoUi {
//    return CharacterInfoUi(
//        id = id,
//        name = name,
//        ki = ki,
//        maxKi = maxKi,
//        race = race,
//        gender = gender,
//        description = description,
//        image = image,
//        affiliation = affiliation,
//        deletedAt = deletedAt,
//        originPlanet = originPlanet,
//        transformations = transformations
//    )
//}