package domain.contas

import java.time.LocalDateTime

class Sessao(
    val sessaoId: String,
    val contaId: Long,
    val inicio: LocalDateTime = LocalDateTime.now(),
    fim: LocalDateTime? = null
) {
    var fim: LocalDateTime? = fim
        private set

    val ativa: Boolean
        get() = fim == null

    fun terminar() {
        if (ativa) {
            fim = LocalDateTime.now()
        }
    }
}
