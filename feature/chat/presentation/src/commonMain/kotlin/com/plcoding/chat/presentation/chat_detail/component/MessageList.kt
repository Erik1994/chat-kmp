package com.plcoding.chat.presentation.chat_detail.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import chirp.feature.chat.presentation.generated.resources.Res
import chirp.feature.chat.presentation.generated.resources.no_messages
import chirp.feature.chat.presentation.generated.resources.no_messages_subtitle
import com.plcoding.chat.presentation.components.EmptyListSection
import com.plcoding.chat.presentation.model.MessageUi
import com.plcoding.core.designsystem.theme.LocalDimensions
import org.jetbrains.compose.resources.stringResource

@Composable
fun MessageList(
    modifier: Modifier = Modifier,
    messages: List<MessageUi>,
    listState: LazyListState,
    onMessageLongClick: (MessageUi.LocalUserMessage) -> Unit,
    onMessageRetryClick: (MessageUi.LocalUserMessage) -> Unit,
    onDeleteMessageClick: (MessageUi.LocalUserMessage) -> Unit,
    onDismissMessageMenu: () -> Unit
) {
    val dimensions = LocalDimensions.current
    if (messages.isEmpty()) {
        Box(
            modifier = modifier
                .padding(vertical = dimensions.dimen32),
            contentAlignment = Alignment.Center
        ) {
            EmptyListSection(
                title = stringResource(Res.string.no_messages),
                description = stringResource(Res.string.no_messages_subtitle)
            )
        }
    } else {
        LazyColumn(
            modifier = modifier,
            state = listState,
            contentPadding = PaddingValues(dimensions.dimen16),
            reverseLayout = true,
            verticalArrangement = Arrangement.spacedBy(dimensions.dimen16)
        ) {
            items(
                items = messages,
                key = { it.id }
            ) {
                MessageListItemUi(
                    messageUi = it,
                    onMessageLongClick = onMessageLongClick,
                    onDismissMessageMenu = onDismissMessageMenu,
                    onDeleteClick = onDeleteMessageClick,
                    onRetryClick = onMessageRetryClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateItem()
                )
            }
        }
    }
}