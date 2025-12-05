package com.example.saiyanpedia.character.presentation.character_list

import com.example.saiyanpedia.character.presentation.models.CharacterUi

sealed interface CharacterListAction {
    data class OnCharacterClick(val characterUi: CharacterUi): CharacterListAction
}