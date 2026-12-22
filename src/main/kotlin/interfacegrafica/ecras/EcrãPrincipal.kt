package interfacegrafica.ecras

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcraPrincipal() {
    var secaoSelecionada by remember { mutableStateOf("Início") }

    Row(modifier = Modifier.fillMaxSize()) {

        NavigationRail {
            listOf(
                "Início",
                "Livros",
                "Autores",
                "Leitores",
                "Empréstimos",
                "Devoluções"
            ).forEach { secao ->
                NavigationRailItem(
                    selected = secaoSelecionada == secao,
                    onClick = { secaoSelecionada = secao },
                    icon = {},
                    label = { Text(secao) }
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {
            Text(
                text = "BookFlow",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = secaoSelecionada,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Sistema de Gestão de Bibliotecas")
        }
    }
}