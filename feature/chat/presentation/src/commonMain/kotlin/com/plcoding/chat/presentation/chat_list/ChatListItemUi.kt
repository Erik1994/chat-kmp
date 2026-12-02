package com.plcoding.chat.presentation.chat_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import chirp.feature.chat.presentation.generated.resources.Res
import chirp.feature.chat.presentation.generated.resources.group_chat
import chirp.feature.chat.presentation.generated.resources.you
import com.plcoding.chat.domain.model.ChatMessage
import com.plcoding.chat.presentation.model.ChatUi
import com.plcoding.core.designsystem.components.avatar.ChatParticipantUi
import com.plcoding.core.designsystem.components.avatar.ChirpStackedAvatars
import com.plcoding.core.designsystem.theme.ChirpTheme
import com.plcoding.core.designsystem.theme.LocalDimensions
import com.plcoding.core.designsystem.theme.extended
import com.plcoding.core.designsystem.theme.titleXSmall
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Clock
import kotlin.time.Instant

@Composable
fun ChatListItemUi(
    modifier: Modifier = Modifier,
    chat: ChatUi,
    isSelected: Boolean,
) {
    val isGroupChat = chat.otherParticipants.size > 1
    val dimensions = LocalDimensions.current
    Row(
        modifier = modifier
            .height(IntrinsicSize.Min)
            .background(
                color = if (isSelected) {
                    MaterialTheme.colorScheme.surface
                } else {
                    MaterialTheme.colorScheme.extended.surfaceLower
                }
            )
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(dimensions.dimen16),
            verticalArrangement = Arrangement.spacedBy(dimensions.dimen16)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(dimensions.dimen12)
            ) {
                ChirpStackedAvatars(
                    avatars = chat.otherParticipants
                )
                Column(
                    modifier = Modifier
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(dimensions.dimen6)
                ) {
                    Text(
                        text = if (!isGroupChat) {
                            chat.otherParticipants.first().username
                        } else {
                            stringResource(Res.string.group_chat)
                        },
                        style = MaterialTheme.typography.titleXSmall,
                        color = MaterialTheme.colorScheme.extended.textPrimary,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 1
                    )
                    if (isGroupChat) {
                        val you = stringResource(Res.string.you)
                        val formattedUsernames = remember(chat.otherParticipants) {
                            "$you, " + chat.otherParticipants.joinToString {
                                it.username
                            }
                        }

                        Text(
                            text = formattedUsernames,
                            color = MaterialTheme.colorScheme.extended.textPlaceholder,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            chat.lastMessage?.let {
                val previewMessage = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.extended.textSecondary,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append(chat.lastMessageSenderUsername + ": ")
                    }
                    append(it.content)
                }
                Text(
                    text = previewMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.extended.textSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Box(
            modifier = Modifier
                .alpha(if (isSelected) 1f else 0f)
                .background(MaterialTheme.colorScheme.primary)
                .width(dimensions.dimen4)
                .fillMaxHeight()
        )
    }
}

@Composable
@Preview
fun ChatListItemUiPreview() {
    ChirpTheme(darkTheme = true) {
        ChatListItemUi(
            chat = ChatUi(
                id = "1",
                localParticipant = ChatParticipantUi(
                    id = "1",
                    username = "Erik",
                    initials = "ER"
                ),
                otherParticipants = listOf(
                    ChatParticipantUi(
                        id = "1",
                        username = "Edgar",
                        initials = "ED"
                    ),
                    ChatParticipantUi(
                        id = "2",
                        username = "Andranik",
                        initials = "AD"
                    ),
                    ChatParticipantUi(
                        id = "3",
                        username = "Riparia",
                        initials = "RP"
                    )
                ),
                lastMessage = ChatMessage(
                    id = "1",
                    chatId = "1",
                    content = "New message as larger as possible was sent by Erik" +
                    "and just trying to make it larger for testing porposes",
                    createdAt = Clock.System.now(),
                    senderId = "1"
                ),
                lastMessageSenderUsername = "Erik",
            ),
            isSelected = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
