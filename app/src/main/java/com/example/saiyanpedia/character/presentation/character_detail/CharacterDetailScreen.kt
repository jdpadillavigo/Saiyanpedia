package com.example.saiyanpedia.character.presentation.character_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.saiyanpedia.character.domain.Planet
import com.example.saiyanpedia.character.presentation.character_list.CharacterListState
import com.example.saiyanpedia.character.presentation.models.CharacterInfoUi
import com.example.saiyanpedia.character.presentation.models.CharacterUi
import com.example.saiyanpedia.ui.theme.SaiyanpediaTheme

@Composable
fun CharacterDetailScreen(
    state: CharacterListState,
    modifier: Modifier = Modifier.background(MaterialTheme.colorScheme.background)
) {
    if(state.isLoading) {
        Box(
            modifier = modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else if(state.selectedCharacter != null) {
        val character = state.selectedCharacter
        Column(
            modifier = modifier
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 20.dp, bottom = 30.dp)
                .clip(RoundedCornerShape(25.dp))
                .background(MaterialTheme.colorScheme.tertiary),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight(0.5f)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = character.image,
                    contentDescription = "",
                    modifier = Modifier.size(350.dp),
                    alignment = Alignment.Center
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.tertiary)
                    .padding(20.dp)
            ) {
                Text(
                    text = character.name,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = character.race + " - " + character.gender,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    InfoLabel(
                        label = "Base KI",
                        info = character.ki
                    )
                    InfoLabel(
                        label = "Total KI",
                        info = character.maxKi
                    )
                    InfoLabel(
                        label = "Affiliation",
                        info = character.affiliation
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                InfoLabel(
                    label = "Description",
                    info = character.description
                )
            }
        }
    }
}

@Composable
fun InfoLabel(
    label: String,
    info: String
) {
    Column {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = info,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Justify
        )
    }
}

@PreviewLightDark
@Composable
private fun CharacterDetailScreenPreview() {
    SaiyanpediaTheme {
        CharacterDetailScreen(
            state = CharacterListState(
                selectedCharacter = previewCharacter
            )
        )
    }
}

internal val previewCharacter = CharacterUi(
    id = 1,
    name = "Goku",
    ki = "60.000.000",
    maxKi = "90 Septillion",
    race = "Saiyan",
    gender = "Male",
    description = "El protagonista de la serie, conocido por su gran poder y personalidad amigable. Originalmente enviado a la Tierra como un infante volador con la misión de conquistarla. Sin embargo, el caer por un barranco le proporcionó un brutal golpe que si bien casi lo mata, este alteró su memoria y anuló todos los instintos violentos de su especie, lo que lo hizo crecer con un corazón puro y bondadoso, pero conservando todos los poderes de su raza. No obstante, en la nueva continuidad de Dragon Ball se establece que él fue enviado por sus padres a la Tierra con el objetivo de sobrevivir a toda costa a la destrucción de su planeta por parte de Freeza. Más tarde, Kakarot, ahora conocido como Son Goku, se convertiría en el príncipe consorte del monte Fry-pan y líder de los Guerreros Z, así como el mayor defensor de la Tierra y del Universo 7, logrando mantenerlos a salvo de la destrucción en innumerables ocasiones, a pesar de no considerarse a sí mismo como un héroe o salvador.",
    image = "https://dragonball-api.com/characters/goku_normal.webp",
    affiliation = "Z Fighter",
    deletedAt = null
)

internal val previewCharacterInfo = CharacterInfoUi(
    id = 1,
    name = "Goku",
    ki = "60.000.000",
    maxKi = "90 Septillion",
    race = "Saiyan",
    gender = "Male",
    description = "El protagonista de la serie, conocido por su gran poder y personalidad amigable. Originalmente enviado a la Tierra como un infante volador con la misión de conquistarla. Sin embargo, el caer por un barranco le proporcionó un brutal golpe que si bien casi lo mata, este alteró su memoria y anuló todos los instintos violentos de su especie, lo que lo hizo crecer con un corazón puro y bondadoso, pero conservando todos los poderes de su raza. No obstante, en la nueva continuidad de Dragon Ball se establece que él fue enviado por sus padres a la Tierra con el objetivo de sobrevivir a toda costa a la destrucción de su planeta por parte de Freeza. Más tarde, Kakarot, ahora conocido como Son Goku, se convertiría en el príncipe consorte del monte Fry-pan y líder de los Guerreros Z, así como el mayor defensor de la Tierra y del Universo 7, logrando mantenerlos a salvo de la destrucción en innumerables ocasiones, a pesar de no considerarse a sí mismo como un héroe o salvador.",
    image = "https://dragonball-api.com/characters/goku_normal.webp",
    affiliation = "Z Fighter",
    deletedAt = null,
    originPlanet = Planet(
        id = 3,
        name = "Vegeta",
        isDestroyed = true,
        description = "El planeta Vegeta, conocido como planeta Plant antes del fin de la Guerra Saiyan-tsufruiana en el año 730, es un planeta rocoso ficticio de la serie de manga y anime Dragon Ball y localizado en la Vía Láctea de las Galaxias del Norte del Universo 7 hasta su destrucción a manos de Freezer en los años 737-739. Planeta natal de los Saiyans, destruido por Freezer. Anteriormente conocido como Planeta Plant.",
        image = "https://dragonball-api.com/planetas/Planeta_Vegeta_en_Dragon_Ball_Super_Broly.webp",
        deletedAt = null,
        characters = null
    ),
    transformations = null
)
