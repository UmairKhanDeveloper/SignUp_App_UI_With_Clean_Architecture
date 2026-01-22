import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class AppWidth(
    val textFieldMin: Dp = 236.dp,
    val buttonMin: Dp = 236.dp,
    val textWidth: Dp = 235.dp,
    val textMin: Dp = 14.dp,
    val textMin199: Dp = 199.dp,
    val width32: Dp = 32.dp,
    val width1: Dp = 1.dp,
)

val LocalWidth = compositionLocalOf { AppWidth() }
