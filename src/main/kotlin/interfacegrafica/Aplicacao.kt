
package interfacegrafica

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import interfacegrafica.ecras.EcraPrincipal

@Composable
fun Aplicacao() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            EcraPrincipal()
        }
    }
}
