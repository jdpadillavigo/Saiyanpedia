package com.example.saiyanpedia.character.data.mappers

import com.example.saiyanpedia.character.data.networking.dto.CharacterDto
import com.example.saiyanpedia.character.domain.Character

fun CharacterDto.toCharacter(): Character {
    return Character(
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

//fun CharacterInfoDto.toCharacterInfo(): CharacterInfo {
//    return CharacterInfo(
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
//        transformations = transformations,
//    )
//}