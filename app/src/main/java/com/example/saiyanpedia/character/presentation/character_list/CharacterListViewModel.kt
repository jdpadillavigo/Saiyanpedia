package com.example.saiyanpedia.character.presentation.character_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saiyanpedia.character.data.networking.RemoteCharacterDataSource
import com.example.saiyanpedia.character.presentation.models.CharacterUi
import com.example.saiyanpedia.character.presentation.models.toCharacterUi
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class CharacterListViewModel: ViewModel() {
    private val characterDataSource = RemoteCharacterDataSource(
        httpClient = HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }
    )
    private val _state = MutableStateFlow(CharacterListState())

    val state = _state
        .onStart { loadCharacters() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            CharacterListState()
        )

    fun onAction(action: CharacterListAction) {
        when(action) {
            is CharacterListAction.OnCharacterClick -> {
                selectCharacter(action.characterUi)
            }
        }
    }

    private fun selectCharacter(characterUi: CharacterUi) {
        _state.update { it.copy(selectedCharacter = characterUi) }
        viewModelScope.launch {
            characterDataSource
//                .getCharacters()
        }
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            _state.update { it.copy(
                isLoading = false,
                characters = characterDataSource.getCharacters().map { it.toCharacterUi() }
            )}
        }
    }
}