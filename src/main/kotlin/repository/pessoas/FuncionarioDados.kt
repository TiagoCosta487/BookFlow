package repository.pessoas

import java.time.LocalDate
import kotlinx.serialization.Serializable
import serialization.LocalDateSerializer

@Serializable
enum class TipoFuncionarioDados {
    ADMINISTRADOR,
    BIBLIOTECARIO
}

@Serializable
data class FuncionarioDados(
    val tipo: TipoFuncionarioDados,
    val pessoaId: Long,
    val nome: String,
    val contaId: Long,
    val codigoFuncionario: String,
    @Serializable(with = LocalDateSerializer::class)
    val dataAdmissao: LocalDate,
    val ativo: Boolean,
    val nivelAcesso: String? = null,
    val turno: String? = null
)