package com.plcoding.chat.presentation.mappers

import com.plcoding.chat.domain.model.ChatParticipant
import com.plcoding.core.designsystem.components.avatar.ChatParticipantUi

fun ChatParticipant.toUi(): ChatParticipantUi = ChatParticipantUi(
    id = userId,
    username = username,
    initials = initials,
    imageUrl = profilePictureUrl
)