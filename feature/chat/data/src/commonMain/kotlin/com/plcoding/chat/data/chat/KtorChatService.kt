package com.plcoding.chat.data.chat

import com.plcoding.chat.data.dto.ChatDto
import com.plcoding.chat.data.dto.request.CreateChatRequest
import com.plcoding.chat.data.mapper.toModel
import com.plcoding.chat.domain.chat.ChatService
import com.plcoding.chat.domain.model.Chat
import com.plcoding.core.data.network.post
import com.plcoding.core.domain.util.DataError
import com.plcoding.core.domain.util.Result
import com.plcoding.core.domain.util.map
import io.ktor.client.HttpClient

class KtorChatService(
    private val httpClient: HttpClient
): ChatService {
    override suspend fun createChat(otherUserIds: List<String>): Result<Chat, DataError.Remote> = httpClient.post<CreateChatRequest, ChatDto> (
        route = "/chat",
        body = CreateChatRequest(
            otherUserIds = otherUserIds
        )
    ).map(ChatDto::toModel)
}