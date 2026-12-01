package com.plcoding.chat.data.chat

import com.plcoding.chat.data.dto.ChatParticipantDto
import com.plcoding.chat.data.mapper.toModel
import com.plcoding.chat.domain.chat.ChatParticipantService
import com.plcoding.chat.domain.model.ChatParticipant
import com.plcoding.core.data.network.get
import com.plcoding.core.domain.util.DataError
import com.plcoding.core.domain.util.Result
import com.plcoding.core.domain.util.map
import io.ktor.client.HttpClient

class KtorChatParticipantService(
    private val httpClient: HttpClient
) : ChatParticipantService {

    override suspend fun searchParticipant(query: String): Result<ChatParticipant, DataError.Remote> =
        httpClient.get<ChatParticipantDto>(
            route = "/participants",
            queryParams = mapOf(
                "query" to query
            )
        ).map(ChatParticipantDto::toModel)
}