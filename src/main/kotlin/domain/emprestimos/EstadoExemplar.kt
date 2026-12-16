package domain.emprestimos

import kotlinx.serialization.Serializable

@Serializable
enum class EstadoExemplar {
    DISPONIVEL,
    EMPRESTADO,
    INDISPONIVEL
}
