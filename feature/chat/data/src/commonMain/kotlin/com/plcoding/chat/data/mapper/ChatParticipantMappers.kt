package com.plcoding.chat.data.mapper

import com.plcoding.chat.data.dto.ChatParticipantDto
import com.plcoding.chat.domain.model.ChatParticipant

fun ChatParticipantDto.toModel(): ChatParticipant = ChatParticipant(
    userId = userId,
    username = username,
    profilePictureUrl = profilePictureUrl
)