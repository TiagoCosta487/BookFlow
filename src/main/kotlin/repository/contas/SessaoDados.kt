package repository.contas

import java.time.LocalDateTime
import kotlinx.serialization.Serializable
import serialization.LocalDateTimeSerializer

@Serializable
data class SessaoDados(
    val sessaoId: String,
    val contaId: Long,
    @Serializable(with = LocalDateTimeSerializer::class)
    val inicio: LocalDateTime,
    @Serializable(with = LocalDateTimeSerializer::class)
    val fim: LocalDateTime?
)
