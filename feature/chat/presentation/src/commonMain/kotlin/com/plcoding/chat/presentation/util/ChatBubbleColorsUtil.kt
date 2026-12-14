package com.plcoding.chat.presentation.util

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.plcoding.core.designsystem.theme.extended

@Composable
fun getChatBubbleColorForUser(userId: String): Color {
    val colorPool = with(MaterialTheme.colorScheme.extended) {
        listOf(
            cakeRed,
            cakeOrange,
            cakePurple,
            cakeViolet,
            cakeYellow,
            cakeBlue,
            cakeGreen,
            cakeMint,
            cakePink,
        )
    }
    val index = userId.hashCode().toUInt() % colorPool.size.toUInt()
    return colorPool[index.toInt()]
}