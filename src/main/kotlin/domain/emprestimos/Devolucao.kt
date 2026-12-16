
package domain.emprestimos

import java.time.LocalDate
import kotlinx.serialization.Serializable
import serialization.LocalDateSerializer

@Serializable
class Devolucao(
    val devolucaoId: Long,
    val emprestimoId: Long,

    @Serializable(with = LocalDateSerializer::class)
    val dataDevolucao: LocalDate,

    val observacoes: String? = null
)
