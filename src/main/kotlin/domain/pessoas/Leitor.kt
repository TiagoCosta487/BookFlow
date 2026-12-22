package domain.pessoas

import java.time.LocalDate
import kotlinx.serialization.Serializable
import serialization.LocalDateSerializer

@Serializable
class Leitor(
    val pessoaId: Long,
    val nome: String,
    val contaId: Long,
    @Serializable(with = LocalDateSerializer::class)
    val dataRegisto: LocalDate,
    val telefone: String? = null,
    var ativo: Boolean = true
) {
    fun desativar() {
        ativo = false
    }

    fun ativar() {
        ativo = true
    }
}