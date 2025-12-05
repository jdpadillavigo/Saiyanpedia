package com.example.saiyanpedia.character.data.networking

import com.example.saiyanpedia.character.data.mappers.toCharacter
import com.example.saiyanpedia.character.data.networking.dto.CharacterResponseDto
import com.example.saiyanpedia.character.domain.Character
import com.example.saiyanpedia.core.data.networking.constructUrl
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

class RemoteCharacterDataSource(
    private val httpClient: HttpClient
) {
    suspend fun getCharacters(): List<Character> {
        return try {
            val response: HttpResponse = httpClient.get(urlString = constructUrl("/characters"))
            if (response.status.isSuccess()) {
                val responseBody= response.body<CharacterResponseDto>()
                responseBody.items.map { it.toCharacter() }
            } else {
                throw Exception("Error: ${response.status}")
            }
        } catch (e: Exception) {
            println("Error al obtener los personajes: ${e.message}")
            emptyList()
        }
    }
}
