@file:OptIn(ExperimentalMaterial3AdaptiveApi::class)

package com.example.saiyanpedia.core.navigation

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.saiyanpedia.character.presentation.character_detail.CharacterDetailScreen
import com.example.saiyanpedia.character.presentation.character_list.CharacterListAction
import com.example.saiyanpedia.character.presentation.character_list.CharacterListScreen
import com.example.saiyanpedia.character.presentation.character_list.CharacterListViewModel
import kotlinx.coroutines.launch

@Composable
fun AdaptiveCharacterListDetailPane(
    modifier: Modifier = Modifier,
    viewModel: CharacterListViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val navigator = rememberListDetailPaneScaffoldNavigator<Any>()
    NavigableListDetailPaneScaffold(
        navigator = navigator,
        listPane = {
            AnimatedPane {
                CharacterListScreen(
                    state = state,
                    onAction = { action ->
                        viewModel.onAction(action)
                        when(action) {
                            is CharacterListAction.OnCharacterClick -> {
                                scope.launch {
                                    navigator.navigateTo(
                                        pane = ListDetailPaneScaffoldRole.Detail
                                    )
                                }
                            }
                        }
                    }
                )
            }
        },
        detailPane = {
            AnimatedPane {
                CharacterDetailScreen(state = state)
            }
        },
        modifier = modifier
    )
}