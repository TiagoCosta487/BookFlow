package domain.catalogo

import kotlinx.serialization.Serializable

@Serializable
class GeneroLiterario(
    val generoId: Long,
    val nome: String,
    val descricao: String? = null
)
