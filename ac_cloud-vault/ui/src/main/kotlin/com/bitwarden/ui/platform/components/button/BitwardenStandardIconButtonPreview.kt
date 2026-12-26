package com.bitwarden.ui.platform.components.button

import androidx.compose.runtime.Composable
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.tooling.preview.Preview
import com.bitwarden.ui.platform.resource.BitwardenDrawable
import com.bitwarden.ui.platform.theme.BitwardenTheme

@Preview(showBackground = true)
@Composable
private fun BitwardenStandardIconButton_preview() {
    BitwardenTheme {
        BitwardenStandardIconButton(
            vectorIconRes = BitwardenDrawable.ic_question_circle,
            contentDescription = "Sample Icon",
            onClick = {},
        )
    }
}
