package repository.emprestimos

import domain.emprestimos.EstadoEmprestimo
import java.time.LocalDate
import kotlinx.serialization.Serializable
import serialization.LocalDateSerializer

@Serializable
data class EmprestimoDados(
    val emprestimoId: Long,
    val leitorId: Long,
    val exemplarId: Long,
    @Serializable(with = LocalDateSerializer::class)
    val dataEmprestimo: LocalDate,
    @Serializable(with = LocalDateSerializer::class)
    val dataPrevistaDevolucao: LocalDate,
    val estado: EstadoEmprestimo
)
