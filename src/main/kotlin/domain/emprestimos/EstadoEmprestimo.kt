package domain.emprestimos

import kotlinx.serialization.Serializable

@Serializable
enum class EstadoEmprestimo {
    ATIVO,
    CONCLUIDO,
    EM_ATRASO
}