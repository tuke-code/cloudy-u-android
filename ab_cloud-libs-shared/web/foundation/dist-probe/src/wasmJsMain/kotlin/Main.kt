import androidx.compose.material3.Text
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.window.ComposeViewport
import com.diegonmarcos.superapp.uikit.CloudKitTheme
import com.diegonmarcos.superapp.uikit.KitPalette

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val ink = KitPalette(
        surface = Color.Black, surfaceSelected = Color.DarkGray, textPrimary = Color.White, textSecondary = Color.Gray,
        accent = Color.Cyan, hairline = Color.DarkGray, tileInk = Color.Black,
    )
    ComposeViewport("root") { CloudKitTheme(ink) { Text("ui-kit") } }
}
