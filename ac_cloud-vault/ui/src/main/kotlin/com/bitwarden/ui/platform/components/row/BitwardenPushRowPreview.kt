package com.bitwarden.ui.platform.components.row

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bitwarden.ui.platform.base.util.cardStyle
import com.bitwarden.ui.platform.components.icon.model.IconData
import com.bitwarden.ui.platform.components.model.CardStyle
import com.bitwarden.ui.platform.resource.BitwardenDrawable
import com.bitwarden.ui.platform.theme.BitwardenTheme

@Preview
@Composable
private fun BitwardenPushRow_preview() {
    BitwardenTheme {
        Column {
            BitwardenPushRow(
                text = "Plain Row",
                onClick = { },
                cardStyle = CardStyle.Top(),
            )
            BitwardenPushRow(
                text = "Icon Row",
                onClick = { },
                cardStyle = CardStyle.Middle(),
                leadingIcon = IconData.Local(iconRes = BitwardenDrawable.ic_vault),
            )
            BitwardenPushRow(
                text = "Notification Row",
                onClick = { },
                cardStyle = CardStyle.Bottom,
                notificationCount = 3,
            )
        }
    }
}
