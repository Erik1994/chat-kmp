package com.plcoding.chat.data.mapper

import com.plcoding.chat.data.dto.ChatMessageDto
import com.plcoding.chat.domain.model.ChatMessage
import kotlin.time.Instant

fun ChatMessageDto.toModel(): ChatMessage = ChatMessage(
    id = id,
    chatId = chatId,
    content = content,
    createdAt = Instant.parse(createdAt),
    senderId = senderId
)