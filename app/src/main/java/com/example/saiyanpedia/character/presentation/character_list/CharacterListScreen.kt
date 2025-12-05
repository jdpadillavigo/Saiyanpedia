package com.example.saiyanpedia.character.presentation.character_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.saiyanpedia.character.presentation.character_list.components.CharacterListItem
import com.example.saiyanpedia.character.presentation.character_list.components.previewCharacter
import com.example.saiyanpedia.ui.theme.SaiyanpediaTheme

@Composable
fun CharacterListScreen(
    state: CharacterListState,
    onAction: (CharacterListAction) -> Unit,
    modifier: Modifier = Modifier
) {
    if(state.isLoading) {
        Box(
            modifier = modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(5.dp))
            }
            items(state.characters) { characterUi ->
                CharacterListItem(
                    characterUi = characterUi,
                    onClick = {
                        onAction(CharacterListAction.OnCharacterClick(characterUi))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(25.dp))
                )
            }
            item {
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun CharacterListScreenPreview() {
    SaiyanpediaTheme {
        CharacterListScreen(
            state = CharacterListState(
                characters = (1..100).map {
                    previewCharacter.copy(id = it)
                }
            ),
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background),
            onAction = {}
        )
    }
}