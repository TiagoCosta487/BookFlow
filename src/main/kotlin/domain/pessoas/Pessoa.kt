package domain.pessoas

import kotlinx.serialization.Serializable

@Serializable
abstract class Pessoa(
    val pessoaId: Long,
    val nome: String,
    val contaId: Long,
    var ativo: Boolean = true
) {
    fun desativar() {
        ativo = false
    }

    fun ativar() {
        ativo = true
    }
}