package com.plcoding.chat.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.plcoding.core.designsystem.theme.LocalDimensions

@Composable
fun ManageChatButtonSection(
    modifier: Modifier = Modifier,
    primaryButton: @Composable () -> Unit,
    secondaryButton: @Composable () -> Unit
) {
    val dimensions = LocalDimensions.current
    Row(
        modifier = modifier
            .padding(dimensions.dimen16),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(dimensions.dimen16, Alignment.End)
    ) {
        secondaryButton()
        primaryButton()
    }
}