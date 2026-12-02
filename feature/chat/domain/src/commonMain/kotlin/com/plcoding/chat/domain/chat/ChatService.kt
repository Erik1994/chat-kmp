package com.plcoding.chat.domain.chat

import com.plcoding.chat.domain.model.Chat
import com.plcoding.core.domain.util.DataError
import com.plcoding.core.domain.util.Result

interface ChatService {
    suspend fun createChat(
        otherUserIds: List<String>
    ): Result<Chat, DataError.Remote>
}