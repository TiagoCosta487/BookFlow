package domain.pessoas


abstract class Pessoa(
    val pessoaId: Long,
    val nome: String,
    val contaId: Long,
    ativo: Boolean = true
) {
    var ativo: Boolean = ativo
        private set

    fun desativar() {
        ativo = false
    }

    fun ativar() {
        ativo = true
    }
}
