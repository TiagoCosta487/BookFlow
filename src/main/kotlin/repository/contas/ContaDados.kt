package repository.contas

import domain.contas.PerfilAcesso
import java.time.LocalDateTime
import kotlinx.serialization.Serializable
import serialization.LocalDateTimeSerializer

@Serializable
data class ContaDados(
    val contaId: Long,
    val email: String,
    val passwordHash: String,
    val perfil: PerfilAcesso,
    val ativa: Boolean,
    @Serializable(with = LocalDateTimeSerializer::class)
    val dataCriacao: LocalDateTime
)

