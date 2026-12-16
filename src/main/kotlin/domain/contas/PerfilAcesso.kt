package domain.contas

import kotlinx.serialization.Serializable

@Serializable
enum class PerfilAcesso {
    LEITOR,
    BIBLIOTECARIO,
    ADMINISTRADOR
}
