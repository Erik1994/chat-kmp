package com.plcoding.chat.data.mapper

import com.plcoding.chat.data.dto.ChatDto
import com.plcoding.chat.data.dto.ChatParticipantDto
import com.plcoding.chat.domain.model.Chat
import kotlin.time.Instant

fun ChatDto.toModel(): Chat = Chat(
    id = id,
    participants = participants.map(ChatParticipantDto::toModel),
    lastActivityAt = Instant.parse(lastActivityAt),
    lastMessage = lastMessage?.toModel()
)