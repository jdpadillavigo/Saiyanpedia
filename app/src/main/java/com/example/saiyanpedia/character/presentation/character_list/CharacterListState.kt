package com.example.saiyanpedia.character.presentation.character_list

import androidx.compose.runtime.Immutable
import com.example.saiyanpedia.character.presentation.models.CharacterUi

@Immutable
data class CharacterListState(
    val isLoading: Boolean = false,
    val characters: List<CharacterUi> = emptyList(),
    val selectedCharacter: CharacterUi? = null
)
