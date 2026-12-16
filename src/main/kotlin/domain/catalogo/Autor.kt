package domain.catalogo

import kotlinx.serialization.Serializable

@Serializable
class Autor(
    val autorId: Long,
    val nome: String,
    val nacionalidade: String? = null
)