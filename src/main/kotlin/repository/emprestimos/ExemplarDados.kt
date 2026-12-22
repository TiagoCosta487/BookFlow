package repository.emprestimos

import domain.emprestimos.EstadoExemplar
import kotlinx.serialization.Serializable

@Serializable
data class ExemplarDados(
    val exemplarId: Long,
    val livroId: Long,
    val codigoBarras: String,
    val estado: EstadoExemplar,
    val ativo: Boolean
)
