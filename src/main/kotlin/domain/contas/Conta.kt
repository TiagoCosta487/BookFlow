package domain.contas

import java.time.LocalDateTime

class Conta(
    val contaId: Long,
    val email: String,
    val passwordHash: String,
    val perfil: PerfilAcesso,
    ativa: Boolean = true,
    val dataCriacao: LocalDateTime = LocalDateTime.now()
) {
    var ativa: Boolean = ativa
        private set

    fun desativar() {
        ativa = false
    }

    fun ativar() {
        ativa = true
    }
}