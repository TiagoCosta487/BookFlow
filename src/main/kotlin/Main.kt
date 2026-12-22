
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import interfacegrafica.Aplicacao

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "BookFlow - Gestão de Bibliotecas",
        state = rememberWindowState(
            width = 1100.dp,
            height = 750.dp
        )
    ) {
        Aplicacao()
    }
}
