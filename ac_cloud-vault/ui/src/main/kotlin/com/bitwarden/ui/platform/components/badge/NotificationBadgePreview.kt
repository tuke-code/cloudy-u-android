package com.bitwarden.ui.platform.components.badge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
private fun NotificationBadge_preview() {
    Column(
        modifier = Modifier
            .background(color = Color.White)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        NotificationBadge(notificationCount = 0, backgroundColor = Color.Red)
        NotificationBadge(notificationCount = 4, backgroundColor = Color.Red)
        NotificationBadge(notificationCount = 199, backgroundColor = Color.Green)
        NotificationBadge(
            notificationCount = 1999,
            backgroundColor = Color.Blue,
            contentColor = Color.Yellow,
        )
    }
}
