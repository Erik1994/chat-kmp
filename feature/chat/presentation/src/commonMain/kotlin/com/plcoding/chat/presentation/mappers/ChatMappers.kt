package com.plcoding.chat.presentation.mappers

import com.plcoding.chat.domain.model.Chat
import com.plcoding.chat.domain.model.ChatParticipant
import com.plcoding.chat.presentation.model.ChatUi

fun Chat.toUi(localParticipantId: String): ChatUi {
    val (local, other) = participants.partition { it.userId == localParticipantId }
    return ChatUi(
        id = id,
        localParticipant = local.first().toUi(),
        otherParticipants = other.map(ChatParticipant::toUi),
        lastMessage = lastMessage,
        lastMessageSenderUsername = participants
            .find { it.userId == lastMessage?.senderId }
            ?.username
    )
}